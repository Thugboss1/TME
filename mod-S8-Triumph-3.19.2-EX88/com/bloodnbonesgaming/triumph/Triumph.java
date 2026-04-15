// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph;

import net.minecraftforge.fml.common.event.FMLServerStoppedEvent;
import com.bloodnbonesgaming.triumph.config.ConfigurationManager;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraft.command.ICommand;
import com.bloodnbonesgaming.triumph.commands.CommandTreeTriumph;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.bloodnbonesgaming.triumph.advancements.criterion.PlayerDataHandler;
import com.bloodnbonesgaming.triumph.advancements.criterion.CountHandler;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import com.bloodnbonesgaming.triumph.events.GamestagesEventHandler;
import com.bloodnbonesgaming.triumph.events.CoreEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CustomCriteriaTriggers;
import com.bloodnbonesgaming.lib.util.script.ScriptDocumentationHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.bloodnbonesgaming.triumph.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import com.bloodnbonesgaming.lib.BNBGamingMod;

@Mod(modid = "triumph", name = "Triumph", version = "3.19.2", dependencies = "required-after:bnbgaminglib@[2.15.0,);after:betteradvancements;required-after:bnbgamingcore@[0.10.0,);after:skillable;after:immersiveengineering;after:botania_tweaks;after:gamestages;after:totemic;", acceptedMinecraftVersions = "[1.12,1.13)")
public class Triumph extends BNBGamingMod
{
    @Mod.Instance("triumph")
    public static Triumph instance;
    @SidedProxy(clientSide = "com.bloodnbonesgaming.triumph.proxy.ClientProxy", serverSide = "com.bloodnbonesgaming.triumph.proxy.ServerProxy")
    public static CommonProxy proxy;
    public static boolean skillable;
    public static boolean betterAdvancements;
    public static boolean immersiveEngineering;
    public static boolean botaniaTweaks;
    public static boolean totemic;
    public static boolean serverStarted;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ScriptDocumentationHandler.setScriptDocs(event.getAsmData());
        CustomCriteriaTriggers.init();
        if (Loader.isModLoaded("bnbgamingcore")) {
            MinecraftForge.EVENT_BUS.register((Object)new CoreEventHandler());
        }
        else {
            Triumph.instance.getLog().info((Object)"It seems BnBGamingCore is not loaded. This means the mod isn't going to work. :(");
        }
        if (Loader.isModLoaded("skillable")) {
            Triumph.skillable = true;
        }
        if (Loader.isModLoaded("betteradvancements")) {
            Triumph.betterAdvancements = true;
        }
        if (Loader.isModLoaded("immersiveengineering")) {
            Triumph.immersiveEngineering = true;
        }
        if (Loader.isModLoaded("botania_tweaks")) {
            Triumph.botaniaTweaks = true;
        }
        if (Loader.isModLoaded("gamestages")) {
            MinecraftForge.EVENT_BUS.register((Object)new GamestagesEventHandler());
        }
        if (Loader.isModLoaded("totemic")) {
            Triumph.totemic = true;
        }
        Triumph.proxy.registerEventHandlers();
    }
    
    @Mod.EventHandler
    public void serverAboutToSTart(final FMLServerAboutToStartEvent event) {
        CountHandler.onServerAboutToStart();
        PlayerDataHandler.onServerAboutToStart();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        Triumph.proxy.registerCommands();
        event.registerServerCommand((ICommand)new CommandTreeTriumph());
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent event) {
        Triumph.serverStarted = true;
        ConfigurationManager.reloadFunctions();
    }
    
    @Mod.EventHandler
    public void serverStopped(final FMLServerStoppedEvent event) {
    }
    
    static {
        Triumph.skillable = false;
        Triumph.betterAdvancements = false;
        Triumph.immersiveEngineering = false;
        Triumph.botaniaTweaks = false;
        Triumph.totemic = false;
        Triumph.serverStarted = false;
    }
}
