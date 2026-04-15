// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.math.MathUtils;
import java.io.File;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.web.WebUtils;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.playerentity.PlayerEntityCustomizationItem;

public class LayoutPlayerEntity extends LayoutElement
{
    public String skinUrl;
    public String skinPath;
    public String capeUrl;
    public String capePath;
    public boolean isCLientPlayerName;
    
    public LayoutPlayerEntity(final PlayerEntityCustomizationItem parent, final LayoutEditorScreen handler) {
        super(parent, true, handler);
        this.isCLientPlayerName = false;
        this.setScale(parent.scale);
    }
    
    @Override
    public void init() {
        this.fadeable = false;
        this.supportsAdvancedSizing = false;
        super.init();
        this.rightclickMenu.setAutoclose(true);
        final AdvancedButton scaleB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.setscale", new String[0]), true, press -> {
            final FMTextInputPopup t = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.playerentity.setscale", new String[0]) + ":", CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        if (MathUtils.isInteger(call)) {
                            final int i = Integer.parseInt(call);
                            if (i != this.getObject().scale) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.getObject().scale = i;
                        }
                    }
                    else {
                        if (30 != this.getObject().scale) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getObject().scale = 30;
                    }
                }
                return;
            });
            t.setText("" + this.getObject().scale);
            PopupHandler.displayPopup((Popup)t);
        });
        scaleB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.setscale.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(scaleB);
        final FMContextMenu playernamePopup = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)playernamePopup);
        final AdvancedButton playernameB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.playername", new String[0]), true, press -> {
            playernamePopup.setParentButton((AdvancedButton)press);
            playernamePopup.openMenuAt(0, press.field_146129_i);
        });
        playernameB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.playername.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(playernameB);
        final AdvancedButton autoPlayernameB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.playername.auto", new String[0]), true, press -> {
            if (!this.isCLientPlayerName) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.isCLientPlayerName = true;
            this.getObject().playerName = "%playername%";
            this.reloadEntity();
            this.rightclickMenu.closeMenu();
        });
        autoPlayernameB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.playername.auto.btndesc", new String[0]), "%n%"));
        playernamePopup.addContent(autoPlayernameB);
        final AdvancedButton setPlayernameB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.playername.setname", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.playerentity.playername.setname", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        if (call != this.getObject().playerName || this.isCLientPlayerName) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.isCLientPlayerName = false;
                        this.getObject().playerName = call;
                        this.reloadEntity();
                    }
                    else {
                        if (this.getObject().playerName != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.isCLientPlayerName = false;
                        this.getObject().playerName = null;
                        this.reloadEntity();
                    }
                }
                return;
            });
            s.multilineMode = false;
            if (this.getObject().playerName != null) {
                s.setText(StringUtils.convertFormatCodes(this.getObject().playerName, "§", "&"));
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        setPlayernameB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.playername.setname.btndesc", new String[0]), "%n%"));
        playernamePopup.addContent(setPlayernameB);
        final FMContextMenu skinPopup = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)skinPopup);
        final AdvancedButton skinB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.skin", new String[0]), true, press -> {
            skinPopup.setParentButton((AdvancedButton)press);
            skinPopup.openMenuAt(0, press.field_146129_i);
        });
        skinB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.skin.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(skinB);
        final AdvancedButton localSkinB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.texture.local", new String[0]), true, press -> {
            final ChooseFilePopup t = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final File home = Minecraft.func_71410_x().field_71412_D;
                        call = call.replace("\\", "/");
                        File f = new File(call);
                        if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                            f = new File(Minecraft.func_71410_x().field_71412_D, call);
                        }
                        final String filename = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
                        if (f.exists() && f.isFile() && f.getName().endsWith(".png")) {
                            if (filename.equals(f.getName())) {
                                if (call.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                                    call = call.replace(home.getAbsolutePath().replace("\\", "/"), "");
                                    if (call.startsWith("\\") || call.startsWith("/")) {
                                        call = call.substring(1);
                                    }
                                }
                                if (this.skinPath == null || !this.skinPath.equals(call)) {
                                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                                }
                                this.skinUrl = null;
                                this.skinPath = call;
                                this.reloadEntity();
                            }
                            else {
                                LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.textures.invalidcharacters", new String[0]), "", "", "", "", "", "");
                            }
                        }
                        else {
                            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.items.playerentity.texture.invalidtexture.title", new String[0]), "", Locals.localize("helper.creator.items.playerentity.texture.invalidtexture.desc", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.skinPath != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.skinPath = null;
                        this.reloadEntity();
                    }
                }
                return;
            }, new String[] { "png" });
            if (this.skinPath != null) {
                t.setText(this.skinPath);
            }
            PopupHandler.displayPopup((Popup)t);
        });
        skinPopup.addContent(localSkinB);
        final AdvancedButton urlSkinB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.texture.url", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("helper.creator.items.playerentity.texture.url", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final String finalURL = null;
                        call = WebUtils.filterURL(call);
                        final String finalURL2 = PlaceholderParser.replacePlaceholders(call);
                        if (WebUtils.isValidUrl(finalURL2)) {
                            if (this.skinUrl != call) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.skinPath = null;
                            this.skinUrl = call;
                            this.reloadEntity();
                        }
                        else {
                            LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.web.invalidurl", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.skinUrl != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.skinUrl = null;
                        this.reloadEntity();
                    }
                }
                return;
            });
            s.multilineMode = false;
            if (this.skinUrl != null) {
                s.setText(this.skinUrl);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        skinPopup.addContent(urlSkinB);
        final FMContextMenu capePopup = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)capePopup);
        final AdvancedButton capeB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.cape", new String[0]), true, press -> {
            capePopup.setParentButton((AdvancedButton)press);
            capePopup.openMenuAt(0, press.field_146129_i);
        });
        capeB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.cape.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(capeB);
        final AdvancedButton localCapeB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.texture.local", new String[0]), true, press -> {
            final ChooseFilePopup t = new ChooseFilePopup(call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final File home = Minecraft.func_71410_x().field_71412_D;
                        call = call.replace("\\", "/");
                        File f = new File(call);
                        if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                            f = new File(Minecraft.func_71410_x().field_71412_D, call);
                        }
                        final String filename = CharacterFilter.getBasicFilenameCharacterFilter().filterForAllowedChars(f.getName());
                        if (f.exists() && f.isFile() && f.getName().endsWith(".png")) {
                            if (filename.equals(f.getName())) {
                                if (call.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                                    call = call.replace(home.getAbsolutePath().replace("\\", "/"), "");
                                    if (call.startsWith("\\") || call.startsWith("/")) {
                                        call = call.substring(1);
                                    }
                                }
                                if (this.capePath == null || !this.capePath.equals(call)) {
                                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                                }
                                this.capeUrl = null;
                                this.capePath = call;
                                this.reloadEntity();
                            }
                            else {
                                LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.textures.invalidcharacters", new String[0]), "", "", "", "", "", "");
                            }
                        }
                        else {
                            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.items.playerentity.texture.invalidtexture.title", new String[0]), "", Locals.localize("helper.creator.items.playerentity.texture.invalidtexture.desc", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.capePath != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.capePath = null;
                        this.reloadEntity();
                    }
                }
                return;
            }, new String[] { "png" });
            if (this.capePath != null) {
                t.setText(this.capePath);
            }
            PopupHandler.displayPopup((Popup)t);
        });
        capePopup.addContent(localCapeB);
        final AdvancedButton urlCapeB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.texture.url", new String[0]), true, press -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(Locals.localize("fancymenu.helper.editor.items.playerentity.cape.set.web", new String[0])), this.handler, null, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final String finalURL = null;
                        call = WebUtils.filterURL(call);
                        final String finalURL2 = PlaceholderParser.replacePlaceholders(call);
                        if (WebUtils.isValidUrl(finalURL2)) {
                            if (this.capeUrl != call) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.capePath = null;
                            this.capeUrl = call;
                            this.reloadEntity();
                        }
                        else {
                            LayoutEditorScreen.displayNotification(Locals.localize("helper.creator.web.invalidurl", new String[0]), "", "", "", "", "", "");
                        }
                    }
                    else {
                        if (this.capeUrl != null) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.capeUrl = null;
                        this.reloadEntity();
                    }
                }
                return;
            });
            s.multilineMode = false;
            if (this.capeUrl != null) {
                s.setText(this.capeUrl);
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        capePopup.addContent(urlCapeB);
        final FMContextMenu rotationPopup = new FMContextMenu();
        this.rightclickMenu.addChild((ContextMenu)rotationPopup);
        final AdvancedButton rotationB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.rotation", new String[0]), true, press -> {
            rotationPopup.setParentButton((AdvancedButton)press);
            rotationPopup.openMenuAt(0, press.field_146129_i);
        });
        rotationB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.rotation.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(rotationB);
        final AdvancedButton autoRotationB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.rotation.auto", new String[0]), true, press -> {
            if (!this.getObject().autoRotation) {
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            }
            this.getObject().autoRotation = true;
            this.rightclickMenu.closeMenu();
        });
        autoRotationB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.rotation.auto.btndesc", new String[0]), "%n%"));
        rotationPopup.addContent(autoRotationB);
        final AdvancedButton customRotationB = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.playerentity.rotation.custom", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new PlayerEntityRotationPopup(this.handler, this)));
        customRotationB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.rotation.custom.btndesc", new String[0]), "%n%"));
        rotationPopup.addContent(customRotationB);
        String slimLabel = Locals.localize("helper.creator.items.playerentity.slim.off", new String[0]);
        if (this.getEntity().isSlimSkin()) {
            slimLabel = Locals.localize("helper.creator.items.playerentity.slim.on", new String[0]);
        }
        final AdvancedButton slimB = new AdvancedButton(0, 0, 0, 16, slimLabel, true, press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (this.getEntity().isSlimSkin()) {
                this.getEntity().setSlimSkin(false);
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.slim.off", new String[0]);
            }
            else {
                this.getEntity().setSlimSkin(true);
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.slim.on", new String[0]);
            }
        });
        slimB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.slim.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(slimB);
        String crouchingLabel = Locals.localize("helper.creator.items.playerentity.crouching.off", new String[0]);
        if (this.getEntity().crouching) {
            crouchingLabel = Locals.localize("helper.creator.items.playerentity.crouching.on", new String[0]);
        }
        final AdvancedButton crouchingB = new AdvancedButton(0, 0, 0, 16, crouchingLabel, true, press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (this.getEntity().crouching) {
                this.getEntity().crouching = false;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.crouching.off", new String[0]);
            }
            else {
                this.getEntity().crouching = true;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.crouching.on", new String[0]);
            }
        });
        crouchingB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.crouching.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(crouchingB);
        String showNameLabel = Locals.localize("helper.creator.items.playerentity.showname.off", new String[0]);
        if (this.getEntity().showName) {
            showNameLabel = Locals.localize("helper.creator.items.playerentity.showname.on", new String[0]);
        }
        final AdvancedButton showNameB = new AdvancedButton(0, 0, 0, 16, showNameLabel, true, press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (this.getEntity().showName) {
                this.getEntity().showName = false;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.showname.off", new String[0]);
            }
            else {
                this.getEntity().showName = true;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.showname.on", new String[0]);
            }
        });
        showNameB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.showname.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(showNameB);
        String parrotLabel = Locals.localize("helper.creator.items.playerentity.parrot.off", new String[0]);
        if (this.getEntity().hasParrot) {
            parrotLabel = Locals.localize("helper.creator.items.playerentity.parrot.on", new String[0]);
        }
        final AdvancedButton parrotB = new AdvancedButton(0, 0, 0, 16, parrotLabel, true, press -> {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
            if (this.getEntity().hasParrot) {
                this.getEntity().hasParrot = false;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.parrot.off", new String[0]);
            }
            else {
                this.getEntity().hasParrot = true;
                press.field_146126_j = Locals.localize("helper.creator.items.playerentity.parrot.on", new String[0]);
            }
        });
        parrotB.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.playerentity.parrot.btndesc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(parrotB);
    }
    
    @Override
    protected void renderBorder(final int mouseX, final int mouseY) {
        func_73734_a(this.getEntityPosX(), this.getEntityPosY(), this.getEntityPosX() + this.object.width, this.getEntityPosY() + 1, Color.BLUE.getRGB());
        func_73734_a(this.getEntityPosX(), this.getEntityPosY() + this.object.height, this.getEntityPosX() + this.object.width + 1, this.getEntityPosY() + this.object.height + 1, Color.BLUE.getRGB());
        func_73734_a(this.getEntityPosX(), this.getEntityPosY(), this.getEntityPosX() + 1, this.getEntityPosY() + this.object.height, Color.BLUE.getRGB());
        func_73734_a(this.getEntityPosX() + this.object.width, this.getEntityPosY(), this.getEntityPosX() + this.object.width + 1, this.getEntityPosY() + this.object.height, Color.BLUE.getRGB());
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        RenderUtils.setScale(0.5f);
        font.func_78276_b(Locals.localize("helper.creator.items.border.orientation", new String[0]) + ": " + this.object.orientation, this.getEntityPosX() * 2, this.getEntityPosY() * 2 - 35, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.string.border.scale", new String[0]) + ": " + this.getObject().scale, this.getEntityPosX() * 2, this.getEntityPosY() * 2 - 26, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.posx", new String[0]) + ": " + this.getEntityPosX(), this.getEntityPosX() * 2, this.getEntityPosY() * 2 - 17, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.width", new String[0]) + ": " + this.object.width, this.getEntityPosX() * 2, this.getEntityPosY() * 2 - 8, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.posy", new String[0]) + ": " + this.getEntityPosY(), (this.getEntityPosX() + this.object.width) * 2 + 3, (this.getEntityPosY() + this.object.height) * 2 - 14, Color.WHITE.getRGB());
        font.func_78276_b(Locals.localize("helper.creator.items.border.height", new String[0]) + ": " + this.object.height, (this.getEntityPosX() + this.object.width) * 2 + 3, (this.getEntityPosY() + this.object.height) * 2 - 5, Color.WHITE.getRGB());
        RenderUtils.postScale();
    }
    
    @Override
    protected void renderHighlightBorder() {
        final Color c = new Color(0, 200, 255, 255);
        func_73734_a(this.getEntityPosX(), this.getEntityPosY(), this.getEntityPosX() + this.object.width, this.getEntityPosY() + 1, c.getRGB());
        func_73734_a(this.getEntityPosX(), this.getEntityPosY() + this.object.height, this.getEntityPosX() + this.object.width + 1, this.getEntityPosY() + this.object.height + 1, c.getRGB());
        func_73734_a(this.getEntityPosX(), this.getEntityPosY(), this.getEntityPosX() + 1, this.getEntityPosY() + this.object.height, c.getRGB());
        func_73734_a(this.getEntityPosX() + this.object.width, this.getEntityPosY(), this.getEntityPosX() + this.object.width + 1, this.getEntityPosY() + this.object.height, c.getRGB());
    }
    
    public void reloadEntity() {
        final PropertiesSection sec = this.getProperties().get(0);
        this.object = new PlayerEntityCustomizationItem(sec);
    }
    
    public PlayerEntityCustomizationItem.MenuPlayerEntity getEntity() {
        return this.getObject().entity;
    }
    
    private int getEntityPosX() {
        return (int)(this.getObject().getPosX(this.handler) - this.getObject().entity.field_70130_N * this.getObject().scale / 2.0f);
    }
    
    private int getEntityPosY() {
        return (int)(this.getObject().getPosY(this.handler) - this.getObject().entity.field_70131_O * this.getObject().scale);
    }
    
    public PlayerEntityCustomizationItem getObject() {
        return (PlayerEntityCustomizationItem)this.object;
    }
    
    @Override
    public boolean isGrabberPressed() {
        return false;
    }
    
    @Override
    public int getActiveResizeGrabber() {
        return -1;
    }
    
    @Override
    protected void setOrientation(final String pos) {
        super.setOrientation(pos);
        if (this.object.orientation.startsWith("top-")) {
            final CustomizationItemBase object = this.object;
            object.posY += this.object.height;
        }
        if (this.object.orientation.startsWith("bottom-")) {
            final CustomizationItemBase object2 = this.object;
            object2.posY += this.object.height;
        }
        if (this.object.orientation.startsWith("mid-")) {
            final CustomizationItemBase object3 = this.object;
            object3.posY += this.object.height;
        }
        if (this.object.orientation.endsWith("-left")) {
            final CustomizationItemBase object4 = this.object;
            object4.posX += this.object.width;
        }
        if (this.object.orientation.endsWith("-centered")) {
            final CustomizationItemBase object5 = this.object;
            object5.posX += this.object.width / 2;
        }
    }
    
    public void setScale(final int scale) {
        if (this.getObject().scale != scale) {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        }
        this.getObject().scale = scale;
        this.setWidth((int)(this.getObject().entity.field_70130_N * scale));
        this.setHeight((int)(this.getObject().entity.field_70131_O * scale));
    }
    
    @Override
    protected void updateHovered(final int mouseX, final int mouseY) {
        if (mouseX >= this.getEntityPosX() && mouseX <= this.getEntityPosX() + this.object.width && mouseY >= this.getEntityPosY() && mouseY <= this.getEntityPosY() + this.object.height) {
            this.hovered = true;
        }
        else {
            this.hovered = false;
        }
    }
    
    @Override
    public List<PropertiesSection> getProperties() {
        final List<PropertiesSection> l = new ArrayList<PropertiesSection>();
        final PropertiesSection p1 = new PropertiesSection("customization");
        p1.addEntry("actionid", this.object.getActionId());
        if (this.object.advancedPosX != null) {
            p1.addEntry("advanced_posx", this.object.advancedPosX);
        }
        if (this.object.advancedPosY != null) {
            p1.addEntry("advanced_posy", this.object.advancedPosY);
        }
        if (this.object.advancedWidth != null) {
            p1.addEntry("advanced_width", this.object.advancedWidth);
        }
        if (this.object.advancedHeight != null) {
            p1.addEntry("advanced_height", this.object.advancedHeight);
        }
        if (this.object.delayAppearance) {
            p1.addEntry("delayappearance", "true");
            p1.addEntry("delayappearanceeverytime", "" + this.object.delayAppearanceEverytime);
            p1.addEntry("delayappearanceseconds", "" + this.object.delayAppearanceSec);
            if (this.object.fadeIn) {
                p1.addEntry("fadein", "true");
                p1.addEntry("fadeinspeed", "" + this.object.fadeInSpeed);
            }
        }
        p1.addEntry("action", "addentity");
        p1.addEntry("x", "" + this.object.posX);
        p1.addEntry("y", "" + this.object.posY);
        p1.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            p1.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        p1.addEntry("scale", "" + this.getObject().scale);
        if (this.getObject().playerName != null) {
            if (this.isCLientPlayerName) {
                p1.addEntry("playername", "%playername%");
            }
            else {
                p1.addEntry("playername", this.getObject().playerName);
            }
        }
        if (this.skinPath != null) {
            p1.addEntry("skinpath", "" + this.skinPath);
        }
        if (this.skinUrl != null) {
            p1.addEntry("skinurl", "" + this.skinUrl);
        }
        if (this.capePath != null) {
            p1.addEntry("capepath", "" + this.capePath);
        }
        if (this.capeUrl != null) {
            p1.addEntry("capeurl", "" + this.capeUrl);
        }
        if (!this.getObject().autoRotation) {
            p1.addEntry("autorotation", "false");
            p1.addEntry("bodyrotationx", "" + this.getObject().bodyRotationX);
            p1.addEntry("bodyrotationy", "" + this.getObject().bodyRotationY);
            p1.addEntry("headrotationx", "" + this.getObject().headRotationX);
            p1.addEntry("headrotationy", "" + this.getObject().headRotationY);
        }
        p1.addEntry("slim", "" + this.getEntity().isSlimSkin());
        p1.addEntry("parrot", "" + this.getEntity().hasParrot);
        p1.addEntry("crouching", "" + this.getEntity().crouching);
        p1.addEntry("showname", "" + this.getEntity().showName);
        this.addLoadingRequirementPropertiesTo(p1);
        l.add(p1);
        return l;
    }
}
