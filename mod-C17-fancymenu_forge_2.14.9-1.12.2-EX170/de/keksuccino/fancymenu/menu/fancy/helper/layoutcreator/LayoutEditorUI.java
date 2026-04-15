// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import de.keksuccino.fancymenu.menu.fancy.menuhandler.deepcustomizationlayer.DeepCustomizationLayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutButton;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button.LayoutVanillaButton;
import de.keksuccino.konkrete.sound.SoundHandler;
import java.util.Map;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutSplashText;
import de.keksuccino.fancymenu.menu.fancy.item.SplashTextCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.item.ShapeCustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.api.item.CustomizationItemRegistry;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.ChooseFromStringListScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.BackgroundOptionsPopup;
import java.util.ArrayList;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement.ManageRequirementsScreen;
import de.keksuccino.konkrete.gui.screens.popup.TextInputPopup;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationHelper;
import java.util.List;
import com.google.common.io.Files;
import java.io.File;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSet;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomizationProperties;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.menu.animation.AdvancedAnimation;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMYesNoPopup;
import java.awt.Color;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedImageButton;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.CustomizationButton;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.MenuBar;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;

public class LayoutEditorUI extends UIBase
{
    public MenuBar bar;
    public LayoutEditorScreen parent;
    protected int tick;
    protected static final ResourceLocation CLOSE_BUTTON_TEXTURE;
    
    public LayoutEditorUI(final LayoutEditorScreen parent) {
        this.tick = 0;
        this.parent = parent;
        this.updateUI();
    }
    
