// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib;

import de.teamlapen.lib.network.LibraryPacketDispatcher;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import de.teamlapen.lib.entity.EntityEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import de.teamlapen.lib.proxy.IProxy;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;
import de.teamlapen.lib.lib.util.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "teamlapen-lib", name = "TeamLapen Library", version = "1.6.2", acceptedMinecraftVersions = "[1.12.2,)", dependencies = "required-after:forge@[14.23.1.2554,)")
public class VampLib
{
    public static final Logger log;
    public static final AbstractPacketDispatcher dispatcher;
    public static boolean inDev;
    @SidedProxy(clientSide = "de.teamlapen.lib.proxy.ClientProxy", serverSide = "de.teamlapen.lib.proxy.CommonProxy")
    public static IProxy proxy;
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        HelperRegistry.finish();
        MinecraftForge.EVENT_BUS.register((Object)new EntityEventHandler(HelperRegistry.getEventListenerCaps()));
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.checkDevEnv();
        VampLib.dispatcher.registerPackets();
    }
    
    private void checkDevEnv() {
        if (Launch.blackboard.get("fml.deobfuscatedEnvironment")) {
            VampLib.inDev = true;
            VampLib.log.setDebug(true);
            if (FMLCommonHandler.instance().getSide().isClient()) {
                VampLib.log.displayModID();
            }
        }
    }
    
    static {
        log = new Logger("teamlapen-lib", "de.teamlapen.lib");
        dispatcher = new LibraryPacketDispatcher();
        VampLib.inDev = false;
    }
}
