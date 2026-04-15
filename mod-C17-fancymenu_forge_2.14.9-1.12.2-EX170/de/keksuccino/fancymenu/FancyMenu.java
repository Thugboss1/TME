// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu;

import org.apache.logging.log4j.LogManager;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.config.exceptions.InvalidValueException;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.servers.ServerCache;
import de.keksuccino.fancymenu.menu.guiconstruction.GuiConstructor;
import de.keksuccino.fancymenu.menu.fancy.music.GameMusicHandler;
import de.keksuccino.fancymenu.menu.fancy.customlocals.CustomLocalsHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.SetupSharingEngine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.client.FMLClientHandler;
import de.keksuccino.fancymenu.commands.server.ServerVariableCommand;
import de.keksuccino.fancymenu.commands.server.ServerCloseGuiScreenCommand;
import de.keksuccino.fancymenu.commands.server.ServerOpenGuiScreenCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import de.keksuccino.fancymenu.commands.client.VariableCommand;
import de.keksuccino.fancymenu.commands.client.CloseGuiScreenCommand;
import net.minecraft.command.ICommand;
import de.keksuccino.fancymenu.commands.client.OpenGuiScreenCommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import de.keksuccino.fancymenu.networking.Packets;
import de.keksuccino.konkrete.Konkrete;
import de.keksuccino.fancymenu.menu.button.VanillaButtonDescriptionHandler;
import de.keksuccino.fancymenu.menu.world.LastWorldHandler;
import de.keksuccino.fancymenu.menu.button.ButtonScriptEngine;
import de.keksuccino.fancymenu.keybinding.Keybinding;
import de.keksuccino.fancymenu.api.background.MenuBackgroundTypeRegistry;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.fancy.gameintro.GameIntroHandler;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.menu.panorama.PanoramaHandler;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.button.identification.ButtonIdentificator;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import de.keksuccino.fancymenu.menu.fancy.item.items.CustomizationItems;
import de.keksuccino.fancymenu.menu.placeholder.v1.placeholders.Placeholders;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.requirements.LoadingRequirements;
import de.keksuccino.fancymenu.menu.button.buttonactions.ButtonActions;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.layers.DeepCustomizationLayers;
import de.keksuccino.fancymenu.commands.client.ClientExecutor;
import java.io.File;
import de.keksuccino.konkrete.config.Config;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "fancymenu", acceptedMinecraftVersions = "[1.12,1.12.2]", dependencies = "after:randompatches;after:findme;required-after:konkrete@[1.6.0,];required:forge@[14.23.5.2855,]", clientSideOnly = false)
public class FancyMenu
{
    public static final boolean IS_DEV_ENVIRONMENT = false;
    public static final String VERSION = "2.14.9";
    public static final String MOD_LOADER = "forge";
    public static final Logger LOGGER;
    public static Config config;
    public static final File MOD_DIR;
    public static final File INSTANCE_DATA_DIR;
    public static final File INSTANCE_TEMP_DATA_DIR;
    private static File animationsPath;
    private static File customizationPath;
    private static File customGuiPath;
    private static File buttonscriptPath;
    private static File panoramaPath;
    private static File slideshowPath;
    
