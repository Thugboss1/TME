// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;
import com.google.common.io.Files;
import java.util.HashMap;
import de.keksuccino.konkrete.input.StringUtils;
import java.util.function.Consumer;
import java.util.Calendar;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.animation.ResourcePackAnimationRenderer;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import java.util.Map;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSet;
import java.util.Collection;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import java.util.UUID;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMYesNoPopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import java.awt.Color;
import java.io.InputStream;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomizationProperties;
import org.apache.commons.io.FileUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.File;

public class SetupSharingEngine
{
    public static final File MENU_IDENTIFIERS_DATABASE_FILE;
    public static final File FM_SETUPS_DIR;
    public static final File SETUP_BACKUP_DIR;
    protected static MenuIdentifierDatabase menuIdentifierDatabase;
    
    public static void init() {
        try {
            SetupSharingEngine.FM_SETUPS_DIR.mkdirs();
            SetupSharingEngine.SETUP_BACKUP_DIR.mkdirs();
            final ResourceLocation rl = new ResourceLocation("fancymenu", "menu_identifiers.db");
            final InputStream in = Minecraft.func_71410_x().func_110442_L().func_110536_a(rl).func_110527_b();
            if (in != null) {
                FileUtils.copyInputStreamToFile(in, SetupSharingEngine.MENU_IDENTIFIERS_DATABASE_FILE);
            }
            if (SetupSharingEngine.MENU_IDENTIFIERS_DATABASE_FILE.isFile()) {
                SetupSharingEngine.menuIdentifierDatabase = new MenuIdentifierDatabase(SetupSharingEngine.MENU_IDENTIFIERS_DATABASE_FILE);
            }
            MenuCustomizationProperties.loadProperties();
            MenuCustomization.updateCustomizeableMenuCache();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void importSetup() {
        try {
            final FMYesNoPopup importConfirmPop = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call) {
                    new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.setupsharing.import.enterpath", new String[0]), null, 240, call2 -> importSetupWithPathRaw(call2));
                    final FMTextInputPopup fmTextInputPopup;
                    final FMTextInputPopup pop = fmTextInputPopup;
                    PopupHandler.displayPopup((Popup)pop);
                }
                return;
            }, new String[] { Locals.localize("fancymenu.helper.setupsharing.import.confirm", new String[0]) });
            PopupHandler.displayPopup((Popup)importConfirmPop);
        }
        catch (final Exception e) {
            e.printStackTrace();
            displayImportErrorPopup();
        }
    }
    
    public static void importSetupFromSavedSetups() {
        try {
            final FMYesNoPopup importConfirmPop = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call) {
                    final ChooseSavedSetupPopup pop = new ChooseSavedSetupPopup(call2 -> {
                        if (call2 != null) {
                            importSetupWithPathRaw(call2.getPath());
                        }
                        return;
                    });
                    PopupHandler.displayPopup((Popup)pop);
                }
                return;
            }, new String[] { Locals.localize("fancymenu.helper.setupsharing.import.confirm", new String[0]) });
            PopupHandler.displayPopup((Popup)importConfirmPop);
        }
        catch (final Exception e) {
            e.printStackTrace();
            displayImportErrorPopup();
        }
    }
    
    protected static void importSetupWithPathRaw(String setupPath) {
        if (setupPath != null) {
            setupPath = CustomizationItemBase.fixBackslashPath(setupPath);
            try {
                final File appData = getFancyMenuAppData();
                if (appData != null) {
                    final File setup = new File(setupPath);
                    if (isValidSetup(setup.getPath())) {
                        final File temp = new File(appData.getPath() + "/temp/fancymenu_setup_temp_" + UUID.randomUUID());
                        temp.mkdirs();
                        copyTempImportPath(setup, temp, () -> backupCurrentSetup(() -> {
                            try {
                                final SetupImporter i = new SetupImporter(temp.getPath(), onFinished -> {
                                    if (onFinished.wasImportSuccessful()) {
                                        new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, () -> CustomizationHelper.reloadSystemAndMenu(), new String[] { Locals.localize("fancymenu.helper.setupsharing.import.success", new String[0]) });
                                        final FMNotificationPopup fmNotificationPopup;
                                        final FMNotificationPopup pop3 = fmNotificationPopup;
                                        PopupHandler.displayPopup((Popup)pop3);
                                    }
                                    else if (!onFinished.wasCanceledByUser()) {
                                        displayImportErrorPopup();
                                    }
                                    try {
                                        FileUtils.deleteDirectory(temp);
                                    }
                                    catch (final Exception e3) {
                                        e3.printStackTrace();
                                    }
                                    return;
                                });
                                i.startImport();
                            }
                            catch (final Exception e2) {
                                e2.printStackTrace();
                                displayImportErrorPopup();
                            }
                        }));
                    }
                    else {
                        final FMNotificationPopup pop2 = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("fancymenu.helper.setupsharing.import.invalidsetup", new String[0]) });
                        PopupHandler.displayPopup((Popup)pop2);
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
                displayImportErrorPopup();
            }
        }
    }
    
    protected static void displayImportErrorPopup() {
        final FMNotificationPopup pop = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, () -> CustomizationHelper.reloadSystemAndMenu(), new String[] { Locals.localize("fancymenu.helper.setupsharing.import.error", new String[0]) });
        PopupHandler.displayPopup((Popup)pop);
    }
    
    public static void exportSetup() {
        try {
            final FMYesNoPopup exportConfirmPopup = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call) {
                    final String setupNameDefault = "exported_fm_setup_" + getTimestamp();
                    new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.setupsharing.export.entername", new String[0]), null, 240, call2 -> {
                        if (call2 != null) {
                            new Thread(() -> {
                                String setupName = call2;
                                if (setupName.replace(" ", "").equals("")) {
                                    setupName = setupNameDefault;
                                }
                                final StatusPopup exportBlockerPopup = new StatusPopup(Locals.localize("fancymenu.helper.setupsharing.import.exportingsetup", new String[0]));
                                PopupHandler.displayPopup((Popup)exportBlockerPopup);
                                try {
                                    SetupSharingEngine.FM_SETUPS_DIR.mkdirs();
                                    final List<String> unableToExportList = exportSetupRaw(SetupSharingEngine.FM_SETUPS_DIR.getPath(), setupName);
                                    if (unableToExportList != null) {
                                        if (unableToExportList.isEmpty()) {
                                            displayExportSuccessPopup(SetupSharingEngine.FM_SETUPS_DIR);
                                        }
                                        else {
                                            displayFailedToExportSomeElementsPopup(unableToExportList, SetupSharingEngine.FM_SETUPS_DIR);
                                        }
                                    }
                                    else {
                                        displayExportErrorPopup();
                                    }
                                }
                                catch (final Exception e2) {
                                    e2.printStackTrace();
                                    displayExportErrorPopup();
                                }
                                exportBlockerPopup.setDisplayed((boolean)(0 != 0));
                            }).start();
                        }
                        return;
                    });
                    final FMTextInputPopup fmTextInputPopup;
                    final FMTextInputPopup pop = fmTextInputPopup;
                    pop.setText(setupNameDefault);
                    PopupHandler.displayPopup((Popup)pop);
                }
                return;
            }, new String[] { Locals.localize("fancymenu.helper.setupsharing.export.confirm", new String[0]) });
            PopupHandler.displayPopup((Popup)exportConfirmPopup);
        }
        catch (final Exception e) {
            e.printStackTrace();
            displayExportErrorPopup();
        }
    }
    
    protected static void copyTempImportPath(final File setup, final File temp, final Runnable onFinish) {
        new Thread(() -> {
            try {
                final StatusPopup copyBlockerPopup = new StatusPopup(Locals.localize("fancymenu.helper.setupsharing.import.preparing", new String[0]));
                PopupHandler.displayPopup((Popup)copyBlockerPopup);
                FileUtils.copyDirectory(setup, temp);
                copyBlockerPopup.setDisplayed(false);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            onFinish.run();
        }).start();
    }
    
    protected static void backupCurrentSetup(final Runnable onFinish) {
        new Thread(() -> {
            try {
                final StatusPopup backupBlockerPopup = new StatusPopup(Locals.localize("fancymenu.helper.setupsharing.restore.backingup", new String[0]));
                PopupHandler.displayPopup((Popup)backupBlockerPopup);
                SetupSharingEngine.SETUP_BACKUP_DIR.mkdirs();
                deleteOldBackups();
                exportSetupRaw(SetupSharingEngine.SETUP_BACKUP_DIR.getPath(), "fm_setup_backup_" + getTimestamp());
                backupBlockerPopup.setDisplayed(false);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            onFinish.run();
        }).start();
    }
    
    protected static void deleteOldBackups() {
        try {
            final File[] backups = SetupSharingEngine.SETUP_BACKUP_DIR.listFiles();
            sortByDateModified(backups);
            final List<File> backupsList = new ArrayList<File>();
            for (final File f : backups) {
                if (isValidSetup(f.getPath())) {
                    backupsList.add(f);
                }
            }
            final List<File> delete = new ArrayList<File>();
            final int maxBackups = 5;
            int backupsCount = backupsList.size();
            int i = 0;
            while (backupsCount > maxBackups - 1) {
                delete.add(backupsList.get(i));
                ++i;
                --backupsCount;
            }
            for (final File f2 : delete) {
                FancyMenu.LOGGER.info("[FANCYMENU] Deleting old setup backup: " + f2.getPath());
                FileUtils.deleteDirectory(f2);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected static File[] sortByDateModified(final File[] files) {
        try {
            Arrays.sort(files, Comparator.comparingLong(File::lastModified));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return files;
    }
    
    protected static boolean generateUnableToExportLog(final List<String> list, final File exportTo) {
        try {
            final List<String> l = new ArrayList<String>();
            l.add("UNABLE TO EXPORT SOME SETUP ELEMENTS:");
            l.add("");
            l.addAll(list);
            final File exportFailsFile = new File(exportTo.getPath() + "/export_fail_log_" + getTimestamp() + ".txt");
            exportFailsFile.createNewFile();
            de.keksuccino.konkrete.file.FileUtils.writeTextToFile(exportFailsFile, false, (String[])l.toArray(new String[0]));
            CustomizationHelper.openFile(exportFailsFile);
            return true;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    protected static void displayExportErrorPopup() {
        final FMNotificationPopup pop = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("fancymenu.helper.setupsharing.export.error", new String[0]) });
        PopupHandler.displayPopup((Popup)pop);
    }
    
    protected static void displayExportSuccessPopup(final File exportTo) {
        final FMYesNoPopup pop = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
            try {
                if (call2) {
                    CustomizationHelper.openFile(exportTo);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
                displayExportErrorPopup();
            }
            return;
        }, new String[] { Locals.localize("fancymenu.helper.setupsharing.export.success", new String[0]) });
        PopupHandler.displayPopup((Popup)pop);
    }
    
    protected static void displayFailedToExportSomeElementsPopup(final List<String> unableToExportList, final File exportTo) {
        final FMYesNoPopup pop = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
            if (call2 && !generateUnableToExportLog(unableToExportList, exportTo)) {
                displayExportErrorPopup();
            }
            displayExportSuccessPopup(exportTo);
            return;
        }, new String[] { Locals.localize("fancymenu.helper.setupsharing.export.unabletoexport", new String[] { "" + unableToExportList.size() }) });
        PopupHandler.displayPopup((Popup)pop);
    }
    
    public static List<String> exportSetupRaw(final String baseDir, final String setupName) {
        final List<String> unableToExport = new ArrayList<String>();
        try {
            if (baseDir == null) {
                return null;
            }
            if (setupName == null) {
                return null;
            }
            final File exportToTemp = new File(Minecraft.func_71410_x().field_71412_D, "fm_export_temp_folder_" + UUID.randomUUID());
            final File exportToTempSetup = new File(exportToTemp.getPath() + "/setup");
            exportToTempSetup.mkdirs();
            final List<PropertiesSet> layouts = new ArrayList<PropertiesSet>();
            layouts.addAll(MenuCustomizationProperties.getProperties());
            layouts.addAll(MenuCustomizationProperties.getDisabledProperties());
            final List<String> exportedResources = new ArrayList<String>();
            final List<String> failedToExportResources = new ArrayList<String>();
            for (final PropertiesSet l : layouts) {
                for (final String s : getLayoutResources(l)) {
                    try {
                        if (exportedResources.contains(s) || failedToExportResources.contains(s)) {
                            continue;
                        }
                        final File oriFile = new File(s);
                        if (oriFile.isFile()) {
                            final File target = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(oriFile.getPath()));
                            final File targetParent = target.getParentFile();
                            if (targetParent != null) {
                                targetParent.mkdirs();
                            }
                            FileUtils.copyFile(oriFile, target);
                            exportedResources.add(s);
                        }
                        else if (oriFile.isDirectory()) {
                            final String targetDir = exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(oriFile.getPath());
                            final File target2 = new File(targetDir);
                            target2.mkdirs();
                            FileUtils.copyDirectory(oriFile, target2);
                            exportedResources.add(s);
                        }
                        if (exportedResources.contains(s)) {
                            continue;
                        }
                        failedToExportResources.add(s);
                    }
                    catch (final Exception e2) {
                        if (!failedToExportResources.contains(s)) {
                            failedToExportResources.add(s);
                        }
                        e2.printStackTrace();
                    }
                }
            }
            for (final String s2 : failedToExportResources) {
                unableToExport.add("RESOURCE: " + s2);
            }
            final List<String> exportedAnimations = new ArrayList<String>();
            final List<String> failedToExportAnimations = new ArrayList<String>();
            for (final AdvancedAnimationMeta m : getAnimationMetas()) {
                try {
                    if (m.propertiesPath != null) {
                        if (exportedAnimations.contains(m.name) || failedToExportAnimations.contains(m.name)) {
                            continue;
                        }
                        if (m.type == AnimationType.LEGACY) {
                            final File aniPath = new File(m.propertiesPath);
                            if (aniPath.isDirectory()) {
                                exportedAnimations.add(m.name);
                            }
                        }
                        if (m.type == AnimationType.PACK) {
                            final File propsPath = new File(m.propertiesPath);
                            final File resPath = new File(m.resourcesPath);
                            File packMetaPath = null;
                            try {
                                packMetaPath = resPath.getAbsoluteFile().getParentFile();
                                if (packMetaPath != null) {
                                    packMetaPath = packMetaPath.getParentFile();
                                }
                                if (packMetaPath != null) {
                                    packMetaPath = new File(packMetaPath.getPath() + "/pack.mcmeta");
                                }
                            }
                            catch (final Exception e3) {
                                e3.printStackTrace();
                            }
                            if (propsPath.isDirectory() && resPath.isDirectory()) {
                                final File resTarget = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(resPath.getPath()));
                                resTarget.mkdirs();
                                FileUtils.copyDirectory(resPath, resTarget);
                                if (packMetaPath != null && packMetaPath.isFile()) {
                                    final File packMetaTarget = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(packMetaPath.getPath()));
                                    FileUtils.copyFile(packMetaPath, packMetaTarget);
                                    exportedAnimations.add(m.name);
                                }
                            }
                        }
                        if (m.type == AnimationType.LMR) {
                            final File propsPath = new File(m.propertiesPath);
                            final File resPath = new File(m.resourcesPath);
                            if (propsPath.isDirectory() && resPath.isDirectory()) {
                                final File resTarget2 = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(resPath.getPath()));
                                resTarget2.mkdirs();
                                FileUtils.copyDirectory(resPath, resTarget2);
                                exportedAnimations.add(m.name);
                            }
                        }
                        if (exportedAnimations.contains(m.name) || failedToExportAnimations.contains(m.name)) {
                            continue;
                        }
                        failedToExportAnimations.add(m.name);
                    }
                    else {
                        if (failedToExportAnimations.contains(m.name)) {
                            continue;
                        }
                        failedToExportAnimations.add(m.name);
                    }
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                    if (failedToExportAnimations.contains(m.name)) {
                        continue;
                    }
                    failedToExportAnimations.add(m.name);
                }
            }
            for (final String s : failedToExportAnimations) {
                unableToExport.add("ANIMATION: " + s);
            }
            try {
                final String splashPath = (String)FancyMenu.config.getOrDefault("splashtextfile", (Object)"");
                if (splashPath.toLowerCase().endsWith(".txt")) {
                    final File splashFile = new File(splashPath);
                    if (splashFile.isFile()) {
                        final File parent = splashFile.getParentFile();
                        if (parent != null) {
                            final File targetParent2 = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(parent.getPath()));
                            targetParent2.mkdirs();
                        }
                        final File copyTo = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/" + getShortPath(splashFile.getPath()));
                        FileUtils.copyFile(splashFile, copyTo);
                    }
                    else {
                        unableToExport.add("CONFIG: CUSTOM VANILLA SPLASH FILE: " + splashPath);
                    }
                }
            }
            catch (final Exception e4) {
                unableToExport.add("CONFIG: CUSTOM VANILLA SPLASH FILE: " + (String)FancyMenu.config.getOrDefault("splashtextfile", (Object)""));
                e4.printStackTrace();
            }
            try {
                final File fmDir = FancyMenu.MOD_DIR;
                final File target3 = new File(exportToTempSetup.getAbsolutePath().replace("\\", "/") + "/config/fancymenu");
                target3.mkdirs();
                FileUtils.copyDirectory(fmDir, target3);
            }
            catch (final Exception e4) {
                e4.printStackTrace();
                return null;
            }
            writeSetupPropertiesFile(exportToTemp.getAbsolutePath().replace("\\", "/") + "/setup.properties");
            try {
                final String uniqueSetupName = getUniqueSetupName(baseDir, setupName);
                final File exportTo = new File(baseDir + "/" + uniqueSetupName);
                exportTo.mkdirs();
                FileUtils.copyDirectory(exportToTemp, exportTo);
                FileUtils.deleteDirectory(exportToTemp);
            }
            catch (final Exception e4) {
                e4.printStackTrace();
                return null;
            }
            return unableToExport;
        }
        catch (final Exception e5) {
            e5.printStackTrace();
            return null;
        }
    }
    
    protected static String getUniqueSetupName(final String baseDir, final String name) {
        String s = name;
        try {
            File f = new File(baseDir + "/" + name);
            int i = 2;
            while (f.isDirectory()) {
                s = name + "_" + i;
                ++i;
                f = new File(baseDir + "/" + s);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return s;
    }
    
    public static boolean isValidSetup(final String pathToSetup) {
        try {
            final File setupRoot = new File(pathToSetup);
            if (setupRoot.isDirectory()) {
                final File instance = new File(setupRoot.getPath() + "/setup");
                final File props = new File(setupRoot.getPath() + "/setup.properties");
                return instance.isDirectory() && props.isFile();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    protected static void writeSetupPropertiesFile(final String saveToPathWithFileName) {
        try {
            final PropertiesSet set = new PropertiesSet("fancymenu_setup");
            final PropertiesSection meta = new PropertiesSection("setup-meta");
            meta.addEntry("modloader", "forge");
            meta.addEntry("mcversion", "1.12.2");
            meta.addEntry("fmversion", "2.14.9");
            set.addProperties(meta);
            final PropertiesSection mods = new PropertiesSection("mod-list");
            final int i = 1;
            for (final ModContainer info : Loader.instance().getActiveModList()) {
                final String id = info.getModId();
                if (!id.equals("fancymenu") && !id.equals("konkrete") && !id.equals("loadmyresources") && !id.equals("forge") && !id.equals("mcp") && !id.equals("minecraft") && !id.equals("fml")) {
                    mods.addEntry("" + i, id);
                }
            }
            set.addProperties(mods);
            PropertiesSerializer.writeProperties(set, saveToPathWithFileName);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static SetupProperties deserializePropertiesFile(final String propsFilePath) {
        final SetupProperties sp = new SetupProperties();
        try {
            final PropertiesSet set = PropertiesSerializer.getProperties(propsFilePath);
            if (set != null) {
                final List<PropertiesSection> metas = set.getPropertiesOfType("setup-meta");
                if (!metas.isEmpty()) {
                    final PropertiesSection meta = metas.get(0);
                    sp.modLoader = meta.getEntryValue("modloader");
                    sp.mcVersion = meta.getEntryValue("mcversion");
                    sp.fmVersion = meta.getEntryValue("fmversion");
                }
                final List<PropertiesSection> modLists = set.getPropertiesOfType("mod-list");
                if (!modLists.isEmpty()) {
                    final PropertiesSection modList = modLists.get(0);
                    for (final Map.Entry<String, String> m : modList.getEntries().entrySet()) {
                        sp.modList.add(m.getValue());
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return sp;
    }
    
    protected static List<String> getLayoutResources(final PropertiesSet layout) {
        final List<String> l = new ArrayList<String>();
        for (final PropertiesSection s : layout.getPropertiesOfType("customization")) {
            final String action = s.getEntryValue("action");
            if (action != null) {
                for (final Map.Entry<String, String> m : s.getEntries().entrySet()) {
                    if (action.equalsIgnoreCase("addbutton") && m.getKey() != null && m.getKey().equals("value")) {
                        continue;
                    }
                    final String shortPath = CustomizationItemBase.fixBackslashPath(getShortPath(CustomizationItemBase.fixBackslashPath(m.getValue())));
                    if (shortPath == null) {
                        continue;
                    }
                    final File f = new File(shortPath);
                    if (m.getValue().replace(" ", "").equals("") || !f.exists() || shortPath.endsWith("config/fancymenu") || shortPath.endsWith("config/fancymenu/")) {
                        continue;
                    }
                    l.add(shortPath);
                }
            }
        }
        return l;
    }
    
    public static String getShortPath(String path) {
        if (path == null) {
            return null;
        }
        path = CustomizationItemBase.fixBackslashPath(path);
        final File pathRaw = new File(path);
        if (!pathRaw.exists()) {
            return null;
        }
        final File home = Minecraft.func_71410_x().field_71412_D;
        if (pathRaw.getAbsolutePath().replace("\\", "/").startsWith(home.getAbsolutePath().replace("\\", "/"))) {
            path = pathRaw.getAbsolutePath().replace("\\", "/").replace(home.getAbsolutePath().replace("\\", "/"), "");
            if (path.startsWith("\\") || path.startsWith("/")) {
                path = path.substring(1);
            }
        }
        return CustomizationItemBase.fixBackslashPath(path);
    }
    
    protected static List<AdvancedAnimationMeta> getAnimationMetas() {
        final List<AdvancedAnimationMeta> l = new ArrayList<AdvancedAnimationMeta>();
        for (final String s : AnimationHandler.getCustomAnimationNames()) {
            final AdvancedAnimationMeta meta = new AdvancedAnimationMeta();
            meta.name = s;
            if (AnimationHandler.animationExists(s)) {
                final AdvancedAnimationMeta tempMeta = getAdvancedAnimationMeta(s);
                if (tempMeta != null) {
                    meta.type = tempMeta.type;
                    meta.propertiesPath = tempMeta.propertiesPath;
                    meta.resourcesPath = tempMeta.resourcesPath;
                }
            }
            l.add(meta);
        }
        return l;
    }
    
    public static AdvancedAnimationMeta getAdvancedAnimationMeta(final String advancedAnimationName) {
        if (AnimationHandler.animationExists(advancedAnimationName)) {
            final IAnimationRenderer a = AnimationHandler.getAnimation(advancedAnimationName);
            final AdvancedAnimationMeta meta = new AdvancedAnimationMeta();
            meta.name = advancedAnimationName;
            if (a instanceof AdvancedAnimation) {
                meta.propertiesPath = ((AdvancedAnimation)a).propertiesPath;
                final IAnimationRenderer mainAni = ((AdvancedAnimation)a).getMainAnimationRenderer();
                if (mainAni == null) {
                    return null;
                }
                if (!(mainAni instanceof ResourcePackAnimationRenderer)) {
                    meta.type = AnimationType.LEGACY;
                    return meta;
                }
                final String namespace = ((ResourcePackAnimationRenderer)mainAni).getPath();
                final File lmrAni = new File(Minecraft.func_71410_x().field_71412_D, "resources/" + namespace);
                if (lmrAni.isDirectory()) {
                    meta.type = AnimationType.LMR;
                    meta.resourcesPath = lmrAni.getPath();
                    return meta;
                }
                final File resPackDir = new File(Minecraft.func_71410_x().field_71412_D, "resourcepacks");
                if (resPackDir.isDirectory()) {
                    for (final File f : resPackDir.listFiles()) {
                        final File packAni = new File(f.getPath() + "/assets/" + namespace);
                        if (packAni.isDirectory()) {
                            meta.type = AnimationType.PACK;
                            meta.resourcesPath = packAni.getPath();
                            return meta;
                        }
                    }
                }
            }
        }
        return null;
    }
    
    public static String getTimestamp() {
        final Calendar c = Calendar.getInstance();
        final int day = c.get(5);
        final int month = c.get(2) + 1;
        final int year = c.get(1);
        final int hour = c.get(11);
        final int min = c.get(12);
        final int sec = c.get(13);
        return day + "-" + month + "-" + year + "-" + hour + "-" + min + "-" + sec;
    }
    
    public static File getFancyMenuAppData() {
        try {
            String appDataDir = null;
            final String osName = System.getProperty("os.name").toLowerCase();
            if (osName.contains("win")) {
                appDataDir = System.getenv("AppData");
            }
            else {
                appDataDir = System.getProperty("user.home");
            }
            if (appDataDir != null) {
                appDataDir += "/fancymenu";
                final File f = new File(appDataDir);
                f.mkdirs();
                return f;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static MenuIdentifierDatabase getIdentifierDatabase() {
        return SetupSharingEngine.menuIdentifierDatabase;
    }
    
    static {
        MENU_IDENTIFIERS_DATABASE_FILE = new File(Minecraft.func_71410_x().field_71412_D, "config/fancymenu/menu_identifiers.db");
        FM_SETUPS_DIR = new File(Minecraft.func_71410_x().field_71412_D, "fancymenu_setups/exported_setups");
        SETUP_BACKUP_DIR = new File(Minecraft.func_71410_x().field_71412_D, "fancymenu_setups/.backups");
        SetupSharingEngine.menuIdentifierDatabase = null;
    }
    
    public static class AdvancedAnimationMeta
    {
        public String name;
        public String propertiesPath;
        public String resourcesPath;
        public AnimationType type;
    }
    
    public enum AnimationType
    {
        LEGACY, 
        LMR, 
        PACK;
    }
    
    public static class SetupProperties
    {
        public String modLoader;
        public String mcVersion;
        public String fmVersion;
        public List<String> modList;
        
        public SetupProperties() {
            this.modList = new ArrayList<String>();
        }
    }
    
    public static class SetupImporter
    {
        protected volatile String setupPath;
        protected volatile File setupPropertiesPath;
        protected volatile SetupProperties setupProperties;
        protected volatile File setupInstancePath;
        protected volatile Consumer<SetupImporter> onFinished;
        protected volatile boolean importSuccessful;
        protected volatile boolean canceledByUser;
        protected volatile boolean doStep;
        protected volatile int step;
        protected volatile boolean isThreadRunning;
        protected volatile StatusPopup importBlockerPopup;
        
        public SetupImporter(final String setupPath, final Consumer<SetupImporter> onFinished) {
            this.onFinished = null;
            this.importSuccessful = false;
            this.canceledByUser = false;
            this.doStep = true;
            this.step = 1;
            this.isThreadRunning = true;
            this.importBlockerPopup = null;
            this.onFinished = onFinished;
            this.setupPath = setupPath;
            if (this.setupPath != null) {
                this.setupInstancePath = new File(this.setupPath + "/setup");
                this.setupPropertiesPath = new File(this.setupPath + "/setup.properties");
                if (this.isValidSetup()) {
                    this.setupProperties = SetupSharingEngine.deserializePropertiesFile(this.setupPropertiesPath.getPath());
                }
            }
        }
        
        public void startImport() {
            if (this.isValidSetup()) {
                new Thread(() -> {
                    while (this.isThreadRunning) {
                        try {
                            if (this.doStep) {
                                if (this.step == 1 && this.setupProperties.modLoader != null) {
                                    if (!this.setupProperties.modLoader.equals("forge")) {
                                        this.doStep = false;
                                        new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                                            if (call) {
                                                this.step = 2;
                                                this.doStep = (1 != 0);
                                            }
                                            else {
                                                this.finish((boolean)(1 != 0));
                                            }
                                            return;
                                        }, StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.differentmodloader", new String[] { this.setupProperties.modLoader, "forge" }), "%n%"));
                                        final FMYesNoPopup fmYesNoPopup;
                                        final FMYesNoPopup pop = fmYesNoPopup;
                                        PopupHandler.displayPopup((Popup)pop);
                                    }
                                    else {
                                        this.step = 2;
                                    }
                                }
                                if (this.step == 2 && this.setupProperties.mcVersion != null) {
                                    if (!this.setupProperties.mcVersion.equals("1.12.2")) {
                                        this.doStep = false;
                                        new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                                            if (call) {
                                                this.step = 3;
                                                this.doStep = (1 != 0);
                                            }
                                            else {
                                                this.finish((boolean)(1 != 0));
                                            }
                                            return;
                                        }, StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.differentmcversion", new String[] { this.setupProperties.mcVersion, "1.12.2" }), "%n%"));
                                        final FMYesNoPopup fmYesNoPopup2;
                                        final FMYesNoPopup pop2 = fmYesNoPopup2;
                                        PopupHandler.displayPopup((Popup)pop2);
                                    }
                                    else {
                                        this.step = 3;
                                    }
                                }
                                if (this.step == 3 && this.setupProperties.fmVersion != null) {
                                    if (!this.setupProperties.fmVersion.equals("2.14.9")) {
                                        this.doStep = false;
                                        new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                                            if (call) {
                                                this.step = 4;
                                                this.doStep = (1 != 0);
                                            }
                                            else {
                                                this.finish((boolean)(1 != 0));
                                            }
                                            return;
                                        }, StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.differentfmversion", new String[] { this.setupProperties.fmVersion, "2.14.9" }), "%n%"));
                                        final FMYesNoPopup fmYesNoPopup3;
                                        final FMYesNoPopup pop3 = fmYesNoPopup3;
                                        PopupHandler.displayPopup((Popup)pop3);
                                    }
                                    else {
                                        this.step = 4;
                                    }
                                }
                                if (this.step == 4) {
                                    this.step = 5;
                                }
                                if (this.step == 5) {
                                    if (!this.allMenuIdentifiersValid()) {
                                        this.doStep = false;
                                        new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                                            if (call) {
                                                this.fixMenuIdentifiers();
                                            }
                                            this.step = 6;
                                            this.doStep = (1 != 0);
                                            return;
                                        }, StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.invalididentifiers", new String[0]), "%n%"));
                                        final FMYesNoPopup fmYesNoPopup4;
                                        final FMYesNoPopup pop4 = fmYesNoPopup4;
                                        PopupHandler.displayPopup((Popup)pop4);
                                    }
                                    else {
                                        this.step = 6;
                                    }
                                }
                                if (this.step == 6) {
                                    try {
                                        PopupHandler.displayPopup((Popup)(this.importBlockerPopup = new StatusPopup(Locals.localize("fancymenu.helper.setupsharing.import.importingsetup", new String[0]))));
                                        if (this.setupInstancePath.isDirectory()) {
                                            final File targetRaw = Minecraft.func_71410_x().field_71412_D;
                                            final File targetDir = new File(targetRaw.getAbsolutePath().replace("\\", "/"));
                                            if (targetDir.isDirectory()) {
                                                try {
                                                    final File fmFolder = FancyMenu.MOD_DIR;
                                                    new File(fmFolder.getPath() + "/customization");
                                                    final File file;
                                                    final File customizationFolder = file;
                                                    new File(fmFolder.getPath() + "/customizablemenus.txt");
                                                    final File file2;
                                                    final File customizableMenusFile = file2;
                                                    if (customizationFolder.isDirectory()) {
                                                        FileUtils.deleteDirectory(customizationFolder);
                                                    }
                                                    if (customizableMenusFile.isFile()) {
                                                        FileUtils.forceDelete(customizableMenusFile);
                                                    }
                                                    if (fmFolder.isDirectory()) {
                                                        try {
                                                            FileUtils.deleteDirectory(fmFolder);
                                                        }
                                                        catch (final Exception e3) {
                                                            e3.printStackTrace();
                                                        }
                                                    }
                                                }
                                                catch (final Exception e4) {
                                                    e4.printStackTrace();
                                                }
                                                FileUtils.copyDirectory(this.setupInstancePath, targetDir);
                                                this.importSuccessful = true;
                                                this.finish(false);
                                                FancyMenu.LOGGER.info("[FANCYMENU] Setup successfully imported!");
                                            }
                                        }
                                    }
                                    catch (final Exception e5) {
                                        e5.printStackTrace();
                                        this.finish(false);
                                    }
                                }
                            }
                        }
                        catch (final Exception e6) {
                            e6.printStackTrace();
                            this.finish(false);
                        }
                        try {
                            Thread.sleep(100L);
                        }
                        catch (final Exception e7) {
                            e7.printStackTrace();
                            this.finish(false);
                        }
                    }
                }).start();
            }
            else {
                this.finish(false);
            }
        }
        
        protected void finish(final boolean canceledByUser) {
            this.canceledByUser = canceledByUser;
            this.doStep = false;
            this.step = -10000;
            this.isThreadRunning = false;
            if (this.importBlockerPopup != null) {
                this.importBlockerPopup.setDisplayed(false);
            }
            if (this.onFinished != null) {
                this.onFinished.accept(this);
            }
        }
        
        public boolean isValidSetup() {
            return this.setupInstancePath != null && this.setupPropertiesPath != null && this.setupPropertiesPath.isFile() && this.setupInstancePath.isDirectory();
        }
        
        public boolean wasImportSuccessful() {
            return this.importSuccessful;
        }
        
        public boolean wasCanceledByUser() {
            return this.canceledByUser;
        }
        
        protected boolean allMenuIdentifiersValid() {
            try {
                for (final Map.Entry<String, PropertiesSet> m : this.getLayouts().entrySet()) {
                    List<PropertiesSection> metas = m.getValue().getPropertiesOfType("customization-meta");
                    if (metas.isEmpty()) {
                        metas = m.getValue().getPropertiesOfType("type-meta");
                    }
                    if (!metas.isEmpty()) {
                        final PropertiesSection meta = metas.get(0);
                        final String identifier = meta.getEntryValue("identifier");
                        if (identifier != null && !this.isValidMenuIdentifier(identifier)) {
                            return false;
                        }
                        continue;
                    }
                }
                final File customizableMenusFile = new File(this.setupInstancePath.getPath() + "/config/fancymenu/customizablemenus.txt");
                if (customizableMenusFile.isFile()) {
                    final PropertiesSet menus = PropertiesSerializer.getProperties(customizableMenusFile.getPath());
                    if (menus != null) {
                        for (final PropertiesSection sec : menus.getProperties()) {
                            if (!this.isValidMenuIdentifier(sec.getSectionType())) {
                                return false;
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return true;
        }
        
        protected void fixMenuIdentifiers() {
            try {
                for (final Map.Entry<String, PropertiesSet> m : this.getLayouts().entrySet()) {
                    List<PropertiesSection> metas = m.getValue().getPropertiesOfType("customization-meta");
                    if (metas.isEmpty()) {
                        metas = m.getValue().getPropertiesOfType("type-meta");
                    }
                    if (!metas.isEmpty()) {
                        final PropertiesSection meta = metas.get(0);
                        final String identifier = meta.getEntryValue("identifier");
                        if (identifier == null || this.isValidMenuIdentifier(identifier)) {
                            continue;
                        }
                        final String fixedIdentifier = SetupSharingEngine.menuIdentifierDatabase.findValidIdentifierFor(identifier);
                        if (fixedIdentifier != null) {
                            meta.removeEntry("identifier");
                            meta.addEntry("identifier", fixedIdentifier);
                            PropertiesSerializer.writeProperties((PropertiesSet)m.getValue(), (String)m.getKey());
                            FancyMenu.LOGGER.info("[FANCYMENU] SETUP IMPORT: Identifier fixed: " + identifier + " -> " + fixedIdentifier);
                        }
                        else {
                            FancyMenu.LOGGER.warn("[FANCYMENU] SETUP IMPORT: Unable to fix identifier: " + identifier);
                        }
                    }
                }
                final File customizableMenusFile = new File(this.setupInstancePath.getPath() + "/config/fancymenu/customizablemenus.txt");
                if (customizableMenusFile.isFile()) {
                    final PropertiesSet menus = PropertiesSerializer.getProperties(customizableMenusFile.getPath());
                    if (menus != null) {
                        int fixed = 0;
                        final PropertiesSet newMenus = new PropertiesSet("customizablemenus");
                        for (final PropertiesSection sec : menus.getProperties()) {
                            if (!this.isValidMenuIdentifier(sec.getSectionType())) {
                                final String fixedIdentifier2 = SetupSharingEngine.menuIdentifierDatabase.findValidIdentifierFor(sec.getSectionType());
                                if (fixedIdentifier2 != null) {
                                    final PropertiesSection newSec = new PropertiesSection(fixedIdentifier2);
                                    newMenus.addProperties(newSec);
                                    ++fixed;
                                    FancyMenu.LOGGER.info("[FANCYMENU] SETUP IMPORT: CUSTOMIZABLE MENUS FILE: Identifier fixed: " + sec.getSectionType() + " -> " + fixedIdentifier2);
                                }
                                else {
                                    newMenus.addProperties(sec);
                                    FancyMenu.LOGGER.warn("[FANCYMENU] SETUP IMPORT: CUSTOMIZABLE MENUS FILE: Unable to fix identifier: " + sec.getSectionType());
                                }
                            }
                            else {
                                newMenus.addProperties(sec);
                            }
                        }
                        if (fixed > 0) {
                            PropertiesSerializer.writeProperties(newMenus, customizableMenusFile.getPath());
                            FancyMenu.LOGGER.warn("[FANCYMENU] SETUP IMPORT: CUSTOMIZABLE MENUS FILE: Fixed identifiers successfully written to file!");
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        
        protected Map<String, PropertiesSet> getLayouts() {
            final Map<String, PropertiesSet> m = new HashMap<String, PropertiesSet>();
            try {
                if (this.setupInstancePath != null) {
                    final File cusPath = new File(this.setupInstancePath.getPath() + "/config/fancymenu/customization");
                    final File disPath = new File(this.setupInstancePath.getPath() + "/config/fancymenu/customization/.disabled");
                    if (cusPath.isDirectory()) {
                        final List<File> layouts = new ArrayList<File>();
                        layouts.addAll(Arrays.asList(cusPath.listFiles()));
                        if (disPath.isDirectory()) {
                            layouts.addAll(Arrays.asList(disPath.listFiles()));
                        }
                        for (final File f : layouts) {
                            if (f.isFile() && f.getName().toLowerCase().endsWith(".txt")) {
                                final PropertiesSet set = PropertiesSerializer.getProperties(f.getPath());
                                if (set == null) {
                                    continue;
                                }
                                m.put(f.getPath(), set);
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return m;
        }
        
        protected boolean isValidMenuIdentifier(final String identifier) {
            try {
                if (identifier.equals("%fancymenu:universal_layout%")) {
                    return true;
                }
                if (!this.isCustomGuiName(identifier)) {
                    Class.forName(identifier, false, SetupSharingEngine.class.getClassLoader());
                }
                return true;
            }
            catch (final Exception ex) {
                return false;
            }
        }
        
        protected boolean isCustomGuiName(final String name) {
            return this.getCustomGuiNames().contains(name);
        }
        
        protected List<String> getCustomGuiNames() {
            final List<String> l = new ArrayList<String>();
            try {
                if (this.setupInstancePath != null) {
                    final File guiPath = new File(this.setupInstancePath.getPath() + "/config/fancymenu/customguis");
                    if (guiPath.isDirectory()) {
                        for (final File f : guiPath.listFiles()) {
                            if (f.isFile() && f.getName().toLowerCase().endsWith(".txt")) {
                                l.add(Files.getNameWithoutExtension(f.getPath()));
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return l;
        }
    }
    
    public static class MenuIdentifierDatabase
    {
        protected List<List<String>> identifierGroups;
        
        public MenuIdentifierDatabase(final File dbFile) {
            this.identifierGroups = new ArrayList<List<String>>();
            try {
                final PropertiesSet set = PropertiesSerializer.getProperties(dbFile.getPath());
                if (set != null) {
                    for (final PropertiesSection s : set.getPropertiesOfType("identifier-group")) {
                        final List<String> l = new ArrayList<String>();
                        for (final Map.Entry<String, String> m : s.getEntries().entrySet()) {
                            l.add(m.getValue());
                        }
                        if (!l.isEmpty()) {
                            this.identifierGroups.add(l);
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        
        public String findValidIdentifierFor(final String invalidIdentifier) {
            try {
                if (invalidIdentifier != null) {
                    for (final List<String> l : this.identifierGroups) {
                        if (l.contains(invalidIdentifier)) {
                            for (final String s : l) {
                                try {
                                    Class.forName(s, false, SetupSharingEngine.class.getClassLoader());
                                    return s;
                                }
                                catch (final Exception ex) {
                                    continue;
                                }
                                break;
                            }
                        }
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }
    
    public static class StatusPopup extends FMPopup
    {
        String status;
        
        public StatusPopup(final String status) {
            super(240);
            this.status = status;
        }
        
        public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
            super.render(mouseX, mouseY, renderIn);
            final int centerX = renderIn.field_146294_l / 2;
            final int centerY = renderIn.field_146295_m / 2;
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.status, centerX, centerY, -1);
        }
    }
}
