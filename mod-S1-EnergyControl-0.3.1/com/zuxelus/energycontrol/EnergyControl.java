// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol;

import java.util.HashMap;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import com.zuxelus.energycontrol.websockets.SocketClient;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.zuxelus.energycontrol.recipes.RecipesNew;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.zuxelus.energycontrol.containers.slots.SlotHandler;
import net.minecraftforge.common.MinecraftForge;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import com.zuxelus.energycontrol.network.ChannelHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import com.zuxelus.energycontrol.tileentities.ScreenManager;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import com.zuxelus.energycontrol.proxy.IProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "energycontrol", version = "1.12.2-0.3.1", dependencies = "after:ic2;after:techreborn;after:comboarmors@[1.12.2-0.0.9,)", acceptedMinecraftVersions = "[1.12.2]")
public class EnergyControl
{
    public static final String MODID = "energycontrol";
    public static final String VERSION = "1.12.2-0.3.1";
    @SidedProxy(clientSide = "com.zuxelus.energycontrol.proxy.ClientProxy", serverSide = "com.zuxelus.energycontrol.proxy.ServerProxy")
    public static IProxy proxy;
    @Mod.Instance("energycontrol")
    public static EnergyControl instance;
    public static EnCtrlTab creativeTab;
    public static Logger logger;
    public static Map<String, OreHelper> oreHelper;
    public ScreenManager screenManager;
    @SideOnly(Side.CLIENT)
    public List<String> availableAlarms;
    @SideOnly(Side.CLIENT)
    public List<String> serverAllowedAlarms;
    public static Map<EntityPlayer, Boolean> altPressed;
    
    public EnergyControl() {
        this.screenManager = new ScreenManager();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        EnergyControl.logger = event.getModLog();
        EnergyControl.proxy.importSound(event.getModConfigurationDirectory());
        ChannelHandler.init();
        CrossModLoader.preInit();
        ModItems.registerTileEntities();
        MinecraftForge.EVENT_BUS.register((Object)new SlotHandler());
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent event) {
        EnergyControl.proxy.registerEventHandlers();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)EnergyControl.instance, (IGuiHandler)EnergyControl.proxy);
        EnergyControl.proxy.registerSpecialRenderers();
        CrossModLoader.init();
    }
    
    @Mod.EventHandler
    public static void postInit(final FMLPostInitializationEvent event) {
        RecipesNew.addRecipes();
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        OreHelper.initList(event.getServer().field_71305_c);
        if (EnergyControlConfig.webSocket.wsEnabled && !EnergyControlConfig.webSocket.wsHost.isEmpty()) {
            SocketClient.connect(EnergyControlConfig.webSocket.wsHost, EnergyControlConfig.webSocket.wsPort);
        }
    }
    
    @Mod.EventHandler
    public void onServerStopping(final FMLServerStoppingEvent event) {
        if (EnergyControlConfig.webSocket.wsEnabled) {
            SocketClient.close();
        }
    }
    
    static {
        EnergyControl.creativeTab = new EnCtrlTab();
        EnergyControl.altPressed = new HashMap<EntityPlayer, Boolean>();
    }
}