    public FancyMenu() {
        try {
            if (isClientSide()) {
                if (!FancyMenu.MOD_DIR.isDirectory()) {
                    FancyMenu.MOD_DIR.mkdirs();
                }
                if (!FancyMenu.INSTANCE_DATA_DIR.isDirectory()) {
                    FancyMenu.INSTANCE_DATA_DIR.mkdirs();
                }
                FancyMenu.animationsPath.mkdirs();
                FancyMenu.customizationPath.mkdirs();
                FancyMenu.customGuiPath.mkdirs();
                FancyMenu.buttonscriptPath.mkdirs();
                FancyMenu.panoramaPath.mkdirs();
                FancyMenu.slideshowPath.mkdirs();
                initConfig();
                ClientExecutor.init();
                DeepCustomizationLayers.registerAll();
                ButtonActions.registerAll();
                LoadingRequirements.registerAll();
                Placeholders.registerAll();
                de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.Placeholders.registerAll();
                CustomizationItems.registerAll();
                VariableHandler.init();
                ButtonIdentificator.init();
                AnimationHandler.init();
                AnimationHandler.loadCustomAnimations();
                PanoramaHandler.init();
                SlideshowHandler.init();
                CustomGuiLoader.loadCustomGuis();
                GameIntroHandler.init();
                MenuCustomization.init();
                MenuBackgroundTypeRegistry.init();
                if (FancyMenu.config.getOrDefault("enablehotkeys", (Object)true)) {
                    Keybinding.init();
                }
                ButtonScriptEngine.init();
                LastWorldHandler.init();
                VanillaButtonDescriptionHandler.init();
                Konkrete.addPostLoadingEvent("fancymenu", this::onClientSetup);
                if (isOptifineCompatibilityMode()) {
                    FancyMenu.LOGGER.info("[FANCYMENU] Optifine compatibility mode enabled!");
                }
                FancyMenu.LOGGER.info("[FANCYMENU] Loading v2.14.9 in client-side mode!");
                if (FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false)) {
                    FancyMenu.LOGGER.info("[FANCYMENU] Level registry interactions allowed!");
                }
            }
            else {
                FancyMenu.LOGGER.info("[FANCYMENU] Loading v2.14.9 in server-side mode!");
            }
            Packets.registerAll();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static boolean isClientSide() {
        try {
            Class.forName("net.minecraft.client.Minecraft");
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    @Mod.EventHandler
    public void onRegisterCommands(final FMLPreInitializationEvent e) {
        if (isClientSide()) {
            ClientCommandHandler.instance.func_71560_a((ICommand)new OpenGuiScreenCommand());
            ClientCommandHandler.instance.func_71560_a((ICommand)new CloseGuiScreenCommand());
            VariableCommand.init();
            ClientCommandHandler.instance.func_71560_a((ICommand)new VariableCommand());
        }
    }
    
    @Mod.EventHandler
    public void onRegisterServerCommands(final FMLServerStartingEvent e) {
        e.registerServerCommand((ICommand)new ServerOpenGuiScreenCommand());
        e.registerServerCommand((ICommand)new ServerCloseGuiScreenCommand());
        e.registerServerCommand((ICommand)new ServerVariableCommand());
    }
    
    public void onClientSetup() {
        try {
            if (FMLClientHandler.instance().getSide() == Side.CLIENT) {
                initLocals();
                SetupSharingEngine.init();
                CustomLocalsHandler.loadLocalizations();
                GameMusicHandler.init();
                GuiConstructor.init();
                ServerCache.init();
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private static void initLocals() {
        final String baseresdir = "fmlocals/";
        final File f = new File(FancyMenu.MOD_DIR.getPath() + "/locals");
        if (!f.exists()) {
            f.mkdirs();
        }
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "en_us.local"), "en_us", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "de_de.local"), "de_de", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "pl_pl.local"), "pl_pl", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "pt_br.local"), "pt_br", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "zh_cn.local"), "zh_cn", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "uk_ua.local"), "uk_ua", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", baseresdir + "ru_ru.local"), "ru_ru", f.getPath());
        Locals.getLocalsFromDir(f.getPath());
    }
    
    public static void initConfig() {
        if (FancyMenu.config == null) {
            updateConfig();
        }
    }
    
    public static void updateConfig() {
        try {
            (FancyMenu.config = new Config(FancyMenu.MOD_DIR.getPath() + "/config.txt")).registerValue("enablehotkeys", Boolean.valueOf(true), "general", "A minecraft restart is required after changing this value.");
            FancyMenu.config.registerValue("playmenumusic", Boolean.valueOf(true), "general");
            FancyMenu.config.registerValue("playbackgroundsounds", Boolean.valueOf(true), "general", "If menu background sounds added by FancyMenu should be played or not.");
            FancyMenu.config.registerValue("playbackgroundsoundsinworld", Boolean.valueOf(false), "general", "If menu background sounds added by FancyMenu should be played when a world is loaded.");
            FancyMenu.config.registerValue("stopworldmusicwhencustomizable", Boolean.valueOf(false), "general", "Stop vanilla world music when in a customizable menu.");
            FancyMenu.config.registerValue("defaultguiscale", Integer.valueOf(-1), "general", "Sets the default GUI scale on first launch. Useful for modpacks. Cache data is saved in '/mods/fancymenu/'.");
            FancyMenu.config.registerValue("showdebugwarnings", Boolean.valueOf(true), "general");
            FancyMenu.config.registerValue("forcefullscreen", Boolean.valueOf(false), "general");
            FancyMenu.config.registerValue("variables_to_reset_on_launch", "", "general");
            FancyMenu.config.registerValue("showcustomizationbuttons", Boolean.valueOf(true), "customization");
            FancyMenu.config.registerValue("advancedmode", Boolean.valueOf(false), "customization");
            FancyMenu.config.registerValue("copyrightposition", "bottom-right", "mainmenu");
            FancyMenu.config.registerValue("copyrightcolor", "#ffffff", "mainmenu");
            FancyMenu.config.registerValue("gameintroanimation", "", "loading");
            FancyMenu.config.registerValue("showanimationloadingstatus", Boolean.valueOf(true), "loading");
            FancyMenu.config.registerValue("allowgameintroskip", Boolean.valueOf(true), "loading");
            FancyMenu.config.registerValue("customgameintroskiptext", "", "loading");
            FancyMenu.config.registerValue("preloadanimations", Boolean.valueOf(true), "loading");
            FancyMenu.config.registerValue("customwindowicon", Boolean.valueOf(false), "minecraftwindow", "A minecraft restart is required after changing this value.");
            FancyMenu.config.registerValue("customwindowtitle", "", "minecraftwindow", "A minecraft restart is required after changing this value.");
            FancyMenu.config.registerValue("show_server_icons", Boolean.valueOf(true), "multiplayer_screen");
            FancyMenu.config.registerValue("show_world_icons", Boolean.valueOf(true), "singleplayer_screen");
            FancyMenu.config.registerValue("showvanillamovewarning", Boolean.valueOf(true), "layouteditor", "If the warning when trying to move an vanilla button without an orientation should be displayed or not.");
            FancyMenu.config.registerValue("editordeleteconfirmation", Boolean.valueOf(true), "layouteditor");
            FancyMenu.config.registerValue("showgrid", Boolean.valueOf(false), "layouteditor");
            FancyMenu.config.registerValue("gridsize", Integer.valueOf(10), "layouteditor");
            FancyMenu.config.registerValue("uiscale", Float.valueOf(1.0f), "ui");
            FancyMenu.config.registerValue("show_unicode_warning", Boolean.valueOf(true), "ui");
            FancyMenu.config.registerValue("allow_level_registry_interactions", Boolean.valueOf(true), "compatibility");
            FancyMenu.config.syncConfig();
            FancyMenu.config.clearUnusedValues();
        }
        catch (final InvalidValueException e) {
            e.printStackTrace();
        }
    }
    
