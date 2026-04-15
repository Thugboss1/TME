// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import java.lang.reflect.Field;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.io.File;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.Gui;
import java.awt.Color;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.List;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.api.background.MenuBackground;
import java.util.Arrays;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.KeyboardHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.slideshow.SlideshowHandler;
import de.keksuccino.fancymenu.menu.panorama.PanoramaHandler;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.fancymenu.api.background.MenuBackgroundTypeRegistry;
import de.keksuccino.konkrete.localization.Locals;
import java.util.HashMap;
import de.keksuccino.fancymenu.api.background.MenuBackgroundType;
import java.util.Map;
import de.keksuccino.konkrete.gui.content.HorizontalSwitcher;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class BackgroundOptionsPopup extends FMPopup
{
    public LayoutEditorScreen handler;
    public AdvancedButton doneButton;
    public AdvancedButton chooseTextureButton;
    public AdvancedButton setPanoramaButton;
    public AdvancedButton setSlideshowButton;
    public AdvancedButton clearPanoramaButton;
    public AdvancedButton clearSlideshowButton;
    public AdvancedButton setAnimationButton;
    public AdvancedButton clearAnimationButton;
    public AdvancedButton clearImageButton;
    public AdvancedButton setCustomBackgroundButton;
    public AdvancedButton clearCustomBackgroundButton;
    public AdvancedButton chooseCustomBackgroundButton;
    public BackgroundOptionsSwitcher typeSwitcher;
    public HorizontalSwitcher animationSwitcher;
    public HorizontalSwitcher panoramaSwitcher;
    public HorizontalSwitcher slideshowSwitcher;
    public HorizontalSwitcher customBackgroundSwitcher;
    public Map<Integer, MenuBackgroundType> customBackgroundTypes;
    public int lastSelectedTypeIndex;
    
    public BackgroundOptionsPopup(final LayoutEditorScreen handler) {
        super(240);
        this.customBackgroundTypes = new HashMap<Integer, MenuBackgroundType>();
        this.lastSelectedTypeIndex = -10;
        this.handler = handler;
        (this.typeSwitcher = new BackgroundOptionsSwitcher(120, true, new String[0])).addValue(Locals.localize("helper.creator.backgroundoptions.backgroundanimation", new String[0]));
        this.typeSwitcher.addValue(Locals.localize("helper.creator.backgroundoptions.backgroundimage", new String[0]));
        this.typeSwitcher.addValue(Locals.localize("helper.creator.backgroundoptions.backgroundpanorama", new String[0]));
        this.typeSwitcher.addValue(Locals.localize("helper.creator.backgroundoptions.backgroundslideshow", new String[0]));
        int index = 4;
        for (final MenuBackgroundType t : MenuBackgroundTypeRegistry.getBackgroundTypes()) {
            this.typeSwitcher.addValue(t.getDisplayName());
            this.customBackgroundTypes.put(index, t);
            ++index;
        }
        this.typeSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.typeSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        this.animationSwitcher = new HorizontalSwitcher(120, true, new String[0]);
        for (final String s : AnimationHandler.getCustomAnimationNames()) {
            this.animationSwitcher.addValue(s);
        }
        this.animationSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.animationSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        this.panoramaSwitcher = new HorizontalSwitcher(120, true, new String[0]);
        for (final String s : PanoramaHandler.getPanoramaNames()) {
            this.panoramaSwitcher.addValue(s);
        }
        this.panoramaSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.panoramaSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        this.slideshowSwitcher = new HorizontalSwitcher(120, true, new String[0]);
        for (final String s : SlideshowHandler.getSlideshowNames()) {
            this.slideshowSwitcher.addValue(s);
        }
        this.slideshowSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.slideshowSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        this.addButton(this.chooseTextureButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.backgroundoptions.chooseimage", new String[0]), true, press -> {
            final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                if (call != null) {
                    File f = new File(call);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + call);
                        final File file;
                        f = file;
                    }
                    if (f.isFile()) {
                        final String filename = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
                        if (filename.equals(f.getName())) {
                            this.handler.setBackgroundTexture(call);
                            PopupHandler.displayPopup((Popup)this);
                        }
                        else {
                            new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, () -> PopupHandler.displayPopup((Popup)this), new String[] { Locals.localize("helper.creator.textures.invalidcharacters", new String[0]), "", "", "", "", "", "" });
                            final FMNotificationPopup fmNotificationPopup;
                            final FMNotificationPopup pop = fmNotificationPopup;
                            PopupHandler.displayPopup((Popup)pop);
                        }
                    }
                    else {
                        new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, () -> PopupHandler.displayPopup((Popup)this), new String[] { "§c§l" + Locals.localize("helper.creator.invalidimage.title", new String[0]), "", Locals.localize("helper.creator.invalidimage.desc", new String[0]), "", "", "", "", "", "" });
                        final FMNotificationPopup fmNotificationPopup2;
                        final FMNotificationPopup pop2 = fmNotificationPopup2;
                        PopupHandler.displayPopup((Popup)pop2);
                    }
                }
                else {
                    PopupHandler.displayPopup((Popup)this);
                }
                return;
            }, new String[] { "jpg", "jpeg", "png" });
            if (this.handler.backgroundTexture != null) {
                cf.setText(this.handler.backgroundTexturePath);
            }
            PopupHandler.displayPopup((Popup)cf);
        }));
        (this.setPanoramaButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.backgroundoptions.panoramas.set", new String[0]), true, press -> {
            if (this.panoramaSwitcher.getSelectedValue() != null && PanoramaHandler.panoramaExists(this.panoramaSwitcher.getSelectedValue())) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.resetBackgrounds();
                this.handler.backgroundPanorama = PanoramaHandler.getPanorama(this.panoramaSwitcher.getSelectedValue());
            }
        })).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.backgroundoptions.panoramas.set.desc", new String[0]), "%n%"));
        this.addButton(this.setPanoramaButton);
        if (this.panoramaSwitcher.getSelectedValue() == null) {
            this.setPanoramaButton.field_146124_l = false;
        }
        (this.clearPanoramaButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.backgroundoptions.panoramas.clear", new String[0]), true, press -> {
            if (this.handler.backgroundPanorama != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.handler.backgroundPanorama = null;
        })).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.backgroundoptions.panoramas.clear.desc", new String[0]), "%n%"));
        this.addButton(this.clearPanoramaButton);
        if (this.panoramaSwitcher.getSelectedValue() == null) {
            this.clearPanoramaButton.field_146124_l = false;
        }
        (this.setSlideshowButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.backgroundoptions.backgroundslideshow.set", new String[0]), true, press -> {
            if (this.slideshowSwitcher.getSelectedValue() != null && SlideshowHandler.slideshowExists(this.slideshowSwitcher.getSelectedValue())) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.resetBackgrounds();
                this.handler.backgroundSlideshow = SlideshowHandler.getSlideshow(this.slideshowSwitcher.getSelectedValue());
            }
        })).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.backgroundoptions.backgroundslideshow.set.desc", new String[0]), "%n%"));
        this.addButton(this.setSlideshowButton);
        if (this.slideshowSwitcher.getSelectedValue() == null) {
            this.setSlideshowButton.field_146124_l = false;
        }
        (this.clearSlideshowButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.backgroundoptions.backgroundslideshow.clear", new String[0]), true, press -> {
            if (this.handler.backgroundSlideshow != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.handler.backgroundSlideshow = null;
        })).setDescription(StringUtils.splitLines(Locals.localize("helper.creator.backgroundoptions.backgroundslideshow.clear.desc", new String[0]), "%n%"));
        this.addButton(this.clearSlideshowButton);
        if (this.slideshowSwitcher.getSelectedValue() == null) {
            this.clearSlideshowButton.field_146124_l = false;
        }
        (this.setAnimationButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.creator.backgroundoptions.backgroundanimation.set", new String[0]), true, press -> {
            if (this.animationSwitcher.getSelectedValue() != null) {
                this.handler.backgroundAnimationNames.clear();
                this.handler.setBackgroundAnimations(this.animationSwitcher.getSelectedValue());
            }
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.creator.backgroundoptions.backgroundanimation.set.desc", new String[0]), "%n%"));
        this.addButton(this.setAnimationButton);
        if (this.animationSwitcher.getSelectedValue() == null) {
            this.setAnimationButton.field_146124_l = false;
        }
        (this.clearAnimationButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.creator.backgroundoptions.backgroundanimation.clear", new String[0]), true, press -> {
            if (!this.handler.backgroundAnimationNames.isEmpty()) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.handler.setBackgroundAnimations((String[])null);
            this.handler.backgroundAnimationNames.clear();
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.creator.backgroundoptions.backgroundanimation.clear.desc", new String[0]), "%n%"));
        this.addButton(this.clearAnimationButton);
        if (this.animationSwitcher.getSelectedValue() == null) {
            this.clearAnimationButton.field_146124_l = false;
        }
        this.addButton(this.chooseCustomBackgroundButton = new AdvancedButton(0, 0, 100, 20, "", true, press -> {
            if (this.isCustomType(this.typeSwitcher.getSelectedValueIndex())) {
                final MenuBackgroundType t = this.customBackgroundTypes.get(this.typeSwitcher.getSelectedValueIndex());
                if (t != null && t.needsInputString()) {
                    t.onInputStringButtonPress(this.handler, this);
                }
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (BackgroundOptionsPopup.this.isCustomType(BackgroundOptionsPopup.this.typeSwitcher.getSelectedValueIndex())) {
                    final MenuBackgroundType t = BackgroundOptionsPopup.this.customBackgroundTypes.get(BackgroundOptionsPopup.this.typeSwitcher.getSelectedValueIndex());
                    if (t != null && t.needsInputString()) {
                        this.field_146126_j = t.inputStringButtonLabel();
                        if (t.inputStringButtonTooltip() != null) {
                            this.setDescription((String[])t.inputStringButtonTooltip().toArray(new String[0]));
                        }
                    }
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        });
        this.setCustomBackgroundButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.editor.backgrounds.custom.setbackground", new String[0]), true, press -> {
            if (this.isCustomType(this.typeSwitcher.getSelectedValueIndex())) {
                final MenuBackgroundType t = this.customBackgroundTypes.get(this.typeSwitcher.getSelectedValueIndex());
                if (t != null && !t.needsInputString() && this.customBackgroundSwitcher.getSelectedValue() != null) {
                    final MenuBackground b = t.getBackgroundByIdentifier(this.customBackgroundSwitcher.getSelectedValue());
                    if (b != null) {
                        if (handler.customMenuBackground == null || handler.customMenuBackground != b) {
                            handler.history.saveSnapshot(handler.history.createSnapshot());
                        }
                        this.resetBackgrounds();
                        b.onOpenMenu();
                        handler.customMenuBackground = b;
                        handler.customMenuBackgroundInputString = null;
                    }
                }
            }
        });
        this.setCustomBackgroundButton.field_146124_l = false;
        this.addButton(this.setCustomBackgroundButton);
        (this.clearCustomBackgroundButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.editor.backgrounds.custom.clearbackground", new String[0]), true, press -> {
            if (this.handler.customMenuBackground != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            if (this.handler.customMenuBackground != null) {
                this.handler.customMenuBackground.onResetBackground();
            }
            this.handler.customMenuBackground = null;
            this.handler.customMenuBackgroundInputString = null;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.custom.clearbackground.desc", new String[0]), "%n%"));
        this.clearCustomBackgroundButton.field_146124_l = false;
        this.addButton(this.clearCustomBackgroundButton);
        (this.clearImageButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.image.clear", new String[0]), true, press -> {
            if (this.handler.backgroundTexture != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.handler.backgroundTexture = null;
            this.handler.backgroundTexturePath = null;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.image.clear.btn.desc", new String[0]), "%n%"));
        this.addButton(this.clearImageButton);
        this.addButton(this.doneButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.done", new String[0]), true, press -> this.setDisplayed(false)));
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.isDisplayed()) {
            List<String> typeDescription = null;
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§l" + Locals.localize("fancymenu.helper.editor.layoutoptions.backgroundoptions.setbackground", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 110, -1);
            this.typeSwitcher.render(renderIn.field_146294_l / 2 - this.typeSwitcher.getTotalWidth() / 2, renderIn.field_146295_m / 2 - 85);
            this.chooseTextureButton.field_146125_m = false;
            this.setPanoramaButton.field_146125_m = false;
            this.setSlideshowButton.field_146125_m = false;
            this.clearPanoramaButton.field_146125_m = false;
            this.clearSlideshowButton.field_146125_m = false;
            this.setAnimationButton.field_146125_m = false;
            this.clearAnimationButton.field_146125_m = false;
            this.clearImageButton.field_146125_m = false;
            this.setCustomBackgroundButton.field_146125_m = false;
            this.clearCustomBackgroundButton.field_146125_m = false;
            this.chooseCustomBackgroundButton.field_146125_m = false;
            final String selectedType = this.typeSwitcher.getSelectedValue();
            if (selectedType.equals(Locals.localize("helper.creator.backgroundoptions.backgroundanimation", new String[0]))) {
                typeDescription = Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.animation.desc", new String[0]), "%n%"));
                this.func_73732_a(Minecraft.func_71410_x().field_71466_p, Locals.localize("fancymenu.helper.editor.backgrounds.choose", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 50, -1);
                this.animationSwitcher.render(renderIn.field_146294_l / 2 - this.animationSwitcher.getTotalWidth() / 2, renderIn.field_146295_m / 2 - 35);
                this.setAnimationButton.field_146128_h = renderIn.field_146294_l / 2 - this.setAnimationButton.field_146120_f / 2;
                this.setAnimationButton.field_146129_i = renderIn.field_146295_m / 2 - 5;
                this.clearAnimationButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearAnimationButton.field_146120_f / 2;
                this.clearAnimationButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
                this.setAnimationButton.field_146125_m = true;
                this.clearAnimationButton.field_146125_m = true;
            }
            else if (selectedType.equals(Locals.localize("helper.creator.backgroundoptions.backgroundimage", new String[0]))) {
                typeDescription = Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.image.desc", new String[0]), "%n%"));
                this.chooseTextureButton.field_146128_h = renderIn.field_146294_l / 2 - this.chooseTextureButton.field_146120_f / 2;
                this.chooseTextureButton.field_146129_i = renderIn.field_146295_m / 2 - 25;
                this.chooseTextureButton.field_146125_m = true;
                this.clearImageButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearPanoramaButton.field_146120_f / 2;
                this.clearImageButton.field_146129_i = renderIn.field_146295_m / 2;
                this.clearImageButton.field_146125_m = true;
            }
            else if (selectedType.equals(Locals.localize("helper.creator.backgroundoptions.backgroundpanorama", new String[0]))) {
                typeDescription = Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.panorama.desc", new String[0]), "%n%"));
                this.func_73732_a(Minecraft.func_71410_x().field_71466_p, Locals.localize("fancymenu.helper.editor.backgrounds.choose", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 50, -1);
                this.panoramaSwitcher.render(renderIn.field_146294_l / 2 - this.panoramaSwitcher.getTotalWidth() / 2, renderIn.field_146295_m / 2 - 35);
                this.setPanoramaButton.field_146128_h = renderIn.field_146294_l / 2 - this.setPanoramaButton.field_146120_f / 2;
                this.setPanoramaButton.field_146129_i = renderIn.field_146295_m / 2 - 5;
                this.clearPanoramaButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearPanoramaButton.field_146120_f / 2;
                this.clearPanoramaButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
                this.setPanoramaButton.field_146125_m = true;
                this.clearPanoramaButton.field_146125_m = true;
            }
            else if (selectedType.equals(Locals.localize("helper.creator.backgroundoptions.backgroundslideshow", new String[0]))) {
                typeDescription = Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.backgrounds.slideshow.desc", new String[0]), "%n%"));
                this.func_73732_a(Minecraft.func_71410_x().field_71466_p, Locals.localize("fancymenu.helper.editor.backgrounds.choose", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 50, -1);
                this.slideshowSwitcher.render(renderIn.field_146294_l / 2 - this.slideshowSwitcher.getTotalWidth() / 2, renderIn.field_146295_m / 2 - 35);
                this.setSlideshowButton.field_146128_h = renderIn.field_146294_l / 2 - this.setSlideshowButton.field_146120_f / 2;
                this.setSlideshowButton.field_146129_i = renderIn.field_146295_m / 2 - 5;
                this.clearSlideshowButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearSlideshowButton.field_146120_f / 2;
                this.clearSlideshowButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
                this.setSlideshowButton.field_146125_m = true;
                this.clearSlideshowButton.field_146125_m = true;
            }
            else if (this.isCustomType(this.typeSwitcher.getSelectedValueIndex())) {
                final MenuBackgroundType t = this.customBackgroundTypes.get(this.typeSwitcher.getSelectedValueIndex());
                if (t != null) {
                    typeDescription = t.getDescription();
                    if (t.needsInputString()) {
                        this.chooseCustomBackgroundButton.field_146128_h = renderIn.field_146294_l / 2 - this.chooseCustomBackgroundButton.field_146120_f / 2;
                        this.chooseCustomBackgroundButton.field_146129_i = renderIn.field_146295_m / 2 - 25;
                        this.chooseCustomBackgroundButton.field_146125_m = true;
                        this.chooseCustomBackgroundButton.field_146124_l = true;
                        this.clearCustomBackgroundButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearCustomBackgroundButton.field_146120_f / 2;
                        this.clearCustomBackgroundButton.field_146129_i = renderIn.field_146295_m / 2;
                        this.clearCustomBackgroundButton.field_146125_m = true;
                        if (this.handler.customMenuBackground == null) {
                            this.clearCustomBackgroundButton.field_146124_l = false;
                        }
                        else {
                            this.clearCustomBackgroundButton.field_146124_l = true;
                        }
                    }
                    else {
                        final List<MenuBackground> backgrounds = t.getBackgrounds();
                        if (this.lastSelectedTypeIndex != this.typeSwitcher.getSelectedValueIndex() || this.customBackgroundSwitcher == null) {
                            (this.customBackgroundSwitcher = new HorizontalSwitcher(120, true, new String[0])).setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
                            this.customBackgroundSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
                            for (final MenuBackground b : backgrounds) {
                                this.customBackgroundSwitcher.addValue(b.getIdentifier());
                            }
                        }
                        this.setCustomBackgroundButton.field_146125_m = true;
                        this.clearCustomBackgroundButton.field_146125_m = true;
                        if (this.customBackgroundSwitcher.getSelectedValue() == null) {
                            this.setCustomBackgroundButton.field_146124_l = false;
                        }
                        else {
                            this.setCustomBackgroundButton.field_146124_l = true;
                        }
                        if (this.handler.customMenuBackground == null) {
                            this.clearCustomBackgroundButton.field_146124_l = false;
                        }
                        else {
                            this.clearCustomBackgroundButton.field_146124_l = true;
                        }
                        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, Locals.localize("fancymenu.helper.editor.backgrounds.choose", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 50, -1);
                        this.customBackgroundSwitcher.render(renderIn.field_146294_l / 2 - this.customBackgroundSwitcher.getTotalWidth() / 2, renderIn.field_146295_m / 2 - 35);
                        this.setCustomBackgroundButton.field_146128_h = renderIn.field_146294_l / 2 - this.setCustomBackgroundButton.field_146120_f / 2;
                        this.setCustomBackgroundButton.field_146129_i = renderIn.field_146295_m / 2 - 5;
                        this.clearCustomBackgroundButton.field_146128_h = renderIn.field_146294_l / 2 - this.clearCustomBackgroundButton.field_146120_f / 2;
                        this.clearCustomBackgroundButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
                    }
                }
            }
            this.lastSelectedTypeIndex = this.typeSwitcher.getSelectedValueIndex();
            this.doneButton.field_146128_h = renderIn.field_146294_l / 2 - this.doneButton.field_146120_f / 2;
            this.doneButton.field_146129_i = renderIn.field_146295_m / 2 + 85;
            this.renderButtons(mouseX, mouseY);
            if (typeDescription != null && !typeDescription.isEmpty()) {
                final int xStart = renderIn.field_146294_l / 2 - this.typeSwitcher.getTotalWidth() / 2;
                final int yStart = renderIn.field_146295_m / 2 - 85;
                final int xEnd = xStart + this.typeSwitcher.getTotalWidth();
                final int yEnd = yStart + this.typeSwitcher.getHeight();
                final int mX = MouseInput.getMouseX();
                final int mY = MouseInput.getMouseY();
                if (mX >= xStart && mX <= xEnd && mY >= yStart && mY <= yEnd) {
                    renderDescription(mX, mY, typeDescription);
                }
            }
        }
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 257 && this.isDisplayed()) {
            this.setDisplayed(false);
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 256 && this.isDisplayed()) {
            this.setDisplayed(false);
        }
    }
    
    public void resetBackgrounds() {
        this.handler.setBackgroundAnimations((String[])null);
        this.handler.backgroundAnimationNames.clear();
        this.handler.backgroundTexture = null;
        this.handler.backgroundTexturePath = null;
        this.handler.backgroundPanorama = null;
        this.handler.backgroundSlideshow = null;
        this.handler.customMenuBackground = null;
        this.handler.customMenuBackgroundInputString = null;
    }
    
    public boolean isCustomType(final int index) {
        return this.customBackgroundTypes.containsKey(index);
    }
    
    public static void renderDescriptionBackground(final int x, final int y, final int width, final int height) {
        Gui.func_73734_a(x, y, x + width, y + height, new Color(26, 26, 26, 250).getRGB());
    }
    
    public static void renderDescription(int mouseX, int mouseY, final List<String> desc) {
        if (desc != null) {
            int width = 10;
            int height = 10;
            for (final String s : desc) {
                final int i = Minecraft.func_71410_x().field_71466_p.func_78256_a(s) + 10;
                if (i > width) {
                    width = i;
                }
                height += 10;
            }
            mouseX += 5;
            mouseY += 5;
            if (Minecraft.func_71410_x().field_71462_r.field_146294_l < mouseX + width) {
                mouseX -= width + 10;
            }
            if (Minecraft.func_71410_x().field_71462_r.field_146295_m < mouseY + height) {
                mouseY -= height + 10;
            }
            renderDescriptionBackground(mouseX, mouseY, width, height);
            GlStateManager.func_179147_l();
            int i2 = 5;
            for (final String s2 : desc) {
                Minecraft.func_71410_x().field_71466_p.func_175063_a(s2, (float)(mouseX + 5), (float)(mouseY + i2), -1);
                i2 += 10;
            }
            GlStateManager.func_179084_k();
        }
    }
    
    public static class BackgroundOptionsSwitcher extends HorizontalSwitcher
    {
        public BackgroundOptionsSwitcher(final int displayWidth, final boolean ignoreBlockedInput, final String... values) {
            super(displayWidth, ignoreBlockedInput, values);
        }
        
        public int getSelectedValueIndex() {
            try {
                final Field f = HorizontalSwitcher.class.getDeclaredField("selected");
                f.setAccessible(true);
                return f.getInt(this);
            }
            catch (final Exception e) {
                e.printStackTrace();
                return -1;
            }
        }
    }
}
