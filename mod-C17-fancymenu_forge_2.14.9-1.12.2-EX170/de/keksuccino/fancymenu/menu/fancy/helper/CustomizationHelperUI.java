// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import de.keksuccino.konkrete.gui.screens.popup.TextInputPopup;
import com.google.common.io.Files;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomizationProperties;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.CreateCustomGuiPopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMYesNoPopup;
import de.keksuccino.fancymenu.menu.variables.VariableHandler;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.button.ButtonCachedEvent;
import java.util.Iterator;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.button.ButtonCache;
import de.keksuccino.konkrete.rendering.RenderUtils;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.fancy.gameintro.GameIntroScreen;
import de.keksuccino.konkrete.gui.screens.ConfigScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import java.io.File;
import de.keksuccino.konkrete.gui.content.AdvancedImageButton;
import net.minecraft.client.gui.GuiScreen;
import java.util.Locale;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.Instant;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.MenuBar;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;

public class CustomizationHelperUI extends UIBase
{
    public static MenuBar bar;
    public static boolean showButtonInfo;
    public static boolean showMenuInfo;
    protected static List<ButtonData> buttons;
    protected static int tick;
    protected static long lastButtonInfoRightClick;
    protected static final ResourceLocation CLOSE_BUTTON_TEXTURE;
    protected static final ResourceLocation RELOAD_BUTTON_TEXTURE;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new CustomizationHelperUI());
    }
    
    public static void updateUI() {
        try {
            boolean extended = true;
            if (CustomizationHelperUI.bar != null) {
                extended = CustomizationHelperUI.bar.isExtended();
            }
            CustomizationHelperUI.bar = new MenuBar();
            final FMContextMenu currentMenu = new FMContextMenu();
            currentMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(currentMenu, "fm.ui.tab.current", MenuBar.ElementAlignment.LEFT);
            String toggleLabel = Locals.localize("helper.popup.togglecustomization.enable", new String[0]);
            if (MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
                toggleLabel = Locals.localize("helper.popup.togglecustomization.disable", new String[0]);
            }
            final CustomizationButton toggleCustomizationButton = new CustomizationButton(0, 0, 0, 0, toggleLabel, true, press -> {
                if (MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
                    press.field_146126_j = Locals.localize("helper.popup.togglecustomization.enable", new String[0]);
                    MenuCustomization.disableCustomizationForMenu(Minecraft.func_71410_x().field_71462_r);
                    CustomizationHelper.reloadSystemAndMenu();
                }
                else {
                    press.field_146126_j = Locals.localize("helper.popup.togglecustomization.disable", new String[0]);
                    MenuCustomization.enableCustomizationForMenu(Minecraft.func_71410_x().field_71462_r);
                    CustomizationHelper.reloadSystemAndMenu();
                }
            });
            toggleCustomizationButton.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.onoff.btndesc", new String[0]), "%n%"));
            currentMenu.addContent(toggleCustomizationButton);
            final FMContextMenu layoutsMenu = new FMContextMenu();
            layoutsMenu.setAutoclose(true);
            currentMenu.addChild((ContextMenu)layoutsMenu);
            final CustomizationButton newLayoutButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current.layouts.new", new String[0]), true, press -> {
                LayoutEditorScreen.isActive = true;
                final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new LayoutEditorScreen(s));
                MenuCustomization.stopSounds();
                MenuCustomization.resetSounds();
                for (final IAnimationRenderer r : AnimationHandler.getAnimations()) {
                    if (r instanceof AdvancedAnimation) {
                        ((AdvancedAnimation)r).stopAudio();
                        if (!((AdvancedAnimation)r).replayIntro()) {
                            continue;
                        }
                        ((AdvancedAnimation)r).resetAnimation();
                    }
                }
            });
            newLayoutButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.current.layouts.new.desc", new String[0]), "%n%"));
            layoutsMenu.addContent(newLayoutButton);
            final ManageLayoutsContextMenu manageLayoutsMenu = new ManageLayoutsContextMenu(false);
            manageLayoutsMenu.setAutoclose(true);
            layoutsMenu.addChild((ContextMenu)manageLayoutsMenu);
            final CustomizationButton manageLayoutsButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current.layouts.manage", new String[0]), true, press -> {
                manageLayoutsMenu.setParentButton((AdvancedButton)press);
                manageLayoutsMenu.openMenuAt(press);
            });
            manageLayoutsButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.current.layouts.manage.desc", new String[0]), "%n%"));
            layoutsMenu.addContent(manageLayoutsButton);
            final CustomizationButton layoutsButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current.layouts", new String[0]), true, press -> {
                layoutsMenu.setParentButton((AdvancedButton)press);
                layoutsMenu.openMenuAt(0, press.field_146129_i);
            });
            if (!MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
                layoutsButton.field_146124_l = false;
            }
            layoutsButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.current.layouts.desc", new String[0]), "%n%"));
            currentMenu.addContent(layoutsButton);
            final FMContextMenu advancedMenu = new FMContextMenu();
            advancedMenu.setAutoclose(true);
            currentMenu.addChild((ContextMenu)advancedMenu);
            final OverrideMenuContextMenu overrideMenu = new OverrideMenuContextMenu();
            overrideMenu.setAutoclose(true);
            advancedMenu.addChild((ContextMenu)overrideMenu);
            String overrLabel = Locals.localize("helper.buttons.tools.overridemenu", new String[0]);
            if (CustomizationHelper.isScreenOverridden(Minecraft.func_71410_x().field_71462_r)) {
                overrLabel = Locals.localize("helper.buttons.tools.resetoverride", new String[0]);
            }
            final CustomizationButton overrideButton = new CustomizationButton(0, 0, 0, 0, overrLabel, true, press -> {
                if (!CustomizationHelper.isScreenOverridden(Minecraft.func_71410_x().field_71462_r)) {
                    overrideMenu.setParentButton((AdvancedButton)press);
                    overrideMenu.openMenuAt(0, press.field_146129_i);
                }
                else {
                    for (final String s : FileUtils.getFiles(FancyMenu.getCustomizationPath().getPath())) {
                        final PropertiesSet props = PropertiesSerializer.getProperties(s);
                        if (props == null) {
                            continue;
                        }
                        final PropertiesSet props2 = new PropertiesSet(props.getPropertiesType());
                        final List<PropertiesSection> l = props.getProperties();
                        final List<PropertiesSection> l2 = new ArrayList<PropertiesSection>();
                        boolean b = false;
                        List<PropertiesSection> metas = props.getPropertiesOfType("customization-meta");
                        if (metas == null || metas.isEmpty()) {
                            metas = props.getPropertiesOfType("type-meta");
                        }
                        if (metas == null) {
                            continue;
                        }
                        if (metas.isEmpty()) {
                            continue;
                        }
                        final String identifier = metas.get(0).getEntryValue("identifier");
                        final GuiScreen overridden = ((CustomGuiBase)Minecraft.func_71410_x().field_71462_r).getOverriddenScreen();
                        if (identifier == null) {
                            continue;
                        }
                        if (!identifier.equalsIgnoreCase(overridden.getClass().getName())) {
                            continue;
                        }
                        for (final PropertiesSection sec : l) {
                            final String action = sec.getEntryValue("action");
                            if (sec.getSectionType().equalsIgnoreCase("customization-meta") || sec.getSectionType().equalsIgnoreCase("type-meta")) {
                                l2.add(sec);
                            }
                            else {
                                if (action != null && !action.equalsIgnoreCase("overridemenu")) {
                                    l2.add(sec);
                                }
                                if (action == null || !action.equalsIgnoreCase("overridemenu")) {
                                    continue;
                                }
                                b = true;
                            }
                        }
                        if (!b) {
                            continue;
                        }
                        final File f = new File(s);
                        if (f.exists() && f.isFile()) {
                            f.delete();
                        }
                        if (l2.size() <= 1) {
                            continue;
                        }
                        for (final PropertiesSection sec2 : l2) {
                            props2.addProperties(sec2);
                        }
                        PropertiesSerializer.writeProperties(props2, s);
                    }
                    CustomizationHelper.reloadSystemAndMenu();
                    if (Minecraft.func_71410_x().field_71462_r instanceof CustomGuiBase) {
                        Minecraft.func_71410_x().func_147108_a(((CustomGuiBase)Minecraft.func_71410_x().field_71462_r).getOverriddenScreen());
                    }
                }
            });
            overrideButton.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.overridewith.btndesc", new String[0]), "%n%"));
            if (!(Minecraft.func_71410_x().field_71462_r instanceof CustomGuiBase)) {
                advancedMenu.addContent(overrideButton);
            }
            else if (((CustomGuiBase)Minecraft.func_71410_x().field_71462_r).getOverriddenScreen() != null) {
                advancedMenu.addContent(overrideButton);
            }
            final CustomizationButton advancedButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current.advanced", new String[0]), true, press -> {
                advancedMenu.setParentButton((AdvancedButton)press);
                advancedMenu.openMenuAt(0, press.field_146129_i);
            });
            if (!MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
                advancedButton.field_146124_l = false;
            }
            advancedButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.current.advanced.desc", new String[0]), "%n%"));
            if (FancyMenu.config.getOrDefault("advancedmode", (Object)false)) {
                currentMenu.addContent(advancedButton);
            }
            final CustomizationButton closeCustomGuiButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.misc.closegui", new String[0]), true, press -> Minecraft.func_71410_x().func_147108_a((GuiScreen)null));
            closeCustomGuiButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.misc.closegui.desc", new String[0]), "%n%"));
            if (Minecraft.func_71410_x().field_71462_r instanceof CustomGuiBase && ((CustomGuiBase)Minecraft.func_71410_x().field_71462_r).getOverriddenScreen() == null) {
                currentMenu.addContent(closeCustomGuiButton);
            }
            final CustomizationButton currentTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current", new String[0]), true, press -> {
                currentMenu.setParentButton((AdvancedButton)press);
                currentMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            CustomizationHelperUI.bar.addElement(currentTab, "fm.ui.tab.current", MenuBar.ElementAlignment.LEFT, false);
            final FMContextMenu universalLayoutsMenu = new FMContextMenu();
            universalLayoutsMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(universalLayoutsMenu, "fm.ui.tab.universal_layouts", MenuBar.ElementAlignment.LEFT);
            final CustomizationButton newUniversalLayoutButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.universal_layouts.new", new String[0]), true, press -> {
                LayoutEditorScreen.isActive = true;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new LayoutEditorScreen(new CustomGuiBase("", "%fancymenu:universal_layout%", true, Minecraft.func_71410_x().field_71462_r, null)));
                MenuCustomization.stopSounds();
                MenuCustomization.resetSounds();
                for (final IAnimationRenderer r : AnimationHandler.getAnimations()) {
                    if (r instanceof AdvancedAnimation) {
                        ((AdvancedAnimation)r).stopAudio();
                        if (!((AdvancedAnimation)r).replayIntro()) {
                            continue;
                        }
                        r.resetAnimation();
                    }
                }
            });
            universalLayoutsMenu.addContent(newUniversalLayoutButton);
            final ManageLayoutsContextMenu manageUniversalLayoutsMenu = new ManageLayoutsContextMenu(true);
            manageUniversalLayoutsMenu.setAutoclose(true);
            universalLayoutsMenu.addChild((ContextMenu)manageUniversalLayoutsMenu);
            final CustomizationButton manageUniversalLayoutsButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.universal_layouts.manage", new String[0]), true, press -> {
                manageUniversalLayoutsMenu.setParentButton((AdvancedButton)press);
                manageUniversalLayoutsMenu.openMenuAt(press);
            });
            universalLayoutsMenu.addContent(manageUniversalLayoutsButton);
            final CustomizationButton universalLayoutsTabButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.universal_layouts", new String[0]), true, press -> {
                universalLayoutsMenu.setParentButton((AdvancedButton)press);
                universalLayoutsMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            universalLayoutsTabButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.universal_layouts.btn.desc", new String[0]), "%n%"));
            CustomizationHelperUI.bar.addElement(universalLayoutsTabButton, "fm.ui.tab.universal_layouts", MenuBar.ElementAlignment.LEFT, false);
            final FMContextMenu setupMenu = new FMContextMenu();
            setupMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(setupMenu, "fm.ui.tab.setup_import_export", MenuBar.ElementAlignment.LEFT);
            final CustomizationButton setupTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.setup", new String[0]), true, press -> {
                setupMenu.setParentButton((AdvancedButton)press);
                setupMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            CustomizationHelperUI.bar.addElement(setupTab, "fm.ui.tab.setup_import_export", MenuBar.ElementAlignment.LEFT, false);
            final CustomizationButton exportSetupButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.setup.export", new String[0]), true, press -> SetupSharingEngine.exportSetup());
            exportSetupButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.setup.export.btn.desc", new String[0]), "%n%"));
            setupMenu.addContent(exportSetupButton);
            final FMContextMenu importMenu = new FMContextMenu();
            importMenu.setAutoclose(true);
            setupMenu.addChild((ContextMenu)importMenu);
            final CustomizationButton importSetupButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.setup.import", new String[0]), true, press -> {
                importMenu.setParentButton((AdvancedButton)press);
                importMenu.openMenuAt(0, press.field_146129_i);
            });
            importSetupButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.setup.import.btn.desc", new String[0]), "%n%"));
            setupMenu.addContent(importSetupButton);
            final CustomizationButton chooseFromSavedButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved", new String[0]), true, press -> SetupSharingEngine.importSetupFromSavedSetups());
            chooseFromSavedButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.choosefromsaved.btn.desc", new String[0]), "%n%"));
            importMenu.addContent(chooseFromSavedButton);
            final CustomizationButton enterPathButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.setupsharing.import.choosefrompath", new String[0]), true, press -> SetupSharingEngine.importSetup());
            enterPathButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.setupsharing.import.choosefrompath.btn.desc", new String[0]), "%n%"));
            importMenu.addContent(enterPathButton);
            final FMContextMenu restoreMenu = new FMContextMenu();
            restoreMenu.setAutoclose(true);
            setupMenu.addChild((ContextMenu)restoreMenu);
            final CustomizationButton restoreButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.setup.restore", new String[0]), true, press -> {
                restoreMenu.setParentButton((AdvancedButton)press);
                restoreMenu.openMenuAt(0, press.field_146129_i);
            });
            restoreButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.setup.restore.btn.desc", new String[0]), "%n%"));
            setupMenu.addContent(restoreButton);
            try {
                final File backups = SetupSharingEngine.SETUP_BACKUP_DIR;
                backups.mkdirs();
                boolean hasContent = false;
                final File[] sortByDateModified;
                final File[] backupsSorted = sortByDateModified = SetupSharingEngine.sortByDateModified(backups.listFiles());
                for (final File f : sortByDateModified) {
                    if (SetupSharingEngine.isValidSetup(f.getPath())) {
                        String btnName = "Backup";
                        try {
                            final LocalDateTime dt = LocalDateTime.ofInstant(Instant.ofEpochMilli(f.lastModified()), ZoneId.systemDefault());
                            final DateTimeFormatter dtf = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
                            dtf.withZone(ZoneId.systemDefault());
                            dtf.withLocale(Locale.getDefault());
                            btnName = dt.format(dtf);
                        }
                        catch (final Exception e3) {
                            e3.printStackTrace();
                        }
                        final CustomizationButton backupEntryButton = new CustomizationButton(0, 0, 0, 0, btnName, true, press -> {
                            final FMYesNoPopup backupConfirmPop = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                                if (call) {
                                    new Thread(() -> {
                                        final SetupSharingEngine.StatusPopup restoreBlockerPopup = new SetupSharingEngine.StatusPopup(Locals.localize("fancymenu.helper.setupsharing.restore.restoring", new String[0]));
                                        PopupHandler.displayPopup((Popup)restoreBlockerPopup);
                                        try {
                                            try {
                                                final File fmFolder = FancyMenu.MOD_DIR;
                                                if (fmFolder.isDirectory()) {
                                                    org.apache.commons.io.FileUtils.deleteDirectory(fmFolder);
                                                }
                                            }
                                            catch (final Exception e2) {
                                                e2.printStackTrace();
                                            }
                                            final File homeRaw = Minecraft.func_71410_x().field_71412_D;
                                            final File home = new File(homeRaw.getAbsolutePath().replace("\\", "/"));
                                            if (home.isDirectory()) {
                                                new File(home.getPath() + "/config");
                                                final File file;
                                                final File config = file;
                                                if (config.isDirectory()) {
                                                    new File(f.getPath() + "/setup");
                                                    final File file2;
                                                    final File backupInstance = file2;
                                                    if (backupInstance.isDirectory()) {
                                                        org.apache.commons.io.FileUtils.copyDirectory(backupInstance, home);
                                                        new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, () -> CustomizationHelper.reloadSystemAndMenu(), new String[] { Locals.localize("fancymenu.helper.setupsharing.restore.success", new String[0]) });
                                                        final FMNotificationPopup fmNotificationPopup;
                                                        final FMNotificationPopup pop = fmNotificationPopup;
                                                        PopupHandler.displayPopup((Popup)pop);
                                                    }
                                                }
                                            }
                                        }
                                        catch (final Exception e3) {
                                            e3.printStackTrace();
                                            new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
                                                if (call2) {
                                                    try {
                                                        CustomizationHelper.openFile(SetupSharingEngine.SETUP_BACKUP_DIR);
                                                    }
                                                    catch (final Exception e4) {
                                                        e4.printStackTrace();
                                                    }
                                                }
                                                CustomizationHelper.reloadSystemAndMenu();
                                                return;
                                            }, new String[] { Locals.localize("fancymenu.helper.setupsharing.restore.error", new String[0]) });
                                            final FMYesNoPopup fmYesNoPopup;
                                            final FMYesNoPopup pop2 = fmYesNoPopup;
                                            PopupHandler.displayPopup((Popup)pop2);
                                        }
                                        restoreBlockerPopup.setDisplayed(false);
                                    }).start();
                                }
                                return;
                            }, new String[] { Locals.localize("fancymenu.helper.setupsharing.restore.confirm", new String[0]) });
                            PopupHandler.displayPopup((Popup)backupConfirmPop);
                        });
                        backupEntryButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.setup.restore.entry.btn.desc", new String[0]), "%n%"));
                        restoreMenu.addContent(backupEntryButton);
                        hasContent = true;
                    }
                }
                if (!hasContent) {
                    final CustomizationButton emptyButton = new CustomizationButton(0, 0, 0, 0, "----------", true, press -> {});
                    restoreMenu.addContent(emptyButton);
                }
            }
            catch (final Exception e4) {
                e4.printStackTrace();
            }
            final FMContextMenu customGuiMenu = new FMContextMenu();
            customGuiMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(customGuiMenu, "fm.ui.tab.customguis", MenuBar.ElementAlignment.LEFT);
            final CustomizationButton newCustomGuiButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.customguis.new", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call) {
                    PopupHandler.displayPopup((Popup)new CreateCustomGuiPopup());
                }
            }, new String[] { Locals.localize("helper.ui.customguis.new.sure", new String[0]) })));
            newCustomGuiButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.customguis.new.desc", new String[0]), "%n%"));
            customGuiMenu.addContent(newCustomGuiButton);
            final ManageCustomGuiContextMenu manageCustomGuiMenu = new ManageCustomGuiContextMenu();
            manageCustomGuiMenu.setAutoclose(true);
            customGuiMenu.addChild((ContextMenu)manageCustomGuiMenu);
            final CustomizationButton manageCustomGuiButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.customguis.manage", new String[0]), true, press -> {
                manageCustomGuiMenu.setParentButton((AdvancedButton)press);
                manageCustomGuiMenu.openMenuAt(0, press.field_146129_i);
            });
            manageCustomGuiButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.customguis.manage.desc", new String[0]), "%n%"));
            customGuiMenu.addContent(manageCustomGuiButton);
            final CustomizationButton customGuiTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.customguis", new String[0]), true, press -> {
                customGuiMenu.setParentButton((AdvancedButton)press);
                customGuiMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            if (FancyMenu.config.getOrDefault("advancedmode", (Object)false)) {
                CustomizationHelperUI.bar.addElement(customGuiTab, "fm.ui.tab.customguis", MenuBar.ElementAlignment.LEFT, false);
            }
            final FMContextMenu toolsMenu = new FMContextMenu();
            toolsMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(toolsMenu, "fm.ui.tab.tools", MenuBar.ElementAlignment.LEFT);
            final CustomizationButton menuInfoButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.tools.menuinfo.off", new String[0]), true, press -> {
                if (CustomizationHelperUI.showMenuInfo) {
                    CustomizationHelperUI.showMenuInfo = false;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("helper.ui.tools.menuinfo.off", new String[0]);
                }
                else {
                    CustomizationHelperUI.showMenuInfo = true;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("helper.ui.tools.menuinfo.on", new String[0]);
                }
            });
            if (CustomizationHelperUI.showMenuInfo) {
                menuInfoButton.field_146126_j = Locals.localize("helper.ui.tools.menuinfo.on", new String[0]);
            }
            menuInfoButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.tools.menuinfo.desc", new String[0]), "%n%"));
            toolsMenu.addContent(menuInfoButton);
            final CustomizationButton buttonInfoButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.tools.buttoninfo.off", new String[0]), true, press -> {
                if (CustomizationHelperUI.showButtonInfo) {
                    CustomizationHelperUI.showButtonInfo = false;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("helper.ui.tools.buttoninfo.off", new String[0]);
                }
                else {
                    CustomizationHelperUI.showButtonInfo = true;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("helper.ui.tools.buttoninfo.on", new String[0]);
                }
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
                    if (current != null && MenuCustomization.isMenuCustomizable(current)) {
                        this.field_146124_l = true;
                        this.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.tools.buttoninfo.desc", new String[0]), "%n%"));
                    }
                    else {
                        this.field_146124_l = false;
                        this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.tools.buttoninfo.enablecustomizations", new String[0]), "%n%"));
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            if (CustomizationHelperUI.showButtonInfo) {
                buttonInfoButton.field_146126_j = Locals.localize("helper.ui.tools.buttoninfo.on", new String[0]);
            }
            toolsMenu.addContent(buttonInfoButton);
            final CustomizationButton clearVariablesButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.ui.tools.clear_variables", new String[0]), true, press -> {
                final FMYesNoPopup p = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                    if (call) {
                        VariableHandler.clearVariables();
                    }
                    return;
                }, StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.tools.clear_variables.confirm", new String[0]), "%n%"));
                PopupHandler.displayPopup((Popup)p);
            });
            clearVariablesButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.ui.tools.clear_variables.desc", new String[0]), "%n%"));
            toolsMenu.addContent(clearVariablesButton);
            final CustomizationButton toolsTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.tools", new String[0]), true, press -> {
                toolsMenu.setParentButton((AdvancedButton)press);
                toolsMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            CustomizationHelperUI.bar.addElement(toolsTab, "fm.ui.tab.tools", MenuBar.ElementAlignment.LEFT, false);
            final FMContextMenu miscMenu = new FMContextMenu();
            miscMenu.setAutoclose(true);
            CustomizationHelperUI.bar.addChild(miscMenu, "fm.ui.tab.misc", MenuBar.ElementAlignment.LEFT);
            final CustomizationButton closeGuiButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.misc.closegui", new String[0]), true, press -> Minecraft.func_71410_x().func_147108_a((GuiScreen)null));
            closeGuiButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.misc.closegui.desc", new String[0]), "%n%"));
            miscMenu.addContent(closeGuiButton);
            final CustomizationButton miscTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.misc", new String[0]), true, press -> {
                miscMenu.setParentButton((AdvancedButton)press);
                miscMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            CustomizationHelperUI.bar.addElement(miscTab, "fm.ui.tab.misc", MenuBar.ElementAlignment.LEFT, false);
            final AdvancedImageButton closeGuiButtonTab = new AdvancedImageButton(20, 20, 20, 20, CustomizationHelperUI.CLOSE_BUTTON_TEXTURE, true, press -> Minecraft.func_71410_x().func_147108_a((GuiScreen)null)) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    this.field_146120_f = this.field_146121_g;
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            closeGuiButtonTab.ignoreLeftMouseDownClickBlock = true;
            closeGuiButtonTab.ignoreBlockedInput = true;
            closeGuiButtonTab.enableRightclick = true;
            closeGuiButtonTab.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.misc.closegui.desc", new String[0]), "%n%"));
            CustomizationHelperUI.bar.addElement((AdvancedButton)closeGuiButtonTab, "fm.ui.tab.closegui", MenuBar.ElementAlignment.RIGHT, false);
            final AdvancedImageButton reloadButtonTab = new AdvancedImageButton(20, 20, 20, 20, CustomizationHelperUI.RELOAD_BUTTON_TEXTURE, true, press -> CustomizationHelper.reloadSystemAndMenu()) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    this.field_146120_f = this.field_146121_g;
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            reloadButtonTab.ignoreLeftMouseDownClickBlock = true;
            reloadButtonTab.ignoreBlockedInput = true;
            reloadButtonTab.enableRightclick = true;
            reloadButtonTab.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.reload.desc", new String[0]), "%n%"));
            CustomizationHelperUI.bar.addElement((AdvancedButton)reloadButtonTab, "fm.ui.tab.reload", MenuBar.ElementAlignment.RIGHT, false);
            final AdvancedButton expandButton = CustomizationHelperUI.bar.getElement("menubar.default.extendbtn");
            if (expandButton != null && expandButton instanceof AdvancedImageButton && !extended) {
                ((AdvancedImageButton)expandButton).setImage(MenuBar.EXPAND_BTN_TEXTURE);
                expandButton.setDescription(StringUtils.splitLines(Locals.localize("helper.menubar.expand", new String[0]), "%n%"));
            }
            CustomizationHelperUI.bar.setExtended(extended);
        }
        catch (final Exception e5) {
            e5.printStackTrace();
        }
    }
    
    public static void render(final GuiScreen screen) {
        try {
            if (CustomizationHelperUI.bar != null && !PopupHandler.isPopupActive() && (boolean)FancyMenu.config.getOrDefault("showcustomizationbuttons", (Object)true) && !(screen instanceof LayoutEditorScreen) && !(screen instanceof ConfigScreen) && !(screen instanceof GameIntroScreen) && AnimationHandler.isReady() && MenuCustomization.isValidScreen(screen)) {
                RenderUtils.setZLevelPre(400);
                renderMenuInfo(screen);
                renderUnicodeWarning(screen);
                renderButtonInfo(screen);
                renderButtonInfoWarning(screen);
                RenderUtils.setZLevelPost();
                CustomizationHelperUI.bar.render(screen);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected static void renderButtonInfo(final GuiScreen screen) {
        if (CustomizationHelperUI.showButtonInfo) {
            boolean isButtonHovered = false;
            for (final ButtonData d : CustomizationHelperUI.buttons) {
                if (d.getButton().func_146115_a()) {
                    isButtonHovered = true;
                    final long id = d.getId();
                    String idString = Locals.localize("helper.buttoninfo.idnotfound", new String[0]);
                    if (id >= 0L) {
                        idString = String.valueOf(id);
                    }
                    if (d.getCompatibilityId() != null) {
                        idString = d.getCompatibilityId();
                    }
                    String key = ButtonCache.getKeyForButton(d.getButton());
                    if (key == null) {
                        key = Locals.localize("helper.buttoninfo.keynotfound", new String[0]);
                    }
                    final List<String> info = new ArrayList<String>();
                    int width = Minecraft.func_71410_x().field_71466_p.func_78256_a(Locals.localize("helper.button.buttoninfo", new String[0])) + 10;
                    final long now = System.currentTimeMillis();
                    info.add("§f" + Locals.localize("helper.buttoninfo.id", new String[0]) + ": " + idString);
                    info.add("§f" + Locals.localize("general.width", new String[0]) + ": " + d.getButton().field_146120_f);
                    info.add("§f" + Locals.localize("general.height", new String[0]) + ": " + d.getButton().field_146121_g);
                    info.add("§f" + Locals.localize("helper.buttoninfo.labelwidth", new String[0]) + ": " + Minecraft.func_71410_x().field_71466_p.func_78256_a(d.getButton().field_146126_j));
                    info.add("");
                    if (CustomizationHelperUI.lastButtonInfoRightClick + 2000L < now) {
                        info.add(Locals.localize("fancymenu.helper.button_info.copy_locator", new String[0]));
                    }
                    else {
                        info.add(Locals.localize("fancymenu.helper.button_info.copy_locator.copied", new String[0]));
                    }
                    if (MouseInput.isRightMouseDown()) {
                        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
                        final String locator = current.getClass().getName() + ":" + idString;
                        GuiScreen.func_146275_d(locator);
                        CustomizationHelperUI.lastButtonInfoRightClick = now;
                    }
                    for (final String s : info) {
                        final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                        if (i > width) {
                            width = i;
                        }
                    }
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179152_a(UIBase.getUIScale(), UIBase.getUIScale(), UIBase.getUIScale());
                    MouseInput.setRenderScale(UIBase.getUIScale());
                    int x = MouseInput.getMouseX();
                    if (screen.field_146294_l / getUIScale() < x + width + 10) {
                        x -= width + 10;
                    }
                    int y = MouseInput.getMouseY();
                    if (screen.field_146295_m / getUIScale() < y + 80) {
                        y -= 90;
                    }
                    func_73734_a(x, y, x + width + 10, y + 100, new Color(102, 0, 102, 200).getRGB());
                    GlStateManager.func_179147_l();
                    screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, "§f§l" + Locals.localize("helper.button.buttoninfo", new String[0]), x + 10, y + 10, -1);
                    int i2 = 20;
                    for (final String s2 : info) {
                        screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, s2, x + 10, y + 10 + i2, -1);
                        i2 += 10;
                    }
                    MouseInput.resetRenderScale();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179084_k();
                    break;
                }
            }
            if (!isButtonHovered) {
                CustomizationHelperUI.lastButtonInfoRightClick = 0L;
            }
        }
    }
    
    protected static void renderButtonInfoWarning(final GuiScreen screen) {
        if (CustomizationHelperUI.showButtonInfo && !MenuCustomization.isMenuCustomizable(screen)) {
            final List<String> info = new ArrayList<String>();
            int width = Minecraft.func_71410_x().field_71466_p.func_78256_a(Locals.localize("fancymenu.helper.ui.tools.buttoninfo.enablecustomizations.cursorwarning.line1", new String[0])) + 10;
            info.add(Locals.localize("fancymenu.helper.ui.tools.buttoninfo.enablecustomizations.cursorwarning.line2", new String[0]));
            info.add(Locals.localize("fancymenu.helper.ui.tools.buttoninfo.enablecustomizations.cursorwarning.line3", new String[0]));
            for (final String s : info) {
                final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                if (i > width) {
                    width = i;
                }
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(UIBase.getUIScale(), UIBase.getUIScale(), UIBase.getUIScale());
            MouseInput.setRenderScale(UIBase.getUIScale());
            int x = MouseInput.getMouseX();
            if (screen.field_146294_l / getUIScale() < x + width + 10) {
                x -= width + 10;
            }
            int y = MouseInput.getMouseY();
            if (screen.field_146295_m / getUIScale() < y + 80) {
                y -= 90;
            }
            func_73734_a(x, y, x + width + 10, y + 60, new Color(230, 15, 0, 240).getRGB());
            GlStateManager.func_179147_l();
            screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, "§f§l" + Locals.localize("fancymenu.helper.ui.tools.buttoninfo.enablecustomizations.cursorwarning.line1", new String[0]), x + 10, y + 10, -1);
            int i2 = 20;
            for (final String s2 : info) {
                screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, s2, x + 10, y + 10 + i2, -1);
                i2 += 10;
            }
            MouseInput.resetRenderScale();
            GlStateManager.func_179121_F();
            GlStateManager.func_179084_k();
        }
    }
    
    protected static void renderMenuInfo(final GuiScreen screen) {
        if (CustomizationHelperUI.showMenuInfo) {
            final String infoTitle = "§f§l" + Locals.localize("helper.menuinfo.identifier", new String[0]) + ":";
            String id = "";
            if (screen instanceof CustomGuiBase) {
                id = ((CustomGuiBase)screen).getIdentifier();
            }
            else {
                id = screen.getClass().getName();
            }
            int w = Minecraft.func_71410_x().field_71466_p.func_78256_a(infoTitle);
            final int w2 = Minecraft.func_71410_x().field_71466_p.func_78256_a(id);
            if (w2 > w) {
                w = w2;
            }
            final int h = CustomizationHelperUI.bar.getHeight() + 5;
            GlStateManager.func_179147_l();
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(UIBase.getUIScale(), UIBase.getUIScale(), UIBase.getUIScale());
            func_73734_a(3, h, 3 + w + 4, h + 23, new Color(0, 0, 0, 240).getRGB());
            screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, infoTitle, 5, h + 2, 0);
            if (CustomizationHelperUI.tick == 0) {
                screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, "§f" + id, 5, h + 13, 0);
            }
            else {
                screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, "§a" + Locals.localize("helper.menuinfo.idcopied", new String[0]), 5, h + 13, 0);
            }
            MouseInput.setRenderScale(UIBase.getUIScale());
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            if (!CustomizationHelperUI.bar.isChildOpen() && mouseX >= 5 && mouseX <= 5 + w2 && mouseY >= h + 13 && mouseY <= h + 13 + 10 && CustomizationHelperUI.tick == 0) {
                func_73734_a(5, h + 13 + 10 - 1, 5 + w2, h + 13 + 10, -1);
                if (MouseInput.isLeftMouseDown()) {
                    ++CustomizationHelperUI.tick;
                    GuiScreen.func_146275_d(id);
                }
            }
            if (CustomizationHelperUI.tick > 0) {
                if (CustomizationHelperUI.tick < 60) {
                    ++CustomizationHelperUI.tick;
                }
                else {
                    CustomizationHelperUI.tick = 0;
                }
            }
            MouseInput.resetRenderScale();
            GlStateManager.func_179121_F();
            GlStateManager.func_179084_k();
        }
    }
    
    protected static void renderUnicodeWarning(final GuiScreen screen) {
        if (!(boolean)FancyMenu.config.getOrDefault("show_unicode_warning", (Object)true)) {
            return;
        }
        if (Minecraft.func_71410_x().field_71474_y.field_151455_aw) {
            final String title = Locals.localize("helper.ui.warning", new String[0]);
            int w = Minecraft.func_71410_x().field_71466_p.func_78256_a(title);
            final String[] splitLines;
            final String[] lines = splitLines = StringUtils.splitLines(Locals.localize("helper.ui.warning.unicode", new String[0]), "%n%");
            for (final String s : splitLines) {
                final int w2 = Minecraft.func_71410_x().field_71466_p.func_78256_a(s);
                if (w2 > w) {
                    w = w2;
                }
            }
            final int x = screen.field_146294_l - w - 5;
            final int y = (int)((CustomizationHelperUI.bar.getHeight() + 5) * UIBase.getUIScale());
            GlStateManager.func_179147_l();
            int h = 13;
            if (lines.length > 0) {
                h += 10 * lines.length;
            }
            func_73734_a(x - 4, y, x + w + 2, y + h, new Color(230, 15, 0, 240).getRGB());
            screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, title, x, y + 2, Color.WHITE.getRGB());
            int i = 0;
            for (final String s2 : lines) {
                screen.func_73731_b(Minecraft.func_71410_x().field_71466_p, s2, x, y + 13 + i, Color.WHITE.getRGB());
                i += 10;
            }
            GlStateManager.func_179084_k();
        }
    }
    
    @SubscribeEvent
    public void onButtonsCached(final ButtonCachedEvent e) {
        CustomizationHelperUI.buttons = e.getButtonDataList();
    }
    
    @SubscribeEvent
    public void onInitScreen(final GuiScreenEvent.InitGuiEvent.Pre e) {
        try {
            if (e.getGui() != null && (boolean)FancyMenu.config.getOrDefault("showcustomizationbuttons", (Object)true)) {
                updateUI();
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    private static void onOverrideWithCustomGui(final GuiScreen current, final String customGuiIdentifier) {
        if (customGuiIdentifier != null && CustomGuiLoader.guiExists(customGuiIdentifier)) {
            final PropertiesSection meta = new PropertiesSection("customization-meta");
            meta.addEntry("identifier", current.getClass().getName());
            final PropertiesSection or = new PropertiesSection("customization");
            or.addEntry("action", "overridemenu");
            or.addEntry("identifier", customGuiIdentifier);
            final PropertiesSet props = new PropertiesSet("menu");
            props.addProperties(meta);
            props.addProperties(or);
            String screenname = current.getClass().getName();
            if (screenname.contains(".")) {
                screenname = new StringBuilder(new StringBuilder(screenname).reverse().toString().split("[.]", 2)[0]).reverse().toString();
            }
            final String filename = FileUtils.generateAvailableFilename(FancyMenu.getCustomizationPath().getPath(), "overridemenu_" + screenname, "txt");
            final String finalpath = FancyMenu.getCustomizationPath().getPath() + "/" + filename;
            PropertiesSerializer.writeProperties(props, finalpath);
            CustomizationHelper.reloadSystemAndMenu();
        }
    }
    
    static {
        CustomizationHelperUI.showButtonInfo = false;
        CustomizationHelperUI.showMenuInfo = false;
        CustomizationHelperUI.buttons = new ArrayList<ButtonData>();
        CustomizationHelperUI.tick = 0;
        CustomizationHelperUI.lastButtonInfoRightClick = 0L;
        CLOSE_BUTTON_TEXTURE = new ResourceLocation("keksuccino", "close_btn.png");
        RELOAD_BUTTON_TEXTURE = new ResourceLocation("keksuccino", "filechooser/back_icon.png");
    }
    
    private static class ManageCustomGuiContextMenu extends FMContextMenu
    {
        private ManageCustomGuiSubContextMenu manageMenu;
        
        public ManageCustomGuiContextMenu() {
            this.addChild((ContextMenu)(this.manageMenu = new ManageCustomGuiSubContextMenu()));
        }
        
        public void openMenuAt(final int x, final int y) {
            this.content.clear();
            final List<String> l = CustomGuiLoader.getCustomGuis();
            if (!l.isEmpty()) {
                this.addContent(new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.tools.customguis.openbyname", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("helper.buttons.tools.customguis.openbyname", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (CustomGuiLoader.guiExists(call)) {
                            Minecraft.func_71410_x().func_147108_a((GuiScreen)CustomGuiLoader.getGui(call, Minecraft.func_71410_x().field_71462_r, null));
                        }
                        else {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.buttons.tools.customguis.invalididentifier", new String[0]) });
                            final FMNotificationPopup fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)fmNotificationPopup);
                        }
                    }
                }))));
                this.addContent(new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.tools.customguis.deletebyname", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("helper.buttons.tools.customguis.deletebyname", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (CustomGuiLoader.guiExists(call)) {
                            new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
                                if (call2 && CustomGuiLoader.guiExists(call)) {
                                    final List<File> delete = new ArrayList<File>();
                                    FileUtils.getFiles(FancyMenu.getCustomGuiPath().getPath()).iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final String s = iterator.next();
                                        final File f = new File(s);
                                        FileUtils.getFileLines(f).iterator();
                                        final Iterator iterator2;
                                        while (iterator2.hasNext()) {
                                            final String s2 = iterator2.next();
                                            if (s2.replace(" ", "").toLowerCase().equals("identifier=" + call)) {
                                                delete.add(f);
                                            }
                                        }
                                    }
                                    delete.iterator();
                                    final Iterator iterator3;
                                    while (iterator3.hasNext()) {
                                        final File f2 = iterator3.next();
                                        if (f2.isFile()) {
                                            f2.delete();
                                        }
                                    }
                                    CustomizationHelper.reloadSystemAndMenu();
                                }
                                return;
                            }, new String[] { Locals.localize("helper.buttons.tools.customguis.sure", new String[0]) });
                            final FMYesNoPopup fmYesNoPopup;
                            PopupHandler.displayPopup((Popup)fmYesNoPopup);
                        }
                        else {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.buttons.tools.customguis.invalididentifier", new String[0]) });
                            final FMNotificationPopup fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)fmNotificationPopup);
                        }
                    }
                }))));
                this.addSeparator();
                for (String label : l) {
                    final String s = label;
                    if (Minecraft.func_71410_x().field_71466_p.func_78256_a(label) > 80) {
                        label = Minecraft.func_71410_x().field_71466_p.func_78269_a(label, 75) + "..";
                    }
                    this.addContent(new CustomizationButton(0, 0, 0, 0, label, true, press -> {
                        this.manageMenu.setParentButton((AdvancedButton)press);
                        this.manageMenu.openMenuAt(0, press.field_146129_i, s);
                    }));
                }
            }
            super.openMenuAt(x, y);
        }
    }
    
    private static class ManageCustomGuiSubContextMenu extends FMContextMenu
    {
        public void openMenuAt(final int x, final int y, final String customGuiIdentifier) {
            this.content.clear();
            final CustomizationButton openMenuButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.tools.customguis.open", new String[0]), press -> {
                if (CustomGuiLoader.guiExists(customGuiIdentifier)) {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)CustomGuiLoader.getGui(customGuiIdentifier, Minecraft.func_71410_x().field_71462_r, null));
                }
            });
            this.addContent(openMenuButton);
            final CustomizationButton deleteMenuButton = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.tools.customguis.delete", new String[0]), press -> PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                if (call && CustomGuiLoader.guiExists(customGuiIdentifier)) {
                    final ArrayList<File> delete = new ArrayList<File>();
                    FileUtils.getFiles(FancyMenu.getCustomGuiPath().getPath()).iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String s = iterator.next();
                        final File f = new File(s);
                        FileUtils.getFileLines(f).iterator();
                        final Iterator iterator2;
                        while (iterator2.hasNext()) {
                            final String s2 = iterator2.next();
                            if (s2.replace(" ", "").toLowerCase().equals("identifier=" + customGuiIdentifier)) {
                                delete.add(f);
                            }
                        }
                    }
                    delete.iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        final File f2 = iterator3.next();
                        if (f2.isFile()) {
                            f2.delete();
                        }
                    }
                    CustomizationHelper.reloadSystemAndMenu();
                }
            }, new String[] { Locals.localize("helper.buttons.tools.customguis.sure", new String[0]) })));
            this.addContent(deleteMenuButton);
            this.openMenuAt(x, y);
        }
    }
    
    private static class ManageLayoutsContextMenu extends FMContextMenu
    {
        private ManageLayoutsSubContextMenu manageSubPopup;
        private boolean isUniversal;
        
        public ManageLayoutsContextMenu(final boolean isUniversal) {
            this.isUniversal = isUniversal;
            this.addChild((ContextMenu)(this.manageSubPopup = new ManageLayoutsSubContextMenu()));
        }
        
        public void openMenuAt(final GuiButton parentBtn) {
            this.content.clear();
            String identifier = Minecraft.func_71410_x().field_71462_r.getClass().getName();
            if (Minecraft.func_71410_x().field_71462_r instanceof CustomGuiBase) {
                identifier = ((CustomGuiBase)Minecraft.func_71410_x().field_71462_r).getIdentifier();
            }
            if (this.isUniversal) {
                identifier = "%fancymenu:universal_layout%";
            }
            List<PropertiesSet> enabled = MenuCustomizationProperties.getPropertiesWithIdentifier(identifier);
            if (!this.isUniversal) {
                final List<PropertiesSet> sets = new ArrayList<PropertiesSet>();
                for (final PropertiesSet s : enabled) {
                    final List<PropertiesSection> metas = s.getPropertiesOfType("customization-meta");
                    if (!metas.isEmpty()) {
                        final PropertiesSection meta = metas.get(0);
                        final String id = meta.getEntryValue("identifier");
                        if (id.equals("%fancymenu:universal_layout%")) {
                            continue;
                        }
                        sets.add(s);
                    }
                }
                enabled = sets;
            }
            if (!enabled.isEmpty()) {
                for (final PropertiesSet s2 : enabled) {
                    List<PropertiesSection> secs = s2.getPropertiesOfType("customization-meta");
                    if (secs.isEmpty()) {
                        secs = s2.getPropertiesOfType("type-meta");
                    }
                    if (!secs.isEmpty()) {
                        String name = "<missing name>";
                        final PropertiesSection meta = secs.get(0);
                        final File f = new File(meta.getEntryValue("path"));
                        if (!f.isFile()) {
                            continue;
                        }
                        name = Files.getNameWithoutExtension(f.getName());
                        final int totalactions = s2.getProperties().size() - 1;
                        final CustomizationButton layoutEntryBtn = new CustomizationButton(0, 0, 0, 0, "§a" + name, press -> {
                            this.manageSubPopup.setParentButton((AdvancedButton)press);
                            this.manageSubPopup.openMenuAt(0, press.field_146129_i, f, false);
                        });
                        layoutEntryBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.managelayouts.layout.btndesc", new String[] { Locals.localize("helper.buttons.customization.managelayouts.enabled", new String[0]), "" + totalactions }), "%n%"));
                        this.addContent(layoutEntryBtn);
                    }
                }
            }
            List<PropertiesSet> disabled = MenuCustomizationProperties.getDisabledPropertiesWithIdentifier(identifier);
            if (!this.isUniversal) {
                final List<PropertiesSet> sets2 = new ArrayList<PropertiesSet>();
                for (final PropertiesSet s3 : disabled) {
                    final List<PropertiesSection> metas2 = s3.getPropertiesOfType("customization-meta");
                    if (!metas2.isEmpty()) {
                        final PropertiesSection meta2 = metas2.get(0);
                        final String id2 = meta2.getEntryValue("identifier");
                        if (id2.equals("%fancymenu:universal_layout%")) {
                            continue;
                        }
                        sets2.add(s3);
                    }
                }
                disabled = sets2;
            }
            if (!disabled.isEmpty()) {
                for (final PropertiesSet s : disabled) {
                    List<PropertiesSection> secs2 = s.getPropertiesOfType("customization-meta");
                    if (secs2.isEmpty()) {
                        secs2 = s.getPropertiesOfType("type-meta");
                    }
                    if (!secs2.isEmpty()) {
                        String name2 = "<missing name>";
                        final PropertiesSection meta2 = secs2.get(0);
                        final File f2 = new File(meta2.getEntryValue("path"));
                        if (!f2.isFile()) {
                            continue;
                        }
                        name2 = Files.getNameWithoutExtension(f2.getName());
                        final int totalactions2 = s.getProperties().size() - 1;
                        final CustomizationButton layoutEntryBtn2 = new CustomizationButton(0, 0, 0, 0, "§c" + name2, press -> {
                            this.manageSubPopup.setParentButton((AdvancedButton)press);
                            this.manageSubPopup.openMenuAt(0, press.field_146129_i, f2, true);
                        });
                        layoutEntryBtn2.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.managelayouts.layout.btndesc", new String[] { Locals.localize("helper.buttons.customization.managelayouts.disabled", new String[0]), "" + totalactions2 }), "%n%"));
                        this.addContent(layoutEntryBtn2);
                    }
                }
            }
            if (enabled.isEmpty() && disabled.isEmpty()) {
                final CustomizationButton emptyBtn = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.creator.empty", new String[0]), press -> {});
                this.addContent(emptyBtn);
            }
            this.openMenuAt(parentBtn.field_146128_h - this.getWidth() - 2, parentBtn.field_146129_i);
        }
        
        public void render(final int mouseX, final int mouseY) {
            super.render(mouseX, mouseY);
            if (this.manageSubPopup != null) {
                this.manageSubPopup.render(mouseX, mouseY);
                if (!this.isOpen()) {
                    this.manageSubPopup.closeMenu();
                }
            }
        }
        
        public void closeMenu() {
            if (!this.manageSubPopup.isHovered()) {
                super.closeMenu();
            }
        }
        
        @Override
        public boolean isHovered() {
            return (this.manageSubPopup.isOpen() && this.manageSubPopup.isHovered()) || super.isHovered();
        }
    }
    
    private static class ManageLayoutsSubContextMenu extends FMContextMenu
    {
        public void openMenuAt(final int x, final int y, final File layout, final boolean disabled) {
            this.content.clear();
            String toggleLabel = Locals.localize("helper.buttons.customization.managelayouts.disable", new String[0]);
            if (disabled) {
                toggleLabel = Locals.localize("helper.buttons.customization.managelayouts.enable", new String[0]);
            }
            final CustomizationButton toggleLayoutBtn = new CustomizationButton(0, 0, 0, 0, toggleLabel, press -> {
                if (disabled) {
                    final String name = FileUtils.generateAvailableFilename(FancyMenu.getCustomizationPath().getPath(), Files.getNameWithoutExtension(layout.getName()), "txt");
                    FileUtils.copyFile(layout, new File(FancyMenu.getCustomizationPath().getPath() + "/" + name));
                    layout.delete();
                }
                else {
                    final String disPath = FancyMenu.getCustomizationPath().getPath() + "/.disabled";
                    final String name2 = FileUtils.generateAvailableFilename(disPath, Files.getNameWithoutExtension(layout.getName()), "txt");
                    FileUtils.copyFile(layout, new File(disPath + "/" + name2));
                    layout.delete();
                }
                CustomizationHelper.reloadSystemAndMenu();
            });
            this.addContent(toggleLayoutBtn);
            final CustomizationButton editLayoutBtn = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.ui.current.layouts.manage.edit", new String[0]), press -> {
                GuiScreen s = Minecraft.func_71410_x().field_71462_r;
                if (this.parent != null && this.parent instanceof ManageLayoutsContextMenu && ((ManageLayoutsContextMenu)this.parent).isUniversal) {
                    s = new CustomGuiBase("", "%fancymenu:universal_layout%", true, Minecraft.func_71410_x().field_71462_r, null);
                }
                CustomizationHelper.editLayout(s, layout);
            });
            editLayoutBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.current.layouts.manage.edit.desc", new String[0]), "%n%"));
            this.addContent(editLayoutBtn);
            final CustomizationButton openInTextEditorBtn = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.customization.managelayouts.openintexteditor", new String[0]), press -> CustomizationHelper.openFile(layout));
            openInTextEditorBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.managelayouts.openintexteditor.desc", new String[0]), "%n%"));
            this.addContent(openInTextEditorBtn);
            final CustomizationButton deleteLayoutBtn = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.customization.managelayouts.delete", new String[0]), press -> {
                PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                    if (call && layout.exists()) {
                        layout.delete();
                        CustomizationHelper.reloadSystemAndMenu();
                    }
                    return;
                }, new String[] { Locals.localize("helper.buttons.customization.managelayouts.delete.msg", new String[0]), "", "", "", "" }));
                CustomizationHelper.reloadSystemAndMenu();
            });
            this.addContent(deleteLayoutBtn);
            this.openMenuAt(x, y);
        }
    }
    
    private static class OverrideMenuContextMenu extends FMContextMenu
    {
        public void openMenuAt(final int x, final int y) {
            this.content.clear();
            final List<String> l = CustomGuiLoader.getCustomGuis();
            if (!l.isEmpty()) {
                this.addContent(new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.buttons.tools.customguis.pickbyname", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new TextInputPopup(new Color(0, 0, 0, 0), Locals.localize("helper.buttons.tools.customguis.pickbyname", new String[0]), (CharacterFilter)null, 240, call -> {
                    if (call != null) {
                        if (CustomGuiLoader.guiExists(call)) {
                            onOverrideWithCustomGui(Minecraft.func_71410_x().field_71462_r, call);
                        }
                        else {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, new String[] { Locals.localize("helper.buttons.tools.customguis.invalididentifier", new String[0]) });
                            final FMNotificationPopup fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)fmNotificationPopup);
                        }
                    }
                }))));
                this.addSeparator();
                for (String label : l) {
                    final String s = label;
                    if (Minecraft.func_71410_x().field_71466_p.func_78256_a(label) > 80) {
                        label = Minecraft.func_71410_x().field_71466_p.func_78269_a(label, 75) + "..";
                    }
                    this.addContent(new CustomizationButton(0, 0, 0, 0, label, true, press -> onOverrideWithCustomGui(Minecraft.func_71410_x().field_71462_r, s)));
                }
            }
            else {
                this.addContent(new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.creator.empty", new String[0]), true, press -> {}));
            }
            super.openMenuAt(x, y);
        }
    }
}
