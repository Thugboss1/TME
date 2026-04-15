// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers;

import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraft.command.ICommand;
import com.jaquadro.minecraft.storagedrawers.core.CommandDebug;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.jaquadro.minecraft.storagedrawers.integration.LocalIntegrationRegistry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.jaquadro.minecraft.storagedrawers.core.handlers.GuiHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.jaquadro.minecraft.storagedrawers.network.CountUpdateMessage;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import com.jaquadro.minecraft.storagedrawers.network.BoolConfigUpdateMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityItemRepository;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityDrawerGroup;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.jaquadro.minecraft.storagedrawers.core.CommonProxy;
import com.jaquadro.minecraft.storagedrawers.security.SecurityRegistry;
import com.jaquadro.minecraft.storagedrawers.config.WailaRegistry;
import com.jaquadro.minecraft.storagedrawers.config.RenderRegistry;
import com.jaquadro.minecraft.storagedrawers.config.OreDictRegistry;
import com.jaquadro.minecraft.storagedrawers.config.CompTierRegistry;
import com.jaquadro.minecraft.storagedrawers.config.ConfigManager;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.apache.logging.log4j.Logger;
import com.jaquadro.minecraft.storagedrawers.core.Api;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "storagedrawers", name = "Storage Drawers", version = "1.12.2-5.4.2", dependencies = "required-after:forge@[14.21.0.2362,);required-after:chameleon@[4.1.0,5.0.0);after:waila;", guiFactory = "com.jaquadro.minecraft.storagedrawers.core.ModGuiFactory", acceptedMinecraftVersions = "[1.12,1.13)")
public class StorageDrawers
{
    public static final String MOD_ID = "storagedrawers";
    public static final String MOD_NAME = "Storage Drawers";
    public static final String MOD_VERSION = "1.12.2-5.4.2";
    public static final String SOURCE_PATH = "com.jaquadro.minecraft.storagedrawers.";
    public static final Api api;
    public static Logger log;
    public static SimpleNetworkWrapper network;
    public static ConfigManager config;
    public static CompTierRegistry compRegistry;
    public static OreDictRegistry oreDictRegistry;
    public static RenderRegistry renderRegistry;
    public static WailaRegistry wailaRegistry;
    public static SecurityRegistry securityRegistry;
    @Mod.Instance("storagedrawers")
    public static StorageDrawers instance;
    @SidedProxy(clientSide = "com.jaquadro.minecraft.storagedrawers.core.ClientProxy", serverSide = "com.jaquadro.minecraft.storagedrawers.core.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        StorageDrawers.log = event.getModLog();
        StorageDrawers.config = new ConfigManager(new File(event.getModConfigurationDirectory(), "storagedrawers.cfg"));
        CapabilityDrawerGroup.register();
        CapabilityItemRepository.register();
        CapabilityDrawerAttributes.register();
        (StorageDrawers.network = NetworkRegistry.INSTANCE.newSimpleChannel("storagedrawers")).registerMessage((Class)BoolConfigUpdateMessage.Handler.class, (Class)BoolConfigUpdateMessage.class, 0, Side.SERVER);
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            StorageDrawers.network.registerMessage((Class)CountUpdateMessage.Handler.class, (Class)CountUpdateMessage.class, 1, Side.CLIENT);
        }
        else {
            StorageDrawers.network.registerMessage((Class)CountUpdateMessage.HandlerStub.class, (Class)CountUpdateMessage.class, 1, Side.CLIENT);
        }
        StorageDrawers.compRegistry = new CompTierRegistry();
        StorageDrawers.oreDictRegistry = new OreDictRegistry();
        StorageDrawers.renderRegistry = new RenderRegistry();
        StorageDrawers.wailaRegistry = new WailaRegistry();
        StorageDrawers.securityRegistry = new SecurityRegistry();
        StorageDrawers.proxy.registerRenderers();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        MinecraftForge.EVENT_BUS.register((Object)StorageDrawers.proxy);
        MinecraftForge.EVENT_BUS.register((Object)StorageDrawers.instance);
        LocalIntegrationRegistry.instance().init();
        StorageDrawers.compRegistry.initialize();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        LocalIntegrationRegistry.instance().postInit();
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandDebug());
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        final boolean preShiftValue = StorageDrawers.config.cache.invertShift;
        if (event.getModID().equals("storagedrawers")) {
            StorageDrawers.config.syncConfig();
        }
        if (event.isWorldRunning() && preShiftValue != StorageDrawers.config.cache.invertShift) {
            StorageDrawers.network.sendToServer((IMessage)new BoolConfigUpdateMessage(FMLClientHandler.instance().getClientPlayerEntity().func_110124_au().toString(), "invertShift", StorageDrawers.config.cache.invertShift));
            StorageDrawers.network.sendToServer((IMessage)new BoolConfigUpdateMessage(FMLClientHandler.instance().getClientPlayerEntity().func_110124_au().toString(), "invertClick", StorageDrawers.config.cache.invertClick));
        }
    }
    
    @SubscribeEvent
    public void onPlayerDisconnect(final PlayerEvent.PlayerLoggedOutEvent event) {
        ConfigManager.serverPlayerConfigSettings.remove(event.player.func_110124_au());
    }
    
    static {
        api = new Api();
    }
}
