// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.ConfirmationScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.konkrete.file.FileUtils;
import com.google.common.io.Files;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraftforge.fml.common.eventhandler.Event;
import de.keksuccino.fancymenu.events.SoftMenuReloadEvent;
import java.util.UUID;
import de.keksuccino.konkrete.sound.SoundHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.SetupSharingEngine;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerEvents;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.custom.DummyCoreMainHandler;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.custom.MoreRefinedStorageMainHandler;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.custom.MainMenuHandler;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import java.util.List;
import de.keksuccino.konkrete.properties.PropertiesSet;

public class MenuCustomization
{
    private static PropertiesSet customizableMenus;
    private static boolean initDone;
    private static List<String> sounds;
    public static final File CUSTOMIZABLE_MENUS_FILE;
    protected static boolean isCurrentScrollable;
    protected static boolean isNewMenu;
    protected static MenuCustomizationEvents eventsInstance;
    public static boolean allowScreenCustomization;
    
    public static void init() {
        if (!MenuCustomization.initDone) {
            MinecraftForge.EVENT_BUS.register((Object)MenuCustomization.eventsInstance);
            MenuHandlerRegistry.registerHandler(new MainMenuHandler());
            MenuHandlerRegistry.registerHandler(new MoreRefinedStorageMainHandler());
            MenuHandlerRegistry.registerHandler(new DummyCoreMainHandler());
            MinecraftForge.EVENT_BUS.register((Object)new MenuHandlerEvents());
            CustomizationHelper.init();
            MinecraftForge.EVENT_BUS.register((Object)new ButtonCache());
            MenuCustomizationProperties.loadProperties();
            updateCustomizeableMenuCache();
            MenuCustomization.initDone = true;
        }
    }
    
