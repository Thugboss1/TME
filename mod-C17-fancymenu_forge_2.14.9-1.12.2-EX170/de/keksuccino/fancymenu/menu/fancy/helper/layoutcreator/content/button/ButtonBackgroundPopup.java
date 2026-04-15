// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import java.io.File;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.util.Collection;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.konkrete.gui.content.HorizontalSwitcher;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class ButtonBackgroundPopup extends FMPopup
{
    protected LayoutEditorScreen handler;
    protected MenuHandlerBase.ButtonCustomizationContainer customizationContainer;
    protected HorizontalSwitcher normalBackgroundTypeSwitcher;
    protected HorizontalSwitcher hoverBackgroundTypeSwitcher;
    protected AdvancedTextField normalBackgroundImageTextField;
    protected AdvancedTextField hoverBackgroundImageTextField;
    protected HorizontalSwitcher normalBackgroundAnimationSwitcher;
    protected HorizontalSwitcher hoverBackgroundAnimationSwitcher;
    protected AdvancedButton chooseNormalBackgroundImageButton;
    protected AdvancedButton chooseHoverBackgroundImageButton;
    protected AdvancedButton doneButton;
    protected AdvancedButton cancelButton;
    protected Runnable onClose;
    public boolean saveSnapshots;
    
    public ButtonBackgroundPopup(final LayoutEditorScreen handler, final MenuHandlerBase.ButtonCustomizationContainer customizationContainer) {
        super(240);
        this.onClose = null;
        this.saveSnapshots = true;
        this.handler = handler;
        this.customizationContainer = customizationContainer;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        (this.normalBackgroundTypeSwitcher = new HorizontalSwitcher(100, true, new String[] { Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]), Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]) })).setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.normalBackgroundTypeSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        if (this.customizationContainer.normalBackground != null && this.customizationContainer.normalBackground.startsWith("animation:")) {
            this.normalBackgroundTypeSwitcher.setSelectedValue(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]));
        }
        (this.hoverBackgroundTypeSwitcher = new HorizontalSwitcher(100, true, new String[] { Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]), Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]) })).setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.hoverBackgroundTypeSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        if (this.customizationContainer.hoverBackground != null && this.customizationContainer.hoverBackground.startsWith("animation:")) {
            this.hoverBackgroundTypeSwitcher.setSelectedValue(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]));
        }
        final List<String> aniList = new ArrayList<String>();
        aniList.add("-- " + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation.none", new String[0]) + " --");
        aniList.addAll(AnimationHandler.getCustomAnimationNames());
        final String[] aniArray = aniList.toArray(new String[0]);
        this.normalBackgroundAnimationSwitcher = new HorizontalSwitcher(200, true, aniArray);
        if (this.customizationContainer.normalBackground != null && this.customizationContainer.normalBackground.startsWith("animation:")) {
            final String aniName = this.customizationContainer.normalBackground.split("[:]", 2)[1];
            this.normalBackgroundAnimationSwitcher.setSelectedValue(aniName);
            if (!this.normalBackgroundAnimationSwitcher.getSelectedValue().equals(aniName)) {
                this.normalBackgroundAnimationSwitcher.setSelectedValue("-- " + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation.none", new String[0]) + " --");
            }
        }
        this.normalBackgroundAnimationSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.normalBackgroundAnimationSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        this.hoverBackgroundAnimationSwitcher = new HorizontalSwitcher(200, true, aniArray);
        if (this.customizationContainer.hoverBackground != null && this.customizationContainer.hoverBackground.startsWith("animation:")) {
            final String aniName = this.customizationContainer.hoverBackground.split("[:]", 2)[1];
            this.hoverBackgroundAnimationSwitcher.setSelectedValue(aniName);
            if (!this.hoverBackgroundAnimationSwitcher.getSelectedValue().equals(aniName)) {
                this.hoverBackgroundAnimationSwitcher.setSelectedValue("-- " + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation.none", new String[0]) + " --");
            }
        }
        this.hoverBackgroundAnimationSwitcher.setButtonColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), UIBase.getButtonBorderIdleColor(), UIBase.getButtonBorderHoverColor(), 1);
        this.hoverBackgroundAnimationSwitcher.setValueBackgroundColor(UIBase.getButtonIdleColor());
        (this.normalBackgroundImageTextField = new AdvancedTextField(font, 0, 0, 200, 20, true, (CharacterFilter)null)).func_146203_f(10000);
        if (this.customizationContainer.normalBackground != null && !this.customizationContainer.normalBackground.startsWith("animation:")) {
            this.normalBackgroundImageTextField.func_146180_a(this.customizationContainer.normalBackground);
        }
        (this.hoverBackgroundImageTextField = new AdvancedTextField(font, 0, 0, 200, 20, true, (CharacterFilter)null)).func_146203_f(10000);
        if (this.customizationContainer.hoverBackground != null && !this.customizationContainer.hoverBackground.startsWith("animation:")) {
            this.hoverBackgroundImageTextField.func_146180_a(this.customizationContainer.hoverBackground);
        }
        this.colorizePopupButton(this.chooseNormalBackgroundImageButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image.chooseimage", new String[0]), true, press -> {
            final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                if (call != null) {
                    final File home = Minecraft.func_71410_x().field_71412_D;
                    call = call.replace("\\", "/");
                    File f = new File(call);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        f = new File(Minecraft.func_71410_x().field_71412_D, call);
                    }
                    final String filteredName = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
                    if (f.isFile()) {
                        if (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png")) {
                            if (filteredName.equals(f.getName())) {
                                if (call.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                                    call = call.replace(home.getAbsolutePath().replace("\\", "/"), "");
                                    if (call.startsWith("\\") || call.startsWith("/")) {
                                        call = call.substring(1);
                                    }
                                }
                                this.normalBackgroundImageTextField.func_146180_a(call);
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
                            PopupHandler.displayPopup((Popup)this);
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
            PopupHandler.displayPopup((Popup)cf);
        }));
        this.addButton(this.chooseNormalBackgroundImageButton);
        this.colorizePopupButton(this.chooseHoverBackgroundImageButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image.chooseimage", new String[0]), true, press -> {
            final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                if (call != null) {
                    final File home = Minecraft.func_71410_x().field_71412_D;
                    call = call.replace("\\", "/");
                    File f = new File(call);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        f = new File(Minecraft.func_71410_x().field_71412_D, call);
                    }
                    final String filteredName = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
                    if (f.isFile()) {
                        if (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png")) {
                            if (filteredName.equals(f.getName())) {
                                if (call.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                                    call = call.replace(home.getAbsolutePath().replace("\\", "/"), "");
                                    if (call.startsWith("\\") || call.startsWith("/")) {
                                        call = call.substring(1);
                                    }
                                }
                                this.hoverBackgroundImageTextField.func_146180_a(call);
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
                            PopupHandler.displayPopup((Popup)this);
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
            PopupHandler.displayPopup((Popup)cf);
        }));
        this.addButton(this.chooseHoverBackgroundImageButton);
        this.colorizePopupButton(this.doneButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.done", new String[0]), true, call -> {
            this.applyChangesToLayout();
            if (this.onClose != null) {
                this.onClose.run();
            }
            this.setDisplayed(false);
        }));
        this.addButton(this.doneButton);
        this.colorizePopupButton(this.cancelButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, call -> {
            if (this.onClose != null) {
                this.onClose.run();
            }
            this.setDisplayed(false);
        }));
        this.addButton(this.cancelButton);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEnterPressed);
    }
    
    public ButtonBackgroundPopup(final LayoutEditorScreen handler, final MenuHandlerBase.ButtonCustomizationContainer customizationContainer, final Runnable onClose) {
        this(handler, customizationContainer);
        this.onClose = onClose;
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final int midX = renderIn.field_146294_l / 2;
        final int midY = renderIn.field_146295_m / 2;
        final float partial = Minecraft.func_71410_x().func_184121_ak();
        this.func_73732_a(font, "§l" + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.normalbackground", new String[0]), midX, midY - 113, -1);
        this.normalBackgroundTypeSwitcher.render(midX - this.normalBackgroundTypeSwitcher.getTotalWidth() / 2, midY - 100);
        if (this.normalBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]))) {
            this.normalBackgroundImageTextField.field_146209_f = midX - this.normalBackgroundImageTextField.func_146200_o() / 2;
            this.normalBackgroundImageTextField.field_146210_g = midY - 70;
            this.normalBackgroundImageTextField.func_146194_f();
            this.chooseNormalBackgroundImageButton.field_146125_m = true;
            this.chooseNormalBackgroundImageButton.field_146128_h = midX - this.chooseNormalBackgroundImageButton.field_146120_f / 2;
            this.chooseNormalBackgroundImageButton.field_146129_i = midY - 45;
        }
        else if (this.normalBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]))) {
            this.chooseNormalBackgroundImageButton.field_146125_m = false;
            this.normalBackgroundAnimationSwitcher.render(midX - this.normalBackgroundAnimationSwitcher.getTotalWidth() / 2, midY - 62);
        }
        this.func_73732_a(font, "§l" + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.hoverbackground", new String[0]), midX, midY - 15, -1);
        this.hoverBackgroundTypeSwitcher.render(midX - this.hoverBackgroundTypeSwitcher.getTotalWidth() / 2, midY - 2);
        if (this.hoverBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]))) {
            this.hoverBackgroundImageTextField.field_146209_f = midX - this.hoverBackgroundImageTextField.func_146200_o() / 2;
            this.hoverBackgroundImageTextField.field_146210_g = midY + 28;
            this.hoverBackgroundImageTextField.func_146194_f();
            this.chooseHoverBackgroundImageButton.field_146125_m = true;
            this.chooseHoverBackgroundImageButton.field_146128_h = midX - this.chooseHoverBackgroundImageButton.field_146120_f / 2;
            this.chooseHoverBackgroundImageButton.field_146129_i = midY + 53;
        }
        else if (this.hoverBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0]))) {
            this.chooseHoverBackgroundImageButton.field_146125_m = false;
            this.hoverBackgroundAnimationSwitcher.render(midX - this.hoverBackgroundAnimationSwitcher.getTotalWidth() / 2, midY + 40);
        }
        this.doneButton.field_146128_h = midX - this.doneButton.field_146120_f - 5;
        this.doneButton.field_146129_i = midY + 80;
        this.cancelButton.field_146128_h = midX + 5;
        this.cancelButton.field_146129_i = midY + 80;
        this.renderButtons(mouseX, mouseY);
    }
    
    protected void applyChangesToLayout() {
        if (this.saveSnapshots) {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        }
        this.customizationContainer.normalBackground = null;
        this.customizationContainer.hoverBackground = null;
        if (this.normalBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]))) {
            if (this.normalBackgroundImageTextField.func_146179_b() != null && !this.normalBackgroundImageTextField.func_146179_b().replace(" ", "").equals("")) {
                File f = new File(this.normalBackgroundImageTextField.func_146179_b());
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    f = new File(Minecraft.func_71410_x().field_71412_D, this.normalBackgroundImageTextField.func_146179_b());
                }
                if (f.isFile() && (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png") || f.getPath().toLowerCase().endsWith(".gif"))) {
                    this.customizationContainer.normalBackground = this.normalBackgroundImageTextField.func_146179_b();
                }
            }
        }
        else if (this.normalBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0])) && !this.normalBackgroundAnimationSwitcher.getSelectedValue().equals("-- " + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation.none", new String[0]) + " --") && AnimationHandler.animationExists(this.normalBackgroundAnimationSwitcher.getSelectedValue())) {
            this.customizationContainer.normalBackground = "animation:" + this.normalBackgroundAnimationSwitcher.getSelectedValue();
        }
        if (this.hoverBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.image", new String[0]))) {
            if (this.hoverBackgroundImageTextField.func_146179_b() != null && !this.hoverBackgroundImageTextField.func_146179_b().replace(" ", "").equals("")) {
                File f = new File(this.hoverBackgroundImageTextField.func_146179_b());
                if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    f = new File(Minecraft.func_71410_x().field_71412_D, this.hoverBackgroundImageTextField.func_146179_b());
                }
                if (f.isFile() && (f.getPath().toLowerCase().endsWith(".jpg") || f.getPath().toLowerCase().endsWith(".jpeg") || f.getPath().toLowerCase().endsWith(".png") || f.getPath().toLowerCase().endsWith(".gif"))) {
                    this.customizationContainer.hoverBackground = this.hoverBackgroundImageTextField.func_146179_b();
                }
            }
        }
        else if (this.hoverBackgroundTypeSwitcher.getSelectedValue().equals(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation", new String[0])) && !this.hoverBackgroundAnimationSwitcher.getSelectedValue().equals("-- " + Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.type.animation.none", new String[0]) + " --") && AnimationHandler.animationExists(this.hoverBackgroundAnimationSwitcher.getSelectedValue())) {
            this.customizationContainer.hoverBackground = "animation:" + this.hoverBackgroundAnimationSwitcher.getSelectedValue();
        }
    }
    
    protected void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed()) {
            this.applyChangesToLayout();
            if (this.onClose != null) {
                this.onClose.run();
            }
            this.setDisplayed(false);
        }
    }
    
    protected void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            if (this.onClose != null) {
                this.onClose.run();
            }
            this.setDisplayed(false);
        }
    }
}