    public static File getAnimationPath() {
        if (!FancyMenu.animationsPath.exists()) {
            FancyMenu.animationsPath.mkdirs();
        }
        return FancyMenu.animationsPath;
    }
    
    public static File getCustomizationPath() {
        if (!FancyMenu.customizationPath.exists()) {
            FancyMenu.customizationPath.mkdirs();
        }
        return FancyMenu.customizationPath;
    }
    
    public static File getCustomGuiPath() {
        if (!FancyMenu.customGuiPath.exists()) {
            FancyMenu.customGuiPath.mkdirs();
        }
        return FancyMenu.customGuiPath;
    }
    
    public static File getButtonScriptPath() {
        if (!FancyMenu.buttonscriptPath.exists()) {
            FancyMenu.buttonscriptPath.mkdirs();
        }
        return FancyMenu.buttonscriptPath;
    }
    
    public static File getPanoramaPath() {
        if (!FancyMenu.panoramaPath.exists()) {
            FancyMenu.panoramaPath.mkdirs();
        }
        return FancyMenu.panoramaPath;
    }
    
    public static File getSlideshowPath() {
        if (!FancyMenu.slideshowPath.exists()) {
            FancyMenu.slideshowPath.mkdirs();
        }
        return FancyMenu.slideshowPath;
    }
    
    @Deprecated
    public static boolean isOptifineLoaded() {
        return isOptifineCompatibilityMode();
    }
    
    public static boolean isOptifineCompatibilityMode() {
        return Konkrete.isOptifineLoaded;
    }
    
    public static boolean isDrippyLoadingScreenLoaded() {
        try {
            Class.forName("de.keksuccino.drippyloadingscreen.DrippyLoadingScreen", false, FancyMenu.class.getClassLoader());
            return true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public static boolean isKonkreteLoaded() {
        try {
            Class.forName("de.keksuccino.konkrete.Konkrete", false, FancyMenu.class.getClassLoader());
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static File getGameDirectory() {
        if (FMLClientHandler.instance().getSide() == Side.CLIENT) {
            return Minecraft.func_71410_x().field_71412_D;
        }
        return new File("");
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/FancyMenu");
        MOD_DIR = new File(getGameDirectory(), "/config/fancymenu");
        INSTANCE_DATA_DIR = new File(getGameDirectory(), "/fancymenu_data");
        INSTANCE_TEMP_DATA_DIR = new File(FancyMenu.INSTANCE_DATA_DIR, "/temp");
        FancyMenu.animationsPath = new File(FancyMenu.MOD_DIR, "/animations");
        FancyMenu.customizationPath = new File(FancyMenu.MOD_DIR, "/customization");
        FancyMenu.customGuiPath = new File(FancyMenu.MOD_DIR, "/customguis");
        FancyMenu.buttonscriptPath = new File(FancyMenu.MOD_DIR, "/buttonscripts");
        FancyMenu.panoramaPath = new File(FancyMenu.MOD_DIR, "/panoramas");
        FancyMenu.slideshowPath = new File(FancyMenu.MOD_DIR, "/slideshows");
    }
}