    public static void updateCustomizeableMenuCache() {
        try {
            if (!MenuCustomization.CUSTOMIZABLE_MENUS_FILE.exists()) {
                MenuCustomization.CUSTOMIZABLE_MENUS_FILE.createNewFile();
                PropertiesSerializer.writeProperties(new PropertiesSet("customizablemenus"), MenuCustomization.CUSTOMIZABLE_MENUS_FILE.getPath());
            }
            PropertiesSet s = PropertiesSerializer.getProperties(MenuCustomization.CUSTOMIZABLE_MENUS_FILE.getPath());
            if (s == null) {
                PropertiesSerializer.writeProperties(new PropertiesSet("customizablemenus"), MenuCustomization.CUSTOMIZABLE_MENUS_FILE.getPath());
                s = PropertiesSerializer.getProperties(MenuCustomization.CUSTOMIZABLE_MENUS_FILE.getPath());
            }
            final PropertiesSet s2 = new PropertiesSet("customizablemenus");
            for (final PropertiesSection sec : s.getProperties()) {
                String identifier = null;
                try {
                    if (isBlacklistedMenu(sec.getSectionType())) {
                        continue;
                    }
                    if (sec.getSectionType().equals("net.mehvahdjukaar.supplementaries.compat.configured.CustomConfigScreen")) {
                        identifier = sec.getSectionType();
                    }
                    else if (sec.getSectionType() != null && sec.getSectionType().length() > 5) {
                        Class.forName(sec.getSectionType(), false, MenuCustomization.class.getClassLoader());
                        identifier = sec.getSectionType();
                    }
                }
                catch (final Exception ex) {}
                if (identifier == null) {
                    identifier = getValidMenuIdentifierFor(sec.getSectionType());
                }
                s2.addProperties(new PropertiesSection(identifier));
            }
            MenuCustomization.customizableMenus = s2;
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    private static void syncCustomizeableMenusToFile() {
        PropertiesSerializer.writeProperties(MenuCustomization.customizableMenus, MenuCustomization.CUSTOMIZABLE_MENUS_FILE.getPath());
    }
    
    public static void enableCustomizationForMenu(final GuiScreen menu) {
        if (menu != null && !(menu instanceof CustomGuiBase)) {
            final String identifier = menu.getClass().getName();
            if (identifier != null && MenuCustomization.customizableMenus != null) {
                final PropertiesSection sec = new PropertiesSection(identifier);
                MenuCustomization.customizableMenus.addProperties(sec);
                syncCustomizeableMenusToFile();
            }
        }
    }
    
    public static void disableCustomizationForMenu(final GuiScreen menu) {
        if (menu != null && !(menu instanceof CustomGuiBase)) {
            final String identifier = menu.getClass().getName();
            if (identifier != null && MenuCustomization.customizableMenus != null) {
                final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
                for (final PropertiesSection sec : MenuCustomization.customizableMenus.getProperties()) {
                    if (!sec.getSectionType().equals(identifier)) {
                        l.add(sec);
                    }
                }
                MenuCustomization.customizableMenus = new PropertiesSet("customizablemenus");
                for (final PropertiesSection sec : l) {
                    MenuCustomization.customizableMenus.addProperties(sec);
                }
                syncCustomizeableMenusToFile();
            }
        }
    }
    
    public static boolean isMenuCustomizable(final GuiScreen menu) {
        if (!MenuCustomization.allowScreenCustomization) {
            return false;
        }
        if (menu != null) {
            if (menu instanceof CustomGuiBase) {
                return true;
            }
            final String identifier = menu.getClass().getName();
            if (identifier != null && MenuCustomization.customizableMenus != null) {
                final List<PropertiesSection> s = MenuCustomization.customizableMenus.getPropertiesOfType(identifier);
                if (s != null && !s.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static String getValidMenuIdentifierFor(final String identifier) {
        if (isBlacklistedMenu(identifier)) {
            return identifier;
        }
        if (CustomGuiLoader.guiExists(identifier)) {
            return identifier;
        }
        final SetupSharingEngine.MenuIdentifierDatabase db = SetupSharingEngine.getIdentifierDatabase();
        try {
            Class.forName(identifier, false, MenuCustomization.class.getClassLoader());
            return identifier;
        }
        catch (final Exception ex) {
            if (db != null) {
                final String s = db.findValidIdentifierFor(identifier);
                if (s != null) {
                    return s;
                }
            }
            return identifier;
        }
    }
    
    public static void reload() {
        if (MenuCustomization.initDone) {
            updateCustomizeableMenuCache();
            MenuCustomizationProperties.loadProperties();
        }
    }
    
    public static boolean isValidScreen(final GuiScreen screen) {
        return screen != null && Minecraft.func_71410_x().field_71462_r == screen;
    }
    
    public static void registerSound(final String key, final String path) {
        if (!MenuCustomization.sounds.contains(key)) {
            MenuCustomization.sounds.add(key);
        }
        SoundHandler.registerSound(key, path);
    }
    
    public static void unregisterSound(final String key) {
        if (MenuCustomization.sounds.contains(key)) {
            MenuCustomization.sounds.remove(key);
        }
        SoundHandler.unregisterSound(key);
    }
    
    public static void stopSounds() {
        for (final String s : MenuCustomization.sounds) {
            SoundHandler.stopSound(s);
        }
    }
    
    public static void resetSounds() {
        for (final String s : MenuCustomization.sounds) {
            SoundHandler.resetSound(s);
        }
    }
    
    public static boolean isSoundRegistered(final String key) {
        return MenuCustomization.sounds.contains(key);
    }
    
    public static List<String> getSounds() {
        return MenuCustomization.sounds;
    }
    
    public static boolean isCurrentMenuScrollable() {
        return MenuCustomization.isCurrentScrollable;
    }
    
    public static String generateRandomActionId() {
        final long ms = System.currentTimeMillis();
        final String s = UUID.randomUUID().toString();
        return s + ms;
    }
    
    public static boolean isNewMenu() {
        return MenuCustomization.isNewMenu;
    }
    
    public static void setIsNewMenu(final boolean b) {
        MenuCustomization.isNewMenu = b;
        MenuCustomization.eventsInstance.lastScreen = null;
    }
    
    public static void reloadCurrentMenu() {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null && isMenuCustomizable(s)) {
            setIsNewMenu(true);
            final SoftMenuReloadEvent e = new SoftMenuReloadEvent(s);
            MinecraftForge.EVENT_BUS.post((Event)e);
            Minecraft.func_71410_x().func_147108_a(s);
        }
    }
    
    public static void enableLayout(final String path) {
        try {
            final File f = new File(path);
            final String name = FileUtils.generateAvailableFilename(FancyMenu.getCustomizationPath().getPath(), Files.getNameWithoutExtension(path), "txt");
            FileUtils.copyFile(f, new File(FancyMenu.getCustomizationPath().getPath() + "/" + name));
            f.delete();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        CustomizationHelper.reloadSystemAndMenu();
    }
    
    public static void enableLayout(final MenuCustomizationProperties.LayoutProperties layout) {
        if (layout.path != null) {
            enableLayout(layout.path);
        }
    }
    
    public static void disableLayout(final String path) {
        try {
            final File f = new File(path);
            final String disPath = FancyMenu.getCustomizationPath().getPath() + "/.disabled";
            final String name = FileUtils.generateAvailableFilename(disPath, Files.getNameWithoutExtension(path), "txt");
            FileUtils.copyFile(f, new File(disPath + "/" + name));
            f.delete();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        CustomizationHelper.reloadSystemAndMenu();
    }
    
    public static void disableLayout(final MenuCustomizationProperties.LayoutProperties layout) {
        if (layout.path != null) {
            disableLayout(layout.path);
        }
    }
    
    public static boolean isBlacklistedMenu(final String menuIdentifierOrPartOfIdentifier) {
        return menuIdentifierOrPartOfIdentifier.startsWith("com.simibubi.create.") || menuIdentifierOrPartOfIdentifier.startsWith("de.keksuccino.panoramica.") || menuIdentifierOrPartOfIdentifier.startsWith("com.github.alexthe666.alexsmobs.") || menuIdentifierOrPartOfIdentifier.equals(TextEditorScreen.class.getName()) || menuIdentifierOrPartOfIdentifier.startsWith("de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement.") || menuIdentifierOrPartOfIdentifier.equals(ConfirmationScreen.class.getName()) || menuIdentifierOrPartOfIdentifier.startsWith("de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.actions.") || menuIdentifierOrPartOfIdentifier.startsWith("io.github.lgatodu47.screenshot_viewer.") || menuIdentifierOrPartOfIdentifier.startsWith("twilightforest.");
    }
    
    public static String getAbsoluteGameDirectoryPath(String path) {
        try {
            path = path.replace("\\", "/");
            final String gameDir = FancyMenu.getGameDirectory().getAbsolutePath().replace("\\", "/");
            if (!path.startsWith(gameDir)) {
                final String fixed = gameDir + "/" + path;
                return fixed;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return path;
    }
    
    static {
        MenuCustomization.initDone = false;
        MenuCustomization.sounds = new ArrayList<String>();
        CUSTOMIZABLE_MENUS_FILE = new File("config/fancymenu/customizablemenus.txt");
        MenuCustomization.isCurrentScrollable = false;
        MenuCustomization.isNewMenu = true;
        MenuCustomization.eventsInstance = new MenuCustomizationEvents();
        MenuCustomization.allowScreenCustomization = true;
    }
}
