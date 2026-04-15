// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.button;

import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionRegistry;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.actions.ManageActionsScreen;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.ChooseFilePopup;
import java.io.File;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import de.keksuccino.fancymenu.menu.button.ButtonScriptEngine;
import java.util.List;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content.LayoutElement;

public class LayoutButton extends LayoutElement
{
    public MenuHandlerBase.ButtonCustomizationContainer customizationContainer;
    public String onlydisplayin;
    private AdvancedButton onlyOutgameBtn;
    private AdvancedButton onlySingleplayerBtn;
    private AdvancedButton onlyMultiplayerBtn;
    public List<ButtonScriptEngine.ActionContainer> actions;
    
    public LayoutButton(final MenuHandlerBase.ButtonCustomizationContainer customizationContainer, final int width, final int height, @Nonnull final String label, @Nullable final String onlydisplayin, final LayoutEditorScreen handler) {
        super(new LayoutButtonDummyCustomizationItem(customizationContainer, label, width, height, 0, 0), true, handler, false);
        this.onlydisplayin = null;
        this.actions = new ArrayList<ButtonScriptEngine.ActionContainer>();
        this.onlydisplayin = onlydisplayin;
        this.customizationContainer = customizationContainer;
        this.init();
        this.initOnlyDisplayInMenu();
    }
    