    public void updateUI() {
        try {
            boolean extended = true;
            if (this.bar != null) {
                extended = this.bar.isExtended();
            }
            (this.bar = new MenuBar()).setExtended(extended);
            final FMContextMenu layoutMenu = new FMContextMenu();
            layoutMenu.setAutoclose(true);
            this.bar.addChild(layoutMenu, "fm.editor.ui.tab.layout", MenuBar.ElementAlignment.LEFT);
            final AdvancedButton newLayoutButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout.new", new String[0]), true, press -> this.displayUnsavedWarning(call -> {
                if (call) {
                    MenuCustomization.stopSounds();
                    MenuCustomization.resetSounds();
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new LayoutEditorScreen(this.parent.screen));
                }
            }));
            layoutMenu.addContent(newLayoutButton);
            final OpenLayoutContextMenu openLayoutMenu = new OpenLayoutContextMenu(this);
            openLayoutMenu.setAutoclose(true);
            layoutMenu.addChild((ContextMenu)openLayoutMenu);
            final AdvancedButton openLayoutButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout.open", new String[0]), true, press -> {
                openLayoutMenu.setParentButton((AdvancedButton)press);
                openLayoutMenu.openMenuAt(0, press.field_146129_i);
            });
            layoutMenu.addContent(openLayoutButton);
            final AdvancedButton layoutSaveButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout.save", new String[0]), true, press -> this.parent.saveLayout());
            layoutMenu.addContent(layoutSaveButton);
            final AdvancedButton layoutSaveAsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout.saveas", new String[0]), true, press -> this.parent.saveLayoutAs());
            layoutMenu.addContent(layoutSaveAsButton);
            final LayoutPropertiesContextMenu layoutPropertiesMenu = new LayoutPropertiesContextMenu(this.parent, false);
            layoutPropertiesMenu.setAutoclose(true);
            layoutMenu.addChild((ContextMenu)layoutPropertiesMenu);
            final AdvancedButton layoutPropertiesButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout.properties", new String[0]), true, press -> {
                layoutPropertiesMenu.setParentButton((AdvancedButton)press);
                layoutPropertiesMenu.openMenuAt(0, press.field_146129_i);
            });
            layoutMenu.addContent(layoutPropertiesButton);
            final AdvancedButton exitButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.exit", new String[0]), true, press -> this.closeEditor());
            layoutMenu.addContent(exitButton);
            final CustomizationButton layoutTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.layout", new String[0]), true, press -> {
                layoutMenu.setParentButton((AdvancedButton)press);
                layoutMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            this.bar.addElement(layoutTab, "fm.editor.ui.tab.layout", MenuBar.ElementAlignment.LEFT, false);
            final FMContextMenu editMenu = new FMContextMenu();
            editMenu.setAutoclose(true);
            this.bar.addChild(editMenu, "fm.editor.ui.tab.edit", MenuBar.ElementAlignment.LEFT);
            final AdvancedButton undoButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit.undo", new String[0]), true, press -> {
                this.parent.history.stepBack();
                try {
                    ((LayoutEditorScreen)Minecraft.func_71410_x().field_71462_r).ui.bar.getChild("fm.editor.ui.tab.edit").openMenuAt(editMenu.getX(), editMenu.getY());
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            });
            editMenu.addContent(undoButton);
            final AdvancedButton redoButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit.redo", new String[0]), true, press -> {
                this.parent.history.stepForward();
                try {
                    ((LayoutEditorScreen)Minecraft.func_71410_x().field_71462_r).ui.bar.getChild("fm.editor.ui.tab.edit").openMenuAt(editMenu.getX(), editMenu.getY());
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            });
            editMenu.addContent(redoButton);
            editMenu.addSeparator();
            final AdvancedButton copyButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit.copy", new String[0]), true, press -> this.parent.copySelectedElements());
            editMenu.addContent(copyButton);
            final AdvancedButton pasteButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit.paste", new String[0]), true, press -> this.parent.pasteElements());
            editMenu.addContent(pasteButton);
            final CustomizationButton editTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.edit", new String[0]), true, press -> {
                editMenu.setParentButton((AdvancedButton)press);
                editMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            this.bar.addElement(editTab, "fm.editor.ui.tab.edit", MenuBar.ElementAlignment.LEFT, false);
            final FMContextMenu elementMenu = new FMContextMenu();
            elementMenu.setAutoclose(true);
            this.bar.addChild(elementMenu, "fm.editor.ui.tab.element", MenuBar.ElementAlignment.LEFT);
            final NewElementContextMenu newElementMenu = new NewElementContextMenu(this.parent);
            newElementMenu.setAutoclose(true);
            elementMenu.addChild((ContextMenu)newElementMenu);
            final AdvancedButton newElementButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.element.new", new String[0]), true, press -> {
                newElementMenu.setParentButton((AdvancedButton)press);
                newElementMenu.openMenuAt(0, press.field_146129_i);
            });
            elementMenu.addContent(newElementButton);
            final ManageAudioContextMenu manageAudioMenu = new ManageAudioContextMenu(this.parent);
            manageAudioMenu.setAutoclose(true);
            elementMenu.addChild((ContextMenu)manageAudioMenu);
            final AdvancedButton manageAudioButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.element.manageaudio", new String[0]), true, press -> {
                manageAudioMenu.setParentButton((AdvancedButton)press);
                manageAudioMenu.openMenuAt(0, press.field_146129_i);
            });
            elementMenu.addContent(manageAudioButton);
            final HiddenVanillaButtonContextMenu hiddenVanillaMenu = new HiddenVanillaButtonContextMenu(this.parent);
            hiddenVanillaMenu.setAutoclose(true);
            elementMenu.addChild((ContextMenu)hiddenVanillaMenu);
            final AdvancedButton hiddenVanillaButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.ui.element.deleted_vanilla_elements", new String[0]), true, press -> {
                hiddenVanillaMenu.setParentButton((AdvancedButton)press);
                hiddenVanillaMenu.openMenuAt(0, press.field_146129_i);
            });
            hiddenVanillaButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.ui.element.deleted_vanilla_elements.desc", new String[0]), "%n%"));
            elementMenu.addContent(hiddenVanillaButton);
            final CustomizationButton elementTab = new CustomizationButton(0, 0, 0, 0, Locals.localize("helper.editor.ui.element", new String[0]), true, press -> {
                elementMenu.setParentButton((AdvancedButton)press);
                elementMenu.openMenuAt(press.field_146128_h, press.field_146129_i + press.field_146121_g);
            });
            this.bar.addElement(elementTab, "fm.editor.ui.tab.element", MenuBar.ElementAlignment.LEFT, false);
            final AdvancedImageButton exitEditorButtonTab = new AdvancedImageButton(20, 20, 0, 0, LayoutEditorUI.CLOSE_BUTTON_TEXTURE, true, press -> this.closeEditor()) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    this.field_146120_f = this.field_146121_g;
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            exitEditorButtonTab.ignoreLeftMouseDownClickBlock = true;
            exitEditorButtonTab.ignoreBlockedInput = true;
            exitEditorButtonTab.enableRightclick = true;
            exitEditorButtonTab.setDescription(StringUtils.splitLines(Locals.localize("helper.editor.ui.exit.desc", new String[0]), "%n%"));
            this.bar.addElement((AdvancedButton)exitEditorButtonTab, "fm.editor.ui.tab.exit", MenuBar.ElementAlignment.RIGHT, false);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void render(final GuiScreen screen) {
        try {
            if (this.bar != null && !PopupHandler.isPopupActive() && screen instanceof LayoutEditorScreen) {
                this.bar.render(screen);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void displayUnsavedWarning(final Consumer<Boolean> callback) {
        PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, callback, new String[] { Locals.localize("helper.editor.ui.unsavedwarning", new String[0]) }));
    }
    
    public void closeEditor() {
        this.displayUnsavedWarning(call -> {
            if (call) {
                LayoutEditorScreen.isActive = false;
                AnimationHandler.getAnimations().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final IAnimationRenderer r = iterator.next();
                    if (r instanceof AdvancedAnimation) {
                        ((AdvancedAnimation)r).stopAudio();
                        if (((AdvancedAnimation)r).replayIntro()) {
                            ((AdvancedAnimation)r).resetAnimation();
                        }
                        else {
                            continue;
                        }
                    }
                }
                MenuCustomization.stopSounds();
                MenuCustomization.resetSounds();
                MenuCustomizationProperties.loadProperties();
                if (this.parent.oriscale != -1) {
                    Minecraft.func_71410_x().field_71474_y.field_74335_Z = this.parent.oriscale;
                    this.parent.oriscale = -1;
                }
                GuiScreen s = this.parent.screen;
                if (s instanceof CustomGuiBase && ((CustomGuiBase)s).getIdentifier().equals("%fancymenu:universal_layout%")) {
                    s = ((CustomGuiBase)s).parent;
                }
                Minecraft.func_71410_x().func_147108_a(s);
            }
        });
    }
    
    static {
        CLOSE_BUTTON_TEXTURE = new ResourceLocation("keksuccino", "close_btn.png");
    }
    
    private static class OpenLayoutContextMenu extends FMContextMenu
    {
        private LayoutEditorUI ui;
        
        public OpenLayoutContextMenu(final LayoutEditorUI ui) {
            this.ui = ui;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            String identifier = this.ui.parent.screen.getClass().getName();
            if (this.ui.parent.screen instanceof CustomGuiBase) {
                identifier = ((CustomGuiBase)this.ui.parent.screen).getIdentifier();
            }
            final List<PropertiesSet> enabled = MenuCustomizationProperties.getPropertiesWithIdentifier(identifier);
            if (!enabled.isEmpty()) {
                for (final PropertiesSet s : enabled) {
                    List<PropertiesSection> secs = s.getPropertiesOfType("customization-meta");
                    if (secs.isEmpty()) {
                        secs = s.getPropertiesOfType("type-meta");
                    }
                    if (!secs.isEmpty()) {
                        String name = "<missing name>";
                        final PropertiesSection meta = secs.get(0);
                        final File f = new File(meta.getEntryValue("path"));
                        if (!f.isFile()) {
                            continue;
                        }
                        name = Files.getNameWithoutExtension(f.getName());
                        final int totalactions = s.getProperties().size() - 1;
                        final AdvancedButton layoutEntryBtn = new AdvancedButton(0, 0, 0, 0, "§a" + name, press -> this.ui.displayUnsavedWarning(call -> CustomizationHelper.editLayout(this.ui.parent.screen, f)));
                        layoutEntryBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.managelayouts.layout.btndesc", new String[] { Locals.localize("helper.buttons.customization.managelayouts.enabled", new String[0]), "" + totalactions }), "%n%"));
                        this.addContent(layoutEntryBtn);
                    }
                }
            }
            final List<PropertiesSet> disabled = MenuCustomizationProperties.getDisabledPropertiesWithIdentifier(identifier);
            if (!disabled.isEmpty()) {
                for (final PropertiesSet s2 : disabled) {
                    List<PropertiesSection> secs2 = s2.getPropertiesOfType("customization-meta");
                    if (secs2.isEmpty()) {
                        secs2 = s2.getPropertiesOfType("type-meta");
                    }
                    if (!secs2.isEmpty()) {
                        String name2 = "<missing name>";
                        final PropertiesSection meta2 = secs2.get(0);
                        final File f2 = new File(meta2.getEntryValue("path"));
                        if (!f2.isFile()) {
                            continue;
                        }
                        name2 = Files.getNameWithoutExtension(f2.getName());
                        final int totalactions2 = s2.getProperties().size() - 1;
                        final AdvancedButton layoutEntryBtn2 = new AdvancedButton(0, 0, 0, 0, "§c" + name2, press -> this.ui.displayUnsavedWarning(call -> CustomizationHelper.editLayout(this.ui.parent.screen, f2)));
                        layoutEntryBtn2.setDescription(StringUtils.splitLines(Locals.localize("helper.buttons.customization.managelayouts.layout.btndesc", new String[] { Locals.localize("helper.buttons.customization.managelayouts.disabled", new String[0]), "" + totalactions2 }), "%n%"));
                        this.addContent(layoutEntryBtn2);
                    }
                }
            }
            if (enabled.isEmpty() && disabled.isEmpty()) {
                final AdvancedButton emptyBtn = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.empty", new String[0]), press -> {});
                this.addContent(emptyBtn);
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
    
    public static class LayoutPropertiesContextMenu extends FMContextMenu
    {
        private LayoutEditorScreen parent;
        private AdvancedButton renderingOrderBackgroundButton;
        private AdvancedButton renderingOrderForegroundButton;
        private boolean isRightclickOpened;
        
        public LayoutPropertiesContextMenu(final LayoutEditorScreen parent, final boolean openedByRightclick) {
            this.parent = parent;
            this.isRightclickOpened = openedByRightclick;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            if (this.parent.isUniversalLayout()) {
                final FMContextMenu universalLayoutMenu = new FMContextMenu();
                universalLayoutMenu.setAutoclose(true);
                this.addChild((ContextMenu)universalLayoutMenu);
                final AdvancedButton universalLayoutButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options", new String[0]), true, press -> {
                    universalLayoutMenu.setParentButton((AdvancedButton)press);
                    universalLayoutMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
                });
                this.addContent(universalLayoutButton);
                final AdvancedButton addBlacklistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.add_blacklist", new String[0]), true, press -> {
                    final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.input_menu_identifier", new String[0]), null, 240, call -> {
                        if (call != null && !this.parent.universalLayoutBlacklist.contains(call)) {
                            this.parent.universalLayoutBlacklist.add(call);
                        }
                        return;
                    });
                    PopupHandler.displayPopup((Popup)p);
                });
                addBlacklistButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.add_blacklist.desc", new String[0]), "%n%"));
                universalLayoutMenu.addContent(addBlacklistButton);
                final AdvancedButton removeBlacklistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.remove_blacklist", new String[0]), true, press -> {
                    final ChooseFromStringListScreen s = new ChooseFromStringListScreen(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.choose_menu_identifier", new String[0]), this.parent, this.parent.universalLayoutBlacklist, call -> {
                        if (call != null) {
                            new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
                                if (call2) {
                                    this.parent.universalLayoutBlacklist.remove(call);
                                }
                                return;
                            }, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.remove_blacklist.confirm", new String[0]), "%n%"));
                            final FMYesNoPopup fmYesNoPopup;
                            final FMYesNoPopup p = fmYesNoPopup;
                            PopupHandler.displayPopup((Popup)p);
                        }
                        Minecraft.func_71410_x().func_147108_a((GuiScreen)this.parent);
                        return;
                    });
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
                });
                universalLayoutMenu.addContent(removeBlacklistButton);
                final AdvancedButton clearBlacklistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.clear_blacklist", new String[0]), true, press -> {
                    final FMYesNoPopup p = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                        if (call) {
                            this.parent.universalLayoutBlacklist.clear();
                        }
                        return;
                    }, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.clear_blacklist.confirm", new String[0]), "%n%"));
                    PopupHandler.displayPopup((Popup)p);
                });
                universalLayoutMenu.addContent(clearBlacklistButton);
                universalLayoutMenu.addSeparator();
                final AdvancedButton addWhitelistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.add_whitelist", new String[0]), true, press -> {
                    final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.input_menu_identifier", new String[0]), null, 240, call -> {
                        if (call != null && !this.parent.universalLayoutWhitelist.contains(call)) {
                            this.parent.universalLayoutWhitelist.add(call);
                        }
                        return;
                    });
                    PopupHandler.displayPopup((Popup)p);
                });
                addWhitelistButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.add_whitelist.desc", new String[0]), "%n%"));
                universalLayoutMenu.addContent(addWhitelistButton);
                final AdvancedButton removeWhitelistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.remove_whitelist", new String[0]), true, press -> {
                    final ChooseFromStringListScreen s = new ChooseFromStringListScreen(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.choose_menu_identifier", new String[0]), this.parent, this.parent.universalLayoutWhitelist, call -> {
                        if (call != null) {
                            new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call2 -> {
                                if (call2) {
                                    this.parent.universalLayoutWhitelist.remove(call);
                                }
                                return;
                            }, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.remove_whitelist.confirm", new String[0]), "%n%"));
                            final FMYesNoPopup fmYesNoPopup;
                            final FMYesNoPopup p = fmYesNoPopup;
                            PopupHandler.displayPopup((Popup)p);
                        }
                        Minecraft.func_71410_x().func_147108_a((GuiScreen)this.parent);
                        return;
                    });
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
                });
                universalLayoutMenu.addContent(removeWhitelistButton);
                final AdvancedButton clearWhitelistButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.clear_whitelist", new String[0]), true, press -> {
                    final FMYesNoPopup p = new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                        if (call) {
                            this.parent.universalLayoutWhitelist.clear();
                        }
                        return;
                    }, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.universal_layout.options.clear_whitelist.confirm", new String[0]), "%n%"));
                    PopupHandler.displayPopup((Popup)p);
                });
                universalLayoutMenu.addContent(clearWhitelistButton);
                this.addSeparator();
            }
            final AdvancedButton backgroundOptionsButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.setbackground", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new BackgroundOptionsPopup(this.parent)));
            backgroundOptionsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.setbackground.btn.desc", new String[0]), "%n%"));
            this.addContent(backgroundOptionsButton);
            final AdvancedButton resetBackgroundButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.resetbackground", new String[0]), true, press -> {
                if (this.parent.backgroundTexture != null || this.parent.backgroundAnimation != null || this.parent.backgroundPanorama != null) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                }
                if (this.parent.backgroundAnimation != null) {
                    ((AdvancedAnimation)this.parent.backgroundAnimation).stopAudio();
                }
                this.parent.backgroundAnimationNames = new ArrayList<String>();
                this.parent.backgroundPanorama = null;
                this.parent.backgroundSlideshow = null;
                this.parent.backgroundAnimation = null;
                this.parent.backgroundTexture = null;
                if (this.parent.customMenuBackground != null) {
                    this.parent.customMenuBackground.onResetBackground();
                }
                this.parent.customMenuBackground = null;
                this.parent.customMenuBackgroundInputString = null;
            });
            this.addContent(resetBackgroundButton);
            String backgroundAspectLabel = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.keepaspect.on", new String[0]);
            if (!this.parent.keepBackgroundAspectRatio) {
                backgroundAspectLabel = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.keepaspect.off", new String[0]);
            }
            final AdvancedButton backgroundAspectButton = new AdvancedButton(0, 0, 0, 16, backgroundAspectLabel, true, press -> {
                if (this.parent.keepBackgroundAspectRatio) {
                    this.parent.keepBackgroundAspectRatio = false;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.keepaspect.off", new String[0]);
                }
                else {
                    this.parent.keepBackgroundAspectRatio = true;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.keepaspect.on", new String[0]);
                }
            });
            this.addContent(backgroundAspectButton);
            String slideBackgroundLabel = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.slideimage.on", new String[0]);
            if (!this.parent.panorama) {
                slideBackgroundLabel = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.slideimage.off", new String[0]);
            }
            final AdvancedButton slideBackgroundButton = new AdvancedButton(0, 0, 0, 16, slideBackgroundLabel, true, press -> {
                if (this.parent.panorama) {
                    this.parent.panorama = false;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.slideimage.off", new String[0]);
                }
                else {
                    this.parent.panorama = true;
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.slideimage.on", new String[0]);
                }
            });
            slideBackgroundButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.slideimage.btn.desc", new String[0]), "%n%"));
            this.addContent(slideBackgroundButton);
            final AdvancedButton restartOnLoadButton = new AdvancedButton(0, 0, 0, 16, "", true, press -> {
                if (this.parent.restartAnimationBackgroundOnLoad) {
                    this.parent.restartAnimationBackgroundOnLoad = false;
                }
                else {
                    this.parent.restartAnimationBackgroundOnLoad = true;
                }
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (LayoutPropertiesContextMenu.this.parent.backgroundAnimation != null) {
                        this.field_146124_l = true;
                    }
                    else {
                        this.field_146124_l = false;
                    }
                    if (LayoutPropertiesContextMenu.this.parent.restartAnimationBackgroundOnLoad) {
                        this.field_146126_j = Locals.localize("fancymenu.helper.editor.backgrounds.animation.restart_on_load.on", new String[0]);
                    }
                    else {
                        this.field_146126_j = Locals.localize("fancymenu.helper.editor.backgrounds.animation.restart_on_load.off", new String[0]);
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            restartOnLoadButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.animation.restart_on_load.desc", new String[0]), "%n%"));
            this.addContent(restartOnLoadButton);
            this.addSeparator();
            String randomModeString = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.on", new String[0]);
            if (!this.parent.randomMode) {
                randomModeString = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.off", new String[0]);
            }
            final AdvancedButton randomModeButton = new AdvancedButton(0, 0, 0, 16, randomModeString, true, press -> {
                if (this.parent.randomMode) {
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.off", new String[0]);
                    this.parent.randomMode = false;
                }
                else {
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.on", new String[0]);
                    this.parent.randomMode = true;
                }
            });
            randomModeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.btn.desc", new String[0]), "%n%"));
            this.addContent(randomModeButton);
            final AdvancedButton randomModeGroupButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.setgroup", new String[0]), true, press -> {
                final FMTextInputPopup pop = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.setgroup", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                    if (call != null) {
                        if (!MathUtils.isInteger(call)) {
                            call = "1";
                        }
                        if (!call.equalsIgnoreCase(this.parent.randomGroup)) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.randomGroup = call;
                    }
                    return;
                });
                if (this.parent.randomGroup != null) {
                    pop.setText(this.parent.randomGroup);
                }
                PopupHandler.displayPopup((Popup)pop);
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (LayoutPropertiesContextMenu.this.parent.randomMode) {
                        this.field_146124_l = true;
                    }
                    else {
                        this.field_146124_l = false;
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            randomModeGroupButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.setgroup.btn.desc", new String[0]), "%n%"));
            this.addContent(randomModeGroupButton);
            String randomModeFirstTimeString = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.onlyfirsttime.on", new String[0]);
            if (!this.parent.randomOnlyFirstTime) {
                randomModeFirstTimeString = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.onlyfirsttime.off", new String[0]);
            }
            final AdvancedButton randomModeFirstTimeButton = new AdvancedButton(0, 0, 0, 16, randomModeFirstTimeString, true, press -> {
                if (this.parent.randomOnlyFirstTime) {
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.onlyfirsttime.off", new String[0]);
                    this.parent.randomOnlyFirstTime = false;
                }
                else {
                    ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.onlyfirsttime.on", new String[0]);
                    this.parent.randomOnlyFirstTime = true;
                }
            }) {
                public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                    if (LayoutPropertiesContextMenu.this.parent.randomMode) {
                        this.field_146124_l = true;
                    }
                    else {
                        this.field_146124_l = false;
                    }
                    super.func_191745_a(mc, mouseX, mouseY, partialTicks);
                }
            };
            randomModeFirstTimeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.creator.layoutoptions.randommode.onlyfirsttime.btn.desc", new String[0]), "%n%"));
            this.addContent(randomModeFirstTimeButton);
            this.addSeparator();
            final FMContextMenu renderingOrderMenu = new FMContextMenu();
            renderingOrderMenu.setAutoclose(true);
            this.addChild((ContextMenu)renderingOrderMenu);
            renderingOrderMenu.addContent(this.renderingOrderBackgroundButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.renderorder.background", new String[0]), true, press -> {
                ((AdvancedButton)press).field_146126_j = "§a" + Locals.localize("helper.creator.layoutoptions.renderorder.background", new String[0]);
                this.renderingOrderForegroundButton.field_146126_j = Locals.localize("helper.creator.layoutoptions.renderorder.foreground", new String[0]);
                if (!this.parent.renderorder.equals("background")) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                }
                this.parent.renderorder = "background";
            }));
            renderingOrderMenu.addContent(this.renderingOrderForegroundButton = new AdvancedButton(0, 0, 0, 16, "§a" + Locals.localize("helper.creator.layoutoptions.renderorder.foreground", new String[0]), true, press -> {
                ((AdvancedButton)press).field_146126_j = "§a" + Locals.localize("helper.creator.layoutoptions.renderorder.foreground", new String[0]);
                this.renderingOrderBackgroundButton.field_146126_j = Locals.localize("helper.creator.layoutoptions.renderorder.background", new String[0]);
                if (!this.parent.renderorder.equals("foreground")) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                }
                this.parent.renderorder = "foreground";
            }));
            if (this.parent.renderorder.equals("background")) {
                this.renderingOrderForegroundButton.field_146126_j = Locals.localize("helper.creator.layoutoptions.renderorder.foreground", new String[0]);
                this.renderingOrderBackgroundButton.field_146126_j = "§a" + Locals.localize("helper.creator.layoutoptions.renderorder.background", new String[0]);
            }
            final AdvancedButton renderingOrderButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.renderorder", new String[0]), true, press -> {
                renderingOrderMenu.setParentButton((AdvancedButton)press);
                renderingOrderMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(renderingOrderButton);
            String autoScalingLabel = Locals.localize("fancymenu.helper.editor.properties.autoscale.off", new String[0]);
            if (this.parent.autoScalingWidth != 0 && this.parent.autoScalingHeight != 0) {
                autoScalingLabel = Locals.localize("fancymenu.helper.editor.properties.autoscale.on", new String[0]);
            }
            final AdvancedButton autoScalingButton = new AdvancedButton(0, 0, 0, 16, autoScalingLabel, true, press -> {});
            autoScalingButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.properties.autoscale.btn.desc", new String[0]), "%n%"));
            final AdvancedButton menuScaleButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.rightclick.scale", new String[0]), true, press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), Locals.localize("helper.creator.rightclick.scale", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                    if (call != null) {
                        int s = 0;
                        if (MathUtils.isInteger(call)) {
                            s = Integer.parseInt(call);
                        }
                        if (s < 0) {
                            LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.rightclick.scale.invalid", new String[0]), "", "", "", "");
                        }
                        else {
                            if (this.parent.scale != s) {
                                this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                            }
                            this.parent.scale = s;
                            this.parent.func_73866_w_();
                        }
                    }
                    return;
                });
                p.setText("" + this.parent.scale);
                PopupHandler.displayPopup((Popup)p);
            });
            menuScaleButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.properties.scale.btn.desc", new String[0]), "%n%"));
            this.addContent(menuScaleButton);
            final FMContextMenu openCloseSoundMenu = new FMContextMenu();
            openCloseSoundMenu.setAutoclose(true);
            this.addChild((ContextMenu)openCloseSoundMenu);
            final AdvancedButton openSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.openaudio", new String[0]), true, press -> {
                final ChooseFilePopup p = new ChooseFilePopup(call -> {
                    if (call != null) {
                        if (call.length() < 3) {
                            if (this.parent.openAudio != null) {
                                this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                            }
                            this.parent.openAudio = null;
                        }
                        else {
                            File f = new File(call);
                            if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + call);
                                final File file;
                                f = file;
                            }
                            if (f.exists() && f.isFile() && f.getName().toLowerCase().endsWith(".wav")) {
                                if (this.parent.openAudio != call) {
                                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                                }
                                this.parent.openAudio = call;
                            }
                            else {
                                LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "");
                            }
                        }
                    }
                    else {
                        if (this.parent.openAudio != null) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.openAudio = null;
                    }
                    return;
                }, new String[] { "wav" });
                if (this.parent.openAudio != null) {
                    p.setText(this.parent.openAudio);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            openSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.openaudio.desc", new String[0]), "%n%"));
            openCloseSoundMenu.addContent(openSoundBtn);
            final AdvancedButton resetOpenBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.openaudio.reset", new String[0]), true, press -> {
                if (this.parent.openAudio != null) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                }
                this.parent.openAudio = null;
            });
            resetOpenBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.opencloseaudio.reset.desc", new String[0]), "%n%"));
            openCloseSoundMenu.addContent(resetOpenBtn);
            final AdvancedButton closeSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.closeaudio", new String[0]), true, press -> {
                final ChooseFilePopup p = new ChooseFilePopup(call -> {
                    if (call != null) {
                        if (call.length() < 3) {
                            if (this.parent.closeAudio != null) {
                                this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                            }
                            this.parent.closeAudio = null;
                        }
                        else {
                            File f = new File(call);
                            if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + call);
                                final File file;
                                f = file;
                            }
                            if (f.exists() && f.isFile() && f.getName().toLowerCase().endsWith(".wav")) {
                                if (this.parent.closeAudio != call) {
                                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                                }
                                this.parent.closeAudio = call;
                            }
                            else {
                                LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "");
                            }
                        }
                    }
                    else {
                        if (this.parent.closeAudio != null) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.closeAudio = null;
                    }
                    return;
                }, new String[] { "wav" });
                if (this.parent.closeAudio != null) {
                    p.setText(this.parent.closeAudio);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            closeSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.closeaudio.desc", new String[0]), "%n%"));
            openCloseSoundMenu.addContent(closeSoundBtn);
            final AdvancedButton resetCloseBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.closeaudio.reset", new String[0]), true, press -> {
                if (this.parent.closeAudio != null) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                }
                this.parent.closeAudio = null;
            });
            resetCloseBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.opencloseaudio.reset.desc", new String[0]), "%n%"));
            openCloseSoundMenu.addContent(resetCloseBtn);
            final AdvancedButton openCloseSoundButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.opencloseaudio", new String[0]), true, press -> {
                openCloseSoundMenu.setParentButton((AdvancedButton)press);
                openCloseSoundMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            openCloseSoundButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.opencloseaudio.desc", new String[0]), "%n%"));
            this.addContent(openCloseSoundButton);
            this.addSeparator();
            final AdvancedButton loadingRequirementsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.editor.loading_requirement.layouts.loading_requirements", new String[0]), press -> {
                final ManageRequirementsScreen s = new ManageRequirementsScreen(this.parent, this.parent.layoutWideLoadingRequirementContainer, call -> {});
                this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            });
            loadingRequirementsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.layouts.loading_requirements.desc", new String[0]), "%n%"));
            this.addContent(loadingRequirementsButton);
            final FMContextMenu windowSizeMenu = new FMContextMenu();
            windowSizeMenu.setAutoclose(true);
            this.addChild((ContextMenu)windowSizeMenu);
            final AdvancedButton biggerThanButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.windowsize.biggerthan", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new WindowSizePopup(this.parent, WindowSizePopup.ActionType.BIGGERTHAN)));
            windowSizeMenu.addContent(biggerThanButton);
            final AdvancedButton smallerThanButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.windowsize.smallerthan", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new WindowSizePopup(this.parent, WindowSizePopup.ActionType.SMALLERTHAN)));
            windowSizeMenu.addContent(smallerThanButton);
            final AdvancedButton windowSizeButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.windowsize", new String[0]), true, press -> {
                windowSizeMenu.setParentButton((AdvancedButton)press);
                windowSizeMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            windowSizeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.windowsizerestrictions.btn.desc", new String[0]), "%n%"));
            this.addContent(windowSizeButton);
            final AdvancedButton resetWindowSizeRestrictionsButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.windowsizerestrictions.reset", new String[0]), true, press -> {
                this.parent.biggerThanWidth = 0;
                this.parent.biggerThanHeight = 0;
                this.parent.smallerThanWidth = 0;
                this.parent.smallerThanHeight = 0;
            });
            resetWindowSizeRestrictionsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.windowsizerestrictions.reset.btn.desc", new String[0]), "%n%"));
            this.addContent(resetWindowSizeRestrictionsButton);
            this.addSeparator();
            final AdvancedButton requiredModsButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.requiredmods", new String[0]), true, press -> {
                final TextInputPopup p = new TextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.layoutoptions.requiredmods.desc", new String[0]), (CharacterFilter)null, 240, call -> {
                    if (call != null) {
                        if (this.parent.requiredmods != call) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.requiredmods = call;
                    }
                    return;
                });
                if (this.parent.requiredmods != null) {
                    p.setText(this.parent.requiredmods);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            this.addContent(requiredModsButton);
            final FMContextMenu mcVersionMenu = new FMContextMenu();
            mcVersionMenu.setAutoclose(true);
            this.addChild((ContextMenu)mcVersionMenu);
            final AdvancedButton minMcVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.minimum", new String[0]), true, press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.layoutoptions.version.minimum.mc", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (this.parent.minimumMC != call) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.minimumMC = call;
                    }
                    return;
                });
                if (this.parent.minimumMC != null) {
                    p.setText(this.parent.minimumMC);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            mcVersionMenu.addContent(minMcVersionButton);
            final AdvancedButton maxMcVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.maximum", new String[0]), true, press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.layoutoptions.version.maximum.mc", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (this.parent.maximumMC != call) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.maximumMC = call;
                    }
                    return;
                });
                if (this.parent.maximumMC != null) {
                    p.setText(this.parent.maximumMC);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            mcVersionMenu.addContent(maxMcVersionButton);
            final AdvancedButton mcVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.mc", new String[0]), true, press -> {
                mcVersionMenu.setParentButton((AdvancedButton)press);
                mcVersionMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(mcVersionButton);
            final FMContextMenu fmVersionMenu = new FMContextMenu();
            fmVersionMenu.setAutoclose(true);
            this.addChild((ContextMenu)fmVersionMenu);
            final AdvancedButton minFmVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.minimum", new String[0]), true, press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.layoutoptions.version.minimum.fm", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (this.parent.minimumFM != call) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.minimumFM = call;
                    }
                    return;
                });
                if (this.parent.minimumFM != null) {
                    p.setText(this.parent.minimumFM);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            fmVersionMenu.addContent(minFmVersionButton);
            final AdvancedButton maxFmVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.maximum", new String[0]), true, press -> {
                final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.layoutoptions.version.maximum.fm", new String[0]), null, 240, call -> {
                    if (call != null) {
                        if (this.parent.maximumFM != call) {
                            this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        }
                        this.parent.maximumFM = call;
                    }
                    return;
                });
                if (this.parent.maximumFM != null) {
                    p.setText(this.parent.maximumFM);
                }
                PopupHandler.displayPopup((Popup)p);
            });
            fmVersionMenu.addContent(maxFmVersionButton);
            final AdvancedButton fmVersionButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.layoutoptions.version.fm", new String[0]), true, press -> {
                fmVersionMenu.setParentButton((AdvancedButton)press);
                fmVersionMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(fmVersionButton);
            if (this.isRightclickOpened) {
                this.addSeparator();
            }
            final AdvancedButton pasteButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.editor.ui.edit.paste", new String[0]), press -> this.parent.pasteElements());
            if (this.isRightclickOpened) {
                this.addContent(pasteButton);
            }
            final NewElementContextMenu newElementMenu = new NewElementContextMenu(this.parent);
            newElementMenu.setAutoclose(true);
            this.addChild((ContextMenu)newElementMenu);
            final AdvancedButton newElementButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.editor.ui.layoutproperties.newelement", new String[0]), press -> {
                newElementMenu.setParentButton((AdvancedButton)press);
                newElementMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            if (this.isRightclickOpened) {
                this.addContent(newElementButton);
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
    
    public static class NewElementContextMenu extends FMContextMenu
    {
        private LayoutEditorScreen parent;
        
        public NewElementContextMenu(final LayoutEditorScreen parent) {
            this.parent = parent;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            final AdvancedButton imageButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.image", new String[0]), press -> PopupHandler.displayPopup((Popup)new ChooseFilePopup(this.parent::addTexture, new String[] { "jpg", "jpeg", "png", "gif" })));
            this.addContent(imageButton);
            final AdvancedButton webImageButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.webimage", new String[0]), press -> {
                final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.editor.elements.web_image.enter_url", new String[0])), this.parent, null, this.parent::addWebTexture);
                s.multilineMode = false;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            });
            this.addContent(webImageButton);
            final FMContextMenu splashMenu = new FMContextMenu();
            splashMenu.setAutoclose(true);
            this.addChild((ContextMenu)splashMenu);
            final AdvancedButton singleSplashButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.add.splash.single", new String[0]), true, press -> {
                final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.editor.elements.splash.single.enter_text", new String[0])), this.parent, null, this.parent::addSingleSplashText);
                s.multilineMode = false;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            });
            singleSplashButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.add.splash.single.desc", new String[0]), "%n%"));
            splashMenu.addContent(singleSplashButton);
            final AdvancedButton multiSplashButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.add.splash.multi", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new ChooseFilePopup(this.parent::addMultiSplashText, new String[] { "txt" })));
            multiSplashButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.add.splash.multi.desc", new String[0]), "%n%"));
            splashMenu.addContent(multiSplashButton);
            final AdvancedButton vanillaLikeSplashButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.splash.vanilla_like", new String[0]), true, press -> {
                this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                final PropertiesSection sec = new PropertiesSection("customization");
                sec.addEntry("action", "addsplash");
                sec.addEntry("vanilla-like", "true");
                sec.addEntry("y", "" + (int)(this.parent.ui.bar.getHeight() * UIBase.getUIScale()));
                final SplashTextCustomizationItem i = new SplashTextCustomizationItem(sec);
                this.parent.addContent(new LayoutSplashText(i, this.parent));
            });
            vanillaLikeSplashButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.splash.vanilla_like.desc", new String[0]), "%n%"));
            splashMenu.addContent(vanillaLikeSplashButton);
            final AdvancedButton splashButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.splash", new String[0]), press -> {
                splashMenu.setParentButton((AdvancedButton)press);
                splashMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(splashButton);
            final AdvancedButton buttonButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.button", new String[0]), press -> this.parent.addButton("New Button"));
            this.addContent(buttonButton);
            final AdvancedButton audioButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.audio", new String[0]), press -> PopupHandler.displayPopup((Popup)new ChooseFilePopup(this.parent::addAudio, new String[] { "wav" })));
            this.addContent(audioButton);
            if (FancyMenu.config.getOrDefault("allow_level_registry_interactions", (Object)false)) {
                final AdvancedButton playerEntityButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.playerentity", new String[0]), press -> this.parent.addPlayerEntity());
                this.addContent(playerEntityButton);
            }
            final FMContextMenu animationMenu = new FMContextMenu();
            animationMenu.setAutoclose(true);
            this.addChild((ContextMenu)animationMenu);
            final AdvancedButton inputAnimationButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.animation.entername", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.add.animation.entername.title", new String[0]) + ":", null, 240, this.parent::addAnimation)));
            animationMenu.addContent(inputAnimationButton);
            animationMenu.addSeparator();
            for (final String s : AnimationHandler.getCustomAnimationNames()) {
                final AdvancedButton aniB = new AdvancedButton(0, 0, 0, 20, s, true, press -> this.parent.addAnimation(s));
                animationMenu.addContent(aniB);
            }
            final AdvancedButton animationButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.animation", new String[0]), press -> {
                animationMenu.setParentButton((AdvancedButton)press);
                animationMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(animationButton);
            final FMContextMenu slideshowMenu = new FMContextMenu();
            slideshowMenu.setAutoclose(true);
            this.addChild((ContextMenu)slideshowMenu);
            final AdvancedButton inputSlideshowButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.slideshow.entername", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.add.slideshow.entername.title", new String[0]) + ":", null, 240, this.parent::addSlideshow)));
            slideshowMenu.addContent(inputSlideshowButton);
            slideshowMenu.addSeparator();
            for (String name : SlideshowHandler.getSlideshowNames()) {
                final String s2 = name;
                if (Minecraft.func_71410_x().field_71466_p.func_78256_a(name) > 90) {
                    name = Minecraft.func_71410_x().field_71466_p.func_78269_a(name, 90) + "..";
                }
                final AdvancedButton slideshowB = new AdvancedButton(0, 0, 0, 20, name, true, press -> {
                    if (SlideshowHandler.slideshowExists(s2)) {
                        this.parent.addSlideshow(s2);
                    }
                });
                slideshowMenu.addContent(slideshowB);
            }
            final AdvancedButton slideshowButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.slideshow", new String[0]), press -> {
                slideshowMenu.setParentButton((AdvancedButton)press);
                slideshowMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(slideshowButton);
            final FMContextMenu shapesMenu = new FMContextMenu();
            shapesMenu.setAutoclose(true);
            this.addChild((ContextMenu)shapesMenu);
            final AdvancedButton addRectangleButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.shapes.rectangle", new String[0]), press -> this.parent.addShape(ShapeCustomizationItem.Shape.RECTANGLE));
            shapesMenu.addContent(addRectangleButton);
            final AdvancedButton shapesButton = new AdvancedButton(0, 0, 0, 20, Locals.localize("helper.creator.add.shapes", new String[0]), press -> {
                shapesMenu.setParentButton((AdvancedButton)press);
                shapesMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
            });
            this.addContent(shapesButton);
            for (final CustomizationItemContainer c : CustomizationItemRegistry.getItems()) {
                final AdvancedButton cusItemButton = new AdvancedButton(0, 0, 0, 20, c.getDisplayName(), press -> this.parent.addContent(c.constructEditorElementInstance(c.constructDefaultItemInstance(), this.parent)));
                final String[] desc = c.getDescription();
                if (desc != null && desc.length > 0) {
                    cusItemButton.setDescription(desc);
                }
                this.addContent(cusItemButton);
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
    
    public static class ManageAudioContextMenu extends FMContextMenu
    {
        private LayoutEditorScreen parent;
        
        public ManageAudioContextMenu(final LayoutEditorScreen parent) {
            this.parent = parent;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            if (this.parent.audio.isEmpty()) {
                final AdvancedButton bt = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.empty", new String[0]), true, press -> {});
                this.addContent(bt);
            }
            else {
                for (final Map.Entry<String, Boolean> m : this.parent.audio.entrySet()) {
                    String label = new File(m.getKey()).getName();
                    if (Minecraft.func_71410_x().field_71466_p.func_78256_a(label) > 200) {
                        label = Minecraft.func_71410_x().field_71466_p.func_78269_a(label, 200) + "..";
                    }
                    final FMContextMenu actionsMenu = new FMContextMenu();
                    actionsMenu.setAutoclose(true);
                    this.addChild((ContextMenu)actionsMenu);
                    final AdvancedButton deleteButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.audio.delete", new String[0]), true, press2 -> {
                        this.closeMenu();
                        PopupHandler.displayPopup((Popup)new FMYesNoPopup(300, new Color(0, 0, 0, 0), 240, call -> {
                            if (call) {
                                this.parent.audio.remove(m.getKey());
                                SoundHandler.stopSound((String)m.getKey());
                                MenuCustomization.unregisterSound(m.getKey());
                            }
                        }, new String[] { "§c§l" + Locals.localize("helper.creator.messages.sure", new String[0]), "", "", Locals.localize("helper.creator.audio.delete.msg", new String[0]), "", "" }));
                    });
                    actionsMenu.addContent(deleteButton);
                    String lab = Locals.localize("helper.editor.ui.element.manageaudio.loop.off", new String[0]);
                    if (m.getValue()) {
                        lab = Locals.localize("helper.editor.ui.element.manageaudio.loop.on", new String[0]);
                    }
                    final AdvancedButton toggleLoopButton = new AdvancedButton(0, 0, 0, 16, lab, true, press2 -> {
                        if (((AdvancedButton)press2).field_146126_j.equals(Locals.localize("helper.editor.ui.element.manageaudio.loop.off", new String[0]))) {
                            SoundHandler.setLooped((String)m.getKey(), true);
                            this.parent.audio.put(m.getKey(), true);
                            ((AdvancedButton)press2).field_146126_j = Locals.localize("helper.editor.ui.element.manageaudio.loop.on", new String[0]);
                        }
                        else {
                            SoundHandler.setLooped((String)m.getKey(), false);
                            this.parent.audio.put(m.getKey(), false);
                            ((AdvancedButton)press2).field_146126_j = Locals.localize("helper.editor.ui.element.manageaudio.loop.off", new String[0]);
                        }
                    });
                    actionsMenu.addContent(toggleLoopButton);
                    final AdvancedButton actionsButton = new AdvancedButton(0, 0, 0, 16, label, true, press -> {
                        actionsMenu.setParentButton((AdvancedButton)press);
                        actionsMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
                    });
                    this.addContent(actionsButton);
                }
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
    
    public static class MultiselectContextMenu extends FMContextMenu
    {
        private LayoutEditorScreen parent;
        
        public MultiselectContextMenu(final LayoutEditorScreen parent) {
            this.parent = parent;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            if (this.parent.isObjectFocused()) {
                this.parent.focusedObjectsCache = this.parent.getFocusedObjects();
                this.parent.multiselectStretchedX = false;
                this.parent.multiselectStretchedY = false;
                final AdvancedButton deleteBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.multiselect.object.deleteall", new String[0]), true, press -> this.parent.deleteFocusedObjects());
                deleteBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.object.deleteall.btndesc", new String[0]), "%n%"));
                this.addContent(deleteBtn);
                final FMContextMenu stretchMenu = new FMContextMenu();
                stretchMenu.setAutoclose(true);
                this.addChild((ContextMenu)stretchMenu);
                final AdvancedButton stretchXBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.object.stretch.x", new String[0]), true, press -> {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                    for (final LayoutElement o : this.parent.focusedObjectsCache) {
                        if (o.isStretchable()) {
                            o.setStretchedX(!this.parent.multiselectStretchedX, false);
                        }
                    }
                    if (!(this.parent.multiselectStretchedX = !this.parent.multiselectStretchedX)) {
                        press.field_146126_j = Locals.localize("helper.creator.object.stretch.x", new String[0]);
                    }
                    else {
                        press.field_146126_j = "§a" + Locals.localize("helper.creator.object.stretch.x", new String[0]);
                    }
                });
                stretchMenu.addContent(stretchXBtn);
                final AdvancedButton stretchYBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.object.stretch.y", new String[0]), true, press -> {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                    for (final LayoutElement o : this.parent.focusedObjectsCache) {
                        if (o.isStretchable()) {
                            o.setStretchedY(!this.parent.multiselectStretchedY, false);
                        }
                    }
                    if (!(this.parent.multiselectStretchedY = !this.parent.multiselectStretchedY)) {
                        press.field_146126_j = Locals.localize("helper.creator.object.stretch.y", new String[0]);
                    }
                    else {
                        press.field_146126_j = "§a" + Locals.localize("helper.creator.object.stretch.y", new String[0]);
                    }
                });
                stretchMenu.addContent(stretchYBtn);
                final AdvancedButton stretchBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.multiselect.object.stretchall", new String[0]), true, press -> {
                    stretchMenu.setParentButton((AdvancedButton)press);
                    stretchMenu.openMenuAt(0, press.field_146129_i, screenWidth, screenHeight);
                });
                stretchBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.object.stretchall.btndesc", new String[0]), "%n%"));
                this.addContent(stretchBtn);
                final AdvancedButton copyButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.editor.ui.edit.copy", new String[0]), press -> this.parent.copySelectedElements());
                this.addContent(copyButton);
                final AdvancedButton pasteButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.editor.ui.edit.paste", new String[0]), press -> this.parent.pasteElements());
                this.addContent(pasteButton);
                boolean allVanillaBtns = true;
                boolean allBtns = true;
                for (final LayoutElement o : this.parent.focusedObjectsCache) {
                    if (!(o instanceof LayoutVanillaButton)) {
                        allVanillaBtns = false;
                    }
                    if (!(o instanceof LayoutVanillaButton) && !(o instanceof LayoutButton)) {
                        allBtns = false;
                    }
                }
                if (this.parent.focusedObjectsCache.isEmpty()) {
                    allVanillaBtns = false;
                    allBtns = false;
                }
                if (allVanillaBtns) {
                    final AdvancedButton resetOriBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.multiselect.vanillabutton.resetorientation", new String[0]), true, press -> {
                        this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        for (final LayoutElement o : this.parent.focusedObjectsCache) {
                            if (o instanceof LayoutVanillaButton) {
                                final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                vb.object.orientation = "original";
                                vb.object.posX = vb.button.x;
                                vb.object.posY = vb.button.y;
                                vb.object.setWidth(vb.button.width);
                                vb.object.setHeight(vb.button.height);
                            }
                        }
                        this.closeMenu();
                        Minecraft.func_71410_x().func_147108_a((GuiScreen)this.parent);
                    });
                    resetOriBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.vanillabutton.resetorientation.btndesc", new String[0]), "%n%"));
                    this.addContent(resetOriBtn);
                    final AdvancedButton hideAllBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.multiselect.vanillabutton.hideall", new String[0]), true, press -> {
                        this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        this.parent.history.setPreventSnapshotSaving(true);
                        for (final LayoutElement o : this.parent.focusedObjectsCache) {
                            if (o instanceof LayoutVanillaButton) {
                                final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                this.parent.hideVanillaButton(vb);
                            }
                        }
                        this.parent.focusedObjects.clear();
                        this.parent.focusedObjectsCache.clear();
                        this.parent.multiselectRightclickMenu.closeMenu();
                        this.parent.history.setPreventSnapshotSaving(false);
                    });
                    hideAllBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.vanillabutton.hideall.btndesc", new String[0]), "%n%"));
                    this.addContent(hideAllBtn);
                }
                if (allBtns) {
                    final AdvancedButton buttonBackgroundButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground", new String[0]), true, press -> this.parent.setButtonTexturesForFocusedObjects());
                    buttonBackgroundButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.button.buttontexture.btndesc", new String[0]), "%n%"));
                    this.addContent(buttonBackgroundButton);
                    final AdvancedButton clickSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.clicksound", new String[0]), true, press -> {
                        final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                            if (call != null) {
                                File f = new File(call);
                                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + call);
                                    final File file;
                                    f = file;
                                }
                                if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                                    this.parent.history.setPreventSnapshotSaving(true);
                                    this.parent.focusedObjectsCache.iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final LayoutElement o = iterator.next();
                                        if (o instanceof LayoutVanillaButton) {
                                            final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                            vb.customizationContainer.clickSound = call;
                                        }
                                        else if (o instanceof LayoutButton) {
                                            final LayoutButton lb = (LayoutButton)o;
                                            lb.customizationContainer.clickSound = call;
                                        }
                                        else {
                                            continue;
                                        }
                                    }
                                    this.parent.history.setPreventSnapshotSaving(false);
                                }
                                else {
                                    LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "", "");
                                }
                            }
                            return;
                        }, new String[] { "wav" });
                        PopupHandler.displayPopup((Popup)cf);
                    });
                    clickSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.button.clicksound.btndesc", new String[0]), "%n%"));
                    this.addContent(clickSoundBtn);
                    final AdvancedButton resetClickSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.clicksound.reset", new String[0]), true, press -> {
                        this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        this.parent.history.setPreventSnapshotSaving(true);
                        for (final LayoutElement o : this.parent.focusedObjectsCache) {
                            if (o instanceof LayoutVanillaButton) {
                                final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                vb.customizationContainer.clickSound = null;
                            }
                            else {
                                if (!(o instanceof LayoutButton)) {
                                    continue;
                                }
                                final LayoutButton lb = (LayoutButton)o;
                                lb.customizationContainer.clickSound = null;
                            }
                        }
                        this.parent.history.setPreventSnapshotSaving(false);
                    });
                    resetClickSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.button.clicksound.reset.btndesc", new String[0]), "%n%"));
                    this.addContent(resetClickSoundBtn);
                    final AdvancedButton hoverSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoversound", new String[0]), true, press -> {
                        final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                            if (call != null) {
                                File f = new File(call);
                                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                                    new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + call);
                                    final File file;
                                    f = file;
                                }
                                if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                                    this.parent.history.setPreventSnapshotSaving(true);
                                    this.parent.focusedObjectsCache.iterator();
                                    final Iterator iterator;
                                    while (iterator.hasNext()) {
                                        final LayoutElement o = iterator.next();
                                        if (o instanceof LayoutVanillaButton) {
                                            final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                            vb.customizationContainer.hoverSound = call;
                                        }
                                        else if (o instanceof LayoutButton) {
                                            final LayoutButton lb = (LayoutButton)o;
                                            lb.customizationContainer.hoverSound = call;
                                        }
                                        else {
                                            continue;
                                        }
                                    }
                                    this.parent.history.setPreventSnapshotSaving(false);
                                }
                                else {
                                    LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "", "");
                                }
                            }
                            return;
                        }, new String[] { "wav" });
                        PopupHandler.displayPopup((Popup)cf);
                    });
                    hoverSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.button.hoversound.btndesc", new String[0]), "%n%"));
                    this.addContent(hoverSoundBtn);
                    final AdvancedButton resetHoverSoundBtn = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoversound.reset", new String[0]), true, press -> {
                        this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                        this.parent.history.setPreventSnapshotSaving(true);
                        for (final LayoutElement o : this.parent.focusedObjectsCache) {
                            if (o instanceof LayoutVanillaButton) {
                                final LayoutVanillaButton vb = (LayoutVanillaButton)o;
                                vb.customizationContainer.hoverSound = null;
                            }
                            else {
                                if (!(o instanceof LayoutButton)) {
                                    continue;
                                }
                                final LayoutButton lb = (LayoutButton)o;
                                lb.customizationContainer.hoverSound = null;
                            }
                        }
                        this.parent.history.setPreventSnapshotSaving(false);
                    });
                    resetHoverSoundBtn.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.multiselect.button.hoversound.reset.btndesc", new String[0]), "%n%"));
                    this.addContent(resetHoverSoundBtn);
                }
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
    
    public static class HiddenVanillaButtonContextMenu extends FMContextMenu
    {
        private LayoutEditorScreen parent;
        
        public HiddenVanillaButtonContextMenu(final LayoutEditorScreen parent) {
            this.parent = parent;
        }
        
        @Override
        public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
            this.content.clear();
            this.separators.clear();
            boolean containsHiddenDeeps = false;
            for (final LayoutElement e : this.parent.content) {
                if (e instanceof DeepCustomizationLayoutEditorElement && ((DeepCustomizationLayoutEditorElement)e).getDeepCustomizationItem().hidden) {
                    final String name = ((DeepCustomizationLayoutEditorElement)e).parentDeepCustomizationElement.getDisplayName();
                    final AdvancedButton hiddenButton = new AdvancedButton(0, 0, 0, 0, name, true, press -> {
                        ((DeepCustomizationLayoutEditorElement)e).getDeepCustomizationItem().hidden = false;
                        this.parent.updateContent();
                        this.closeMenu();
                    });
                    hiddenButton.setDescription(StringUtils.splitLines(Locals.localize("helper.editor.ui.element.deletedvanillabuttons.entry.desc", new String[0]), "%n%"));
                    this.addContent(hiddenButton);
                    containsHiddenDeeps = true;
                }
            }
            if (!this.parent.getHiddenButtons().isEmpty()) {
                for (final LayoutVanillaButton b : this.parent.getHiddenButtons()) {
                    final String name = b.button.getButton().field_146126_j;
                    final AdvancedButton hiddenButton = new AdvancedButton(0, 0, 0, 0, name, true, press -> {
                        this.parent.showVanillaButton(b);
                        this.closeMenu();
                    });
                    hiddenButton.setDescription(StringUtils.splitLines(Locals.localize("helper.editor.ui.element.deletedvanillabuttons.entry.desc", new String[0]), "%n%"));
                    this.addContent(hiddenButton);
                }
            }
            else if (!containsHiddenDeeps) {
                final AdvancedButton emptyButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.empty", new String[0]), true, press -> {});
                this.addContent(emptyButton);
            }
            super.openMenuAt(x, y, screenWidth, screenHeight);
        }
    }
}
