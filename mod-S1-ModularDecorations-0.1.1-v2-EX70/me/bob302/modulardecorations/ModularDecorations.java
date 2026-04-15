// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import me.bob302.modulardecorations.common.event.RegistrationEvent;
import net.minecraftforge.common.MinecraftForge;
import org.apache.logging.log4j.Logger;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.SidedProxy;
import me.bob302.modulardecorations.common.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "modulardecorations", name = "Modular Decorations", version = "0.1", dependencies = "required-after:modularmachinery;after:redstoneflux;", acceptedMinecraftVersions = "[1.12.2]")
public class ModularDecorations
{
    public static final String MOD_ID = "modulardecorations";
    public static final String NAME = "Modular Decorations";
    public static final String VERSION = "0.1";
    public static final String DEPENDENCIES = "required-after:modularmachinery;after:redstoneflux;";
    @SidedProxy(clientSide = "me.bob302.modulardecorations.common.proxy.ClientProxy", serverSide = "me.bob302.modulardecorations.common.proxy.CommonProxy")
    public static CommonProxy proxy;
    public static final CreativeTabs MOD_GROUP;
    public static Logger logger;
    
    public ModularDecorations() {
        MinecraftForge.EVENT_BUS.register((Object)RegistrationEvent.class);
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ModularDecorations.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ModularDecorations.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ModularDecorations.proxy.postInit();
    }
    
    static {
        MOD_GROUP = new ModularDecorationTab();
        ModularDecorations.logger = LogManager.getLogger("modulardecorations");
    }
}