    @Override
    public void init() {
        this.stretchable = true;
        super.init();
        final AdvancedButton manageActionsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.editor.action.screens.manage_screen.manage", new String[0]), press -> {
            final List<ManageActionsScreen.ActionInstance> l = new ArrayList<ManageActionsScreen.ActionInstance>();
            for (final ButtonScriptEngine.ActionContainer c : this.actions) {
                final ButtonActionContainer bac = ButtonActionRegistry.getActionByName(c.action);
                if (bac != null) {
                    final ManageActionsScreen.ActionInstance i = new ManageActionsScreen.ActionInstance(bac, c.value);
                    l.add(i);
                }
            }
            final ManageActionsScreen s = new ManageActionsScreen(this.handler, l, call -> {
                if (call != null) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    this.actions.clear();
                    call.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final ManageActionsScreen.ActionInstance j = iterator2.next();
                        this.actions.add(new ButtonScriptEngine.ActionContainer(j.action.getAction(), j.value));
                    }
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        manageActionsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.elements.button.manage_actions.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(manageActionsButton);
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
                    if (!this.object.value.equals(call)) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    this.object.value = call;
                }
                return;
            });
            s.multilineMode = false;
            s.setText(StringUtils.convertFormatCodes(this.object.value, "§", "&"));
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        this.rightclickMenu.addContent(b2);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b3 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoverlabel", new String[0]), press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.button.hoverlabel", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (this.customizationContainer.hoverLabel == null || !this.customizationContainer.hoverLabel.equals(call)) {
                        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    }
                    this.customizationContainer.hoverLabel = call;
                }
                return;
            });
            s.multilineMode = false;
            if (this.customizationContainer.hoverLabel != null) {
                s.setText(StringUtils.convertFormatCodes(this.customizationContainer.hoverLabel, "§", "&"));
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        this.rightclickMenu.addContent(b3);
        final AdvancedButton b4 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoverlabel.reset", new String[0]), press -> {
            if (this.customizationContainer.hoverLabel != null) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.customizationContainer.hoverLabel = null;
            this.rightclickMenu.closeMenu();
        });
        this.rightclickMenu.addContent(b4);
        this.rightclickMenu.addSeparator();
        final AdvancedButton b5 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.hoversound", new String[0]), press -> {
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
        this.rightclickMenu.addContent(b5);
        final AdvancedButton b6 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.clicksound", new String[0]), press -> {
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
        this.rightclickMenu.addContent(b6);
        final AdvancedButton b7 = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.button.btndescription", new String[0]), press -> {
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
        b7.setDescription((String[])l.toArray(new String[0]));
        this.rightclickMenu.addContent(b7);
    }
    
    private void initOnlyDisplayInMenu() {
        final FMContextMenu onlyDisplayInMenu = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)onlyDisplayInMenu);
        String outgame = Locals.localize("helper.creator.items.custombutton.onlydisplayin.outgame", new String[0]);
        if (this.onlydisplayin != null && this.onlydisplayin.equals("outgame")) {
            outgame = "§a" + outgame;
        }
        onlyDisplayInMenu.addContent(this.onlyOutgameBtn = new AdvancedButton(0, 0, 0, 0, outgame, press -> {
            this.onlydisplayin = "outgame";
            press.field_146126_j = "§a" + Locals.localize("helper.creator.items.custombutton.onlydisplayin.outgame", new String[0]);
            this.onlySingleplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.singleplayer", new String[0]);
            this.onlyMultiplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.multiplayer", new String[0]);
        }));
        String sp = Locals.localize("helper.creator.items.custombutton.onlydisplayin.singleplayer", new String[0]);
        if (this.onlydisplayin != null && this.onlydisplayin.equals("singleplayer")) {
            sp = "§a" + sp;
        }
        onlyDisplayInMenu.addContent(this.onlySingleplayerBtn = new AdvancedButton(0, 0, 0, 0, sp, press -> {
            this.onlydisplayin = "singleplayer";
            press.field_146126_j = "§a" + Locals.localize("helper.creator.items.custombutton.onlydisplayin.singleplayer", new String[0]);
            this.onlyOutgameBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.outgame", new String[0]);
            this.onlyMultiplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.multiplayer", new String[0]);
        }));
        String mp = Locals.localize("helper.creator.items.custombutton.onlydisplayin.multiplayer", new String[0]);
        if (this.onlydisplayin != null && this.onlydisplayin.equals("multiplayer")) {
            mp = "§a" + mp;
        }
        onlyDisplayInMenu.addContent(this.onlyMultiplayerBtn = new AdvancedButton(0, 0, 0, 0, mp, press -> {
            this.onlydisplayin = "multiplayer";
            press.field_146126_j = "§a" + Locals.localize("helper.creator.items.custombutton.onlydisplayin.multiplayer", new String[0]);
            this.onlySingleplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.singleplayer", new String[0]);
            this.onlyOutgameBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.outgame", new String[0]);
        }));
        final AdvancedButton odiResetBtn = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.custombutton.onlydisplayin.reset", new String[0]), press -> {
            this.onlydisplayin = null;
            this.onlyMultiplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.multiplayer", new String[0]);
            this.onlySingleplayerBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.singleplayer", new String[0]);
            this.onlyOutgameBtn.field_146126_j = Locals.localize("helper.creator.items.custombutton.onlydisplayin.outgame", new String[0]);
        });
        onlyDisplayInMenu.addContent(odiResetBtn);
        final AdvancedButton b10 = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.custombutton.onlydisplayin", new String[0]), press -> {
            onlyDisplayInMenu.setParentButton((AdvancedButton)press);
            onlyDisplayInMenu.openMenuAt(0, press.field_146129_i);
        });
        this.rightclickMenu.addContent(b10);
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection s = new PropertiesSection("customization");
        s.addEntry("action", "addbutton");
        s.addEntry("actionid", this.object.getActionId());
        if (this.object.advancedPosX != null) {
            s.addEntry("advanced_posx", this.object.advancedPosX);
        }
        if (this.object.advancedPosY != null) {
            s.addEntry("advanced_posy", this.object.advancedPosY);
        }
        if (this.object.advancedWidth != null) {
            s.addEntry("advanced_width", this.object.advancedWidth);
        }
        if (this.object.advancedHeight != null) {
            s.addEntry("advanced_height", this.object.advancedHeight);
        }
        if (this.object.delayAppearance) {
            s.addEntry("delayappearance", "true");
            s.addEntry("delayappearanceeverytime", "" + this.object.delayAppearanceEverytime);
            s.addEntry("delayappearanceseconds", "" + this.object.delayAppearanceSec);
            if (this.object.fadeIn) {
                s.addEntry("fadein", "true");
                s.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
            }
        }
        if (this.stretchX) {
            s.addEntry("x", "0");
            s.addEntry("width", "%guiwidth%");
        }
        else {
            s.addEntry("x", "" + this.object.posX);
            s.addEntry("width", "" + this.object.getWidth());
        }
        if (this.stretchY) {
            s.addEntry("y", "0");
            s.addEntry("height", "%guiheight%");
        }
        else {
            s.addEntry("y", "" + this.object.posY);
            s.addEntry("height", "" + this.object.getHeight());
        }
        s.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            s.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        if (!this.actions.isEmpty()) {
            String buttonaction = "";
            for (final ButtonScriptEngine.ActionContainer c : this.actions) {
                String s2 = c.action;
                if (c.value != null) {
                    s2 = s2 + ";" + c.value;
                }
                buttonaction = buttonaction + s2 + "%btnaction_splitter_fm%";
            }
            s.addEntry("buttonaction", buttonaction);
        }
        if (this.customizationContainer.normalBackground != null || this.customizationContainer.hoverBackground != null) {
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
        }
        s.addEntry("restartbackgroundanimations", "" + this.customizationContainer.restartAnimationOnHover);
        s.addEntry("loopbackgroundanimations", "" + this.customizationContainer.loopAnimation);
        if (this.customizationContainer.hoverSound != null) {
            s.addEntry("hoversound", this.customizationContainer.hoverSound);
        }
        if (this.customizationContainer.hoverLabel != null) {
            s.addEntry("hoverlabel", this.customizationContainer.hoverLabel);
        }
        if (this.onlydisplayin != null) {
            s.addEntry("onlydisplayin", this.onlydisplayin);
        }
        if (this.customizationContainer.clickSound != null) {
            s.addEntry("clicksound", this.customizationContainer.clickSound);
        }
        if (this.customizationContainer.buttonDescription != null) {
            s.addEntry("description", this.customizationContainer.buttonDescription);
        }
        s.addEntry("label", this.object.value);
        this.addLoadingRequirementPropertiesTo(s);
        l.add(s);
        return l;
    }
}
