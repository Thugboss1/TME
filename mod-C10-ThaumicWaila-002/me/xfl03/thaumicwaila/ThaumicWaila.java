// 
// Decompiled by Procyon v0.6.0
// 

package me.xfl03.thaumicwaila;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicwaila", name = "ThaumicWaila", version = "1.12.2-0.0.2", acceptableRemoteVersions = "*", dependencies = "required:forge@[14.23.5.2768,);required:waila@[1.8.20,);required:thaumcraft@[1.12.2-6.1,);", acceptedMinecraftVersions = "[1.12.2]")
public class ThaumicWaila
{
    public static final Logger LOG;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        FMLInterModComms.sendMessage("waila", "register", "me.xfl03.thaumicwaila.provider.AspectContainerProvider.register");
        FMLInterModComms.sendMessage("waila", "register", "me.xfl03.thaumicwaila.provider.BlockVisBatteryProvider.register");
        FMLInterModComms.sendMessage("waila", "register", "me.xfl03.thaumicwaila.provider.GogglesDisplayProvider.register");
        FMLInterModComms.sendMessage("waila", "register", "me.xfl03.thaumicwaila.provider.StabilizableProvider.register");
        FMLInterModComms.sendMessage("waila", "register", "me.xfl03.thaumicwaila.render.AspectRender.register");
    }
    
    static {
        LOG = LogManager.getLogger("ThaumicWaila");
    }
}
