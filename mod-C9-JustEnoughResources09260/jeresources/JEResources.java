// 
// Decompiled by Procyon v0.6.0
// 

package jeresources;

import net.minecraft.command.ICommand;
import jeresources.profiling.ProfileCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import jeresources.compatibility.JERAPI;
import jeresources.reference.MetaData;
import net.minecraftforge.common.MinecraftForge;
import jeresources.config.ConfigHandler;
import jeresources.config.Settings;
import jeresources.util.LogHelper;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import jeresources.proxy.CommonProxy;
import net.minecraftforge.fml.common.ModMetadata;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "jeresources", name = "Just Enough Resources", version = "0.9.2.60", guiFactory = "jeresources.gui.ModGuiFactory", dependencies = "required-after:jei@[4.7.0,);required-after:forge@[14.23.5.2779,);", clientSideOnly = true, acceptedMinecraftVersions = "[1.12.2]")
public class JEResources
{
    @Mod.Metadata("jeresources")
    public static ModMetadata metadata;
    @SidedProxy(clientSide = "jeresources.proxy.ClientProxy", serverSide = "jeresources.proxy.CommonProxy")
    public static CommonProxy PROXY;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        LogHelper.info("Loading configs..", new Object[0]);
        Settings.side = event.getSide();
        ConfigHandler.init(event.getModConfigurationDirectory());
        MinecraftForge.EVENT_BUS.register((Object)new ConfigHandler());
        LogHelper.info("Updating ModMetaData...", new Object[0]);
        JEResources.metadata = MetaData.init(JEResources.metadata);
        LogHelper.info("Providing API...", new Object[0]);
        JERAPI.init(event.getAsmData());
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        Settings.gameLoaded = true;
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new ProfileCommand());
    }
}
