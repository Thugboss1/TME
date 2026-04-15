// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button;

import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import java.io.File;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMNotificationPopup;
import java.awt.Color;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import java.util.ArrayList;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.button.ButtonData;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;

public class LayoutVanillaButton extends LayoutElement
{
    public final ButtonData button;
    public final MenuHandlerBase.ButtonCustomizationContainer customizationContainer;
    
    public LayoutVanillaButton(final MenuHandlerBase.ButtonCustomizationContainer customizationContainer, final ButtonData button, final LayoutEditorScreen handler) {
        super(new LayoutButtonDummyCustomizationItem(customizationContainer, button.label, button.width, button.height, button.x, button.y), true, handler, false);
        this.button = button;
        this.object.orientation = "original";
        this.customizationContainer = customizationContainer;
        this.object.loadingRequirementContainer = this.customizationContainer.loadingRequirementContainer;
        this.init();
    }
    
    @Override
    public void init() {
        this.orderable = false;
        this.copyable = false;
        super.init();
        final AdvancedButton b0 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.vanillabutton.resetorientation", new String[0]), press -> {
            if (!this.object.orientation.equals("original")) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.object.orientation = "original";
            this.object.posX = this.button.x;
            this.object.posY = this.button.y;
            this.object.setWidth(this.button.width);
            this.object.setHeight(this.button.height);
            this.rightclickMenu.closeMenu();
            this.handler.postRenderTasks.add(new Runnable() {
                @Override
                public void run() {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)LayoutVanillaButton.this.handler);
                }
            });
        });
        this.rightclickMenu.addContent(b0);
        this.rightclickMenu.addSeparator();
        final AdvancedButton buttonBackgroundButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground", new String[0]), press -> {
            final ButtonBackgroundPopup pop = new ButtonBackgroundPopup(this.handler, this.customizationContainer);
            PopupHandler.displayPopup((Popup)pop);
        });
        this.rightclickMenu.addContent(buttonBackgroundButton);
        String loopAniLabel = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.loopanimation.on", new String[0]);
        if (!this.customizationContainer.loopAnimation) {
            loopAniLabel = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.loopanimation.off", new String[0]);
        }
        final AdvancedButton loopBackgroundAnimationButton = new AdvancedButton(0, 0, 0, 0, loopAniLabel, press -> {
            if (this.customizationContainer.loopAnimation) {
                this.customizationContainer.loopAnimation = false;
                ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.loopanimation.off", new String[0]);
            }
            else {
                this.customizationContainer.loopAnimation = true;
                ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.loopanimation.on", new String[0]);
            }
        });
        loopBackgroundAnimationButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.loopanimation.btn.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(loopBackgroundAnimationButton);
        String restartAniLabel = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.restartonhover.on", new String[0]);
        if (!this.customizationContainer.restartAnimationOnHover) {
            restartAniLabel = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.restartonhover.off", new String[0]);
        }
        final AdvancedButton restartAnimationOnHoverButton = new AdvancedButton(0, 0, 0, 0, restartAniLabel, press -> {
            if (this.customizationContainer.restartAnimationOnHover) {
                this.customizationContainer.restartAnimationOnHover = false;
                ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.restartonhover.off", new String[0]);
            }
            else {
                this.customizationContainer.restartAnimationOnHover = true;
                ((AdvancedButton)press).field_146126_j = Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.restartonhover.on", new String[0]);
            }
        });
        restartAnimationOnHoverButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.items.buttons.buttonbackground.restartonhover.btn.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(restartAnimationOnHoverButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b2 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.editlabel", new String[0]), press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.button.editlabel", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (this.customizationContainer.customButtonLabel == null || !this.customizationContainer.customButtonLabel.equals(call)) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    this.customizationContainer.customButtonLabel = call;
                }
                return;
            });
            s.multilineMode = false;
            s.setText(StringUtils.convertFormatCodes(this.object.value, "§", "&"));
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        this.rightclickMenu.addContent(b2);
        final AdvancedButton b3 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.resetlabel", new String[0]), press -> {
            if (this.customizationContainer.customButtonLabel != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.customizationContainer.customButtonLabel = null;
            this.rightclickMenu.closeMenu();
        });
        this.rightclickMenu.addContent(b3);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b4 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoverlabel", new String[0]), press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.button.hoverlabel", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (this.customizationContainer.hoverLabel == null || !this.customizationContainer.hoverLabel.equals(StringUtils.convertFormatCodes(call, "&", "§"))) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    this.customizationContainer.hoverLabel = StringUtils.convertFormatCodes(call, "&", "§");
                }
                return;
            });
            s.multilineMode = false;
            if (this.customizationContainer.hoverLabel != null) {
                s.setText(StringUtils.convertFormatCodes(this.customizationContainer.hoverLabel, "§", "&"));
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        this.rightclickMenu.addContent(b4);
        final AdvancedButton b5 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoverlabel.reset", new String[0]), press -> {
            if (this.customizationContainer.hoverLabel != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.customizationContainer.hoverLabel = null;
            this.rightclickMenu.closeMenu();
            this.rightclickMenu.closeMenu();
        });
        this.rightclickMenu.addContent(b5);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b6 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoversound", new String[0]), press -> {
            final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        File f = new File(call);
                        if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                            f = new File(Minecraft.func_71410_x().field_71412_D, call);
                        }
                        if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                            if (this.customizationContainer.hoverSound == null || !this.customizationContainer.hoverSound.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.customizationContainer.hoverSound = call;
                        }
                        else {
                            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.customizationContainer.hoverSound != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.hoverSound = null;
                        this.rightclickMenu.closeMenu();
                    }
                }
                return;
            }, new String[] { "wav" });
            if (this.customizationContainer.hoverSound != null) {
                cf.setText(this.customizationContainer.hoverSound);
            }
            PopupHandler.displayPopup((Popup)cf);
        });
        this.rightclickMenu.addContent(b6);
        final AdvancedButton b7 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.clicksound", new String[0]), press -> {
            final ChooseFilePopup cf = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (!call.replace(" ", "").equals("")) {
                        File f = new File(call);
                        if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                            f = new File(Minecraft.func_71410_x().field_71412_D, call);
                        }
                        if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                            if (this.customizationContainer.clickSound == null || !this.customizationContainer.clickSound.equals(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.customizationContainer.clickSound = call;
                        }
                        else {
                            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.invalidaudio.title", new String[0]), "", Locals.localize("helper.creator.invalidaudio.desc", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.customizationContainer.clickSound != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.clickSound = null;
                        this.rightclickMenu.closeMenu();
                    }
                }
                return;
            }, new String[] { "wav" });
            if (this.customizationContainer.clickSound != null) {
                cf.setText(this.customizationContainer.clickSound);
            }
            PopupHandler.displayPopup((Popup)cf);
        });
        this.rightclickMenu.addContent(b7);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b8 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.vanillabutton.autoclick", new String[0]), press -> {
            final FMTextInputPopup pop = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.vanillabutton.autoclick.popup", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (call.replace(" ", "").equals("") || !MathUtils.isInteger(call)) {
                        if (this.customizationContainer.autoButtonClicks != 0) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.autoButtonClicks = 0;
                    }
                    else {
                        if (this.customizationContainer.autoButtonClicks != Integer.parseInt(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.autoButtonClicks = Integer.parseInt(call);
                    }
                }
                return;
            });
            pop.setText("" + this.customizationContainer.autoButtonClicks);
            PopupHandler.displayPopup((Popup)pop);
        });
        this.rightclickMenu.addContent(b8);
        final AdvancedButton b9 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.btndescription", new String[0]), press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.button.btndescription", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    call = call.replace("\n", "%n%");
                    if (!call.replace(" ", "").equals("")) {
                        if (this.customizationContainer.buttonDescription == null || !this.customizationContainer.buttonDescription.equals(call)) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.buttonDescription = call;
                    }
                    else {
                        if (this.customizationContainer.buttonDescription != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.customizationContainer.buttonDescription = null;
                    }
                }
                return;
            });
            if (this.customizationContainer.buttonDescription != null) {
                s.setText(this.customizationContainer.buttonDescription.replace("%n%", "\n"));
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        final List<String> l = new ArrayList<String>();
        for (final String s : StringUtils.splitLines(Locals.localize("helper.creator.items.button.btndescription.desc", new String[0]), "%n%")) {
            l.add(s.replace("#n#", "%n%"));
        }
        b9.setDescription((String[])l.toArray(new String[0]));
        this.rightclickMenu.addContent(b9);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY) {
        if (this.customizationContainer.customButtonLabel != null) {
            this.object.value = StringUtils.convertFormatCodes(this.customizationContainer.customButtonLabel, "&", "§");
        }
        else {
            this.object.value = this.button.label;
        }
        if (!this.canBeModified()) {
            if (this.isDragged() && this.handler.isFocused(this) && (this.startX != this.object.posX || this.startY != this.object.posY)) {
                this.handler.setObjectFocused(this, false, true);
                this.dragging = false;
                this.object.posX = this.button.x;
                this.object.posY = this.button.y;
                this.object.setWidth(this.button.width);
                this.object.setHeight(this.button.height);
                this.displaySetOrientationNotification();
                return;
            }
            if ((this.isGrabberPressed() || this.resizing) && !this.isDragged() && this.handler.isFocused(this)) {
                this.resizing = false;
                this.dragging = false;
                this.object.posX = this.button.x;
                this.object.posY = this.button.y;
                this.object.setWidth(this.button.width);
                this.object.setHeight(this.button.height);
                this.handler.setObjectFocused(this, false, true);
                this.displaySetOrientationNotification();
                return;
            }
        }
        super.render(mouseX, mouseY);
        if (this.object.delayAppearance) {
            this.handler.vanillaDelayAppearance.put(this.button.getId(), this.object.delayAppearanceSec);
        }
        else {
            this.handler.vanillaDelayAppearance.remove(this.button.getId());
        }
        if (!this.object.delayAppearanceEverytime) {
            this.handler.vanillaDelayAppearanceFirstTime.put(this.button.getId(), true);
        }
        else {
            this.handler.vanillaDelayAppearanceFirstTime.put(this.button.getId(), false);
        }
        if (this.object.fadeIn) {
            this.handler.vanillaFadeIn.put(this.button.getId(), this.object.fadeInSpeed);
        }
        else {
            this.handler.vanillaFadeIn.remove(this.button.getId());
        }
    }
    
    @Override
    public boolean isGrabberPressed() {
        return this.canBeModified() && super.isGrabberPressed();
    }
    
    public String getButtonId() {
        if (this.button.getCompatibilityId() != null) {
            return this.button.getCompatibilityId();
        }
        return "" + this.button.getId();
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        if (this.customizationContainer.isButtonHidden) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "hidebutton");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            l.add(s);
        }
        if (this.canBeModified()) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "movebutton");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("orientation", this.object.orientation);
            if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
                s.addEntry("orientation_element", this.object.orientationElementIdentifier);
            }
            s.addEntry("x", "" + this.object.posX);
            s.addEntry("y", "" + this.object.posY);
            if (this.object.advancedPosX != null) {
                s.addEntry("advanced_posx", this.object.advancedPosX);
            }
            if (this.object.advancedPosY != null) {
                s.addEntry("advanced_posy", this.object.advancedPosY);
            }
            l.add(s);
        }
        if (this.canBeModified() && (this.getWidth() != this.button.width || this.getHeight() != this.button.height || this.object.advancedHeight != null || this.object.advancedWidth != null)) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "resizebutton");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("width", "" + this.object.width);
            s.addEntry("height", "" + this.object.height);
            if (this.object.advancedWidth != null) {
                s.addEntry("advanced_width", this.object.advancedWidth);
            }
            if (this.object.advancedHeight != null) {
                s.addEntry("advanced_height", this.object.advancedHeight);
            }
            l.add(s);
        }
        if (this.customizationContainer.customButtonLabel != null && !this.customizationContainer.customButtonLabel.equals(this.button.label)) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "setbuttonlabel");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("value", this.customizationContainer.customButtonLabel);
            l.add(s);
        }
        if (this.customizationContainer.normalBackground != null || this.customizationContainer.hoverBackground != null) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "setbuttontexture");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            if (this.customizationContainer.normalBackground != null) {
                if (this.customizationContainer.normalBackground.startsWith("animation:")) {
                    final String aniName = this.customizationContainer.normalBackground.split("[:]", 2)[1];
                    s.addEntry("backgroundanimationnormal", aniName);
                }
                else {
                    s.addEntry("backgroundnormal", this.customizationContainer.normalBackground);
                }
            }
            if (this.customizationContainer.hoverBackground != null) {
                if (this.customizationContainer.hoverBackground.startsWith("animation:")) {
                    final String aniName = this.customizationContainer.hoverBackground.split("[:]", 2)[1];
                    s.addEntry("backgroundanimationhovered", aniName);
                }
                else {
                    s.addEntry("backgroundhovered", this.customizationContainer.hoverBackground);
                }
            }
            s.addEntry("restartbackgroundanimations", "" + this.customizationContainer.restartAnimationOnHover);
            s.addEntry("loopbackgroundanimations", "" + this.customizationContainer.loopAnimation);
            l.add(s);
        }
        if (this.customizationContainer.autoButtonClicks > 0) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "clickbutton");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("clicks", "" + this.customizationContainer.autoButtonClicks);
            l.add(s);
        }
        if (this.customizationContainer.hoverSound != null) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "addhoversound");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("path", this.customizationContainer.hoverSound);
            l.add(s);
        }
        if (this.customizationContainer.hoverLabel != null) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "sethoverlabel");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("label", this.customizationContainer.hoverLabel);
            l.add(s);
        }
        if (this.object.delayAppearance) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "hidebuttonfor");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("seconds", "" + this.object.delayAppearanceSec);
            s.addEntry("onlyfirsttime", "" + !this.object.delayAppearanceEverytime);
            if (this.object.fadeIn) {
                s.addEntry("fadein", "true");
                s.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
            }
            l.add(s);
        }
        if (this.customizationContainer.clickSound != null) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "setbuttonclicksound");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("path", this.customizationContainer.clickSound);
            l.add(s);
        }
        if (this.customizationContainer.buttonDescription != null) {
            final PropertiesSection s = new PropertiesSection("customization");
            s.addEntry("action", "setbuttondescription");
            s.addEntry("identifier", "%id=" + this.getButtonId() + "%");
            s.addEntry("description", this.customizationContainer.buttonDescription);
            l.add(s);
        }
        final PropertiesSection visReqs = new PropertiesSection("customization");
        visReqs.addEntry("action", "vanilla_button_visibility_requirements");
        visReqs.addEntry("identifier", "%id=" + this.getButtonId() + "%");
        this.addLoadingRequirementPropertiesTo(visReqs);
        if (visReqs.getEntries().size() > 2) {
            l.add(visReqs);
        }
        return l;
    }
    
    public void displaySetOrientationNotification() {
        if (FancyMenu.config.getOrDefault("showvanillamovewarning", (Object)true)) {
            final FMNotificationPopup p = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.element.vanilla.orientation_needed", new String[0]), "%n%"));
            PopupHandler.displayPopup((Popup)p);
        }
    }
    
    private boolean canBeModified() {
        return !this.object.orientation.equals("original");
    }
    
    @Override
    public void destroyObject() {
        if (FancyMenu.config.getOrDefault("editordeleteconfirmation", (Object)true)) {
            final FMNotificationPopup pop = new FMNotificationPopup(300, new Color(0, 0, 0, 0), 240, null, StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.element.vanilla.delete.confirm", new String[0]), "%n%"));
            PopupHandler.displayPopup((Popup)pop);
        }
        this.handler.hideVanillaButton(this);
    }
}
