// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm;

import net.minecraft.command.ICommand;
import c4.conarm.integrations.tinkertoolleveling.CommandLevelArmor;
import c4.conarm.integrations.tinkertoolleveling.ModArmorLeveling;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.FMLLog;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import c4.conarm.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "conarm", name = "Construct's Armory", version = "1.2.5.10", dependencies = "required-after:forge@[14.23.4.2745,);required-after:mantle@[1.12-1.3.1,);required-after:tconstruct@[1.12.2-2.13.0.171,);after:contenttweaker@(1.12.2-4.7.0,);after:crafttweaker@[1.12-4.1.20.564,)", acceptedMinecraftVersions = "[1.12.2, 1.13)", certificateFingerprint = "b33d2c8df492beff56d1bbbc92da49b8ab7345a1")
public class ConstructsArmory
{
    public static final String MODID = "conarm";
    public static final String MODNAME = "Construct's Armory";
    public static final String MODVER = "1.2.5.10";
    private static final boolean DEBUG = false;
    @SidedProxy(clientSide = "c4.conarm.proxy.ClientProxy", serverSide = "c4.conarm.proxy.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance
    public static ConstructsArmory instance;
    public static Logger logger;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent evt) {
        ConstructsArmory.logger = evt.getModLog();
        ConstructsArmory.proxy.preInit(evt);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent evt) {
        ConstructsArmory.proxy.init(evt);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent evt) {
        ConstructsArmory.proxy.postInit(evt);
    }
    
    @Mod.EventHandler
    public void onFingerPrintViolation(final FMLFingerprintViolationEvent evt) {
        FMLLog.log.log(Level.ERROR, "Invalid fingerprint detected! The file " + evt.getSource().getName() + " may have been tampered with. This version will NOT be supported by the author!");
    }
    
    @Mod.EventHandler
    public void serverLoad(final FMLServerStartingEvent evt) {
        if (ModArmorLeveling.modArmorLeveling != null) {
            evt.registerServerCommand((ICommand)new CommandLevelArmor());
        }
    }
}
