// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.util.Iterator;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.math.MathUtils;
import java.io.IOException;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import de.keksuccino.fancymenu.menu.animation.AnimationHandler;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import de.keksuccino.konkrete.resources.TextureHandler;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.sound.SoundHandler;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import java.io.File;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.button.ButtonScriptEngine;
import java.util.List;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.item.items.IActionExecutorItem;

public class ButtonCustomizationItem extends CustomizationItemBase implements IActionExecutorItem
{
    public AdvancedButton button;
    private String hoverLabel;
    private String hoverSound;
    private boolean hover;
    private boolean onlyMultiplayer;
    private boolean onlySingleplayer;
    private boolean onlyOutgame;
    public String hoverLabelRaw;
    public String labelRaw;
    public String tooltip;
    public List<ButtonScriptEngine.ActionContainer> actions;
    
    public ButtonCustomizationItem(final PropertiesSection item) {
        super(item);
        this.hover = false;
        this.onlyMultiplayer = false;
        this.onlySingleplayer = false;
        this.onlyOutgame = false;
        this.actions = new ArrayList<ButtonScriptEngine.ActionContainer>();
        if (this.action != null && this.action.equalsIgnoreCase("addbutton")) {
            this.labelRaw = item.getEntryValue("label");
            if (this.labelRaw == null) {
                this.labelRaw = "";
            }
            final String buttonaction = item.getEntryValue("buttonaction");
            String actionvalue = item.getEntryValue("value");
            if (actionvalue == null) {
                actionvalue = "";
            }
            this.hoverSound = item.getEntryValue("hoversound");
            if (this.hoverSound != null) {
                this.hoverSound = this.hoverSound.replace("\\", "/");
                final File f = new File(MenuCustomization.getAbsoluteGameDirectoryPath(this.hoverSound));
                if (f.exists() && f.isFile() && f.getName().endsWith(".wav")) {
                    MenuCustomization.registerSound(this.hoverSound, this.hoverSound);
                }
                else {
                    this.hoverSound = null;
                }
            }
            this.hoverLabelRaw = item.getEntryValue("hoverlabel");
            final String onlyX = item.getEntryValue("onlydisplayin");
            if (onlyX != null) {
                if (onlyX.equalsIgnoreCase("outgame")) {
                    this.onlyOutgame = true;
                }
                if (onlyX.equalsIgnoreCase("multiplayer")) {
                    this.onlyMultiplayer = true;
                }
                if (onlyX.equalsIgnoreCase("singleplayer")) {
                    this.onlySingleplayer = true;
                }
            }
            if (buttonaction != null) {
                if (buttonaction.contains("%btnaction_splitter_fm%")) {
                    for (final String s : StringUtils.splitLines(buttonaction, "%btnaction_splitter_fm%")) {
                        if (s.length() > 0) {
                            String action = s;
                            String value = null;
                            if (s.contains(";")) {
                                action = s.split(";", 2)[0];
                                value = s.split(";", 2)[1];
                            }
                            this.actions.add(new ButtonScriptEngine.ActionContainer(action, value));
                        }
                    }
                }
                else {
                    this.actions.add(new ButtonScriptEngine.ActionContainer(buttonaction, actionvalue));
                }
            }
            this.button = new AdvancedButton(0, 0, this.getWidth(), this.getHeight(), "", true, press -> {
                for (final ButtonScriptEngine.ActionContainer c : this.actions) {
                    c.execute();
                }
            });
            final String click = item.getEntryValue("clicksound");
            if (click != null) {
                click.replace("\\", "/");
                File f2 = new File(click);
                if (!f2.exists() || !f2.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                    f2 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + click);
                }
                if (f2.exists() && f2.isFile() && f2.getPath().toLowerCase().endsWith(".wav")) {
                    SoundHandler.registerSound(f2.getPath(), f2.getPath());
                    this.button.setClickSound(f2.getPath());
                }
            }
            this.tooltip = item.getEntryValue("description");
            if (this.tooltip != null) {
                this.button.setDescription(StringUtils.splitLines(PlaceholderParser.replacePlaceholders(this.tooltip), "%n%"));
            }
            final String backNormal = CustomizationItemBase.fixBackslashPath(item.getEntryValue("backgroundnormal"));
            final String backHover = CustomizationItemBase.fixBackslashPath(item.getEntryValue("backgroundhovered"));
            final String loopBackAnimations = item.getEntryValue("loopbackgroundanimations");
            final String restartBackAnimationsOnHover = item.getEntryValue("restartbackgroundanimations");
            final String backAnimationNormal = item.getEntryValue("backgroundanimationnormal");
            final String backAnimationHover = item.getEntryValue("backgroundanimationhovered");
            if (this.button != null) {
                if (loopBackAnimations != null && loopBackAnimations.equalsIgnoreCase("false")) {
                    this.button.loopBackgroundAnimations = false;
                }
                if (restartBackAnimationsOnHover != null && restartBackAnimationsOnHover.equalsIgnoreCase("false")) {
                    this.button.restartBackgroundAnimationsOnHover = false;
                }
                if (backNormal != null) {
                    File f3 = new File(backNormal.replace("\\", "/"));
                    if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backNormal);
                    }
                    if (f3.isFile()) {
                        if (f3.getPath().toLowerCase().endsWith(".gif")) {
                            this.button.setBackgroundNormal((IAnimationRenderer)TextureHandler.getGifResource(f3.getPath()));
                        }
                        else if (f3.getPath().toLowerCase().endsWith(".jpg") || f3.getPath().toLowerCase().endsWith(".jpeg") || f3.getPath().toLowerCase().endsWith(".png")) {
                            final ExternalTextureResourceLocation back = TextureHandler.getResource(f3.getPath());
                            if (back != null) {
                                if (!back.isReady()) {
                                    back.loadTexture();
                                }
                                this.button.setBackgroundNormal(back.getResourceLocation());
                            }
                        }
                    }
                }
                else if (backAnimationNormal != null && AnimationHandler.animationExists(backAnimationNormal)) {
                    this.button.setBackgroundNormal(AnimationHandler.getAnimation(backAnimationNormal));
                }
                if (backHover != null) {
                    File f3 = new File(backHover.replace("\\", "/"));
                    if (!f3.exists() || !f3.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        f3 = new File(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + backHover);
                    }
                    if (f3.isFile()) {
                        if (f3.getPath().toLowerCase().endsWith(".gif")) {
                            this.button.setBackgroundHover((IAnimationRenderer)TextureHandler.getGifResource(f3.getPath()));
                        }
                        else if (f3.getPath().toLowerCase().endsWith(".jpg") || f3.getPath().toLowerCase().endsWith(".jpeg") || f3.getPath().toLowerCase().endsWith(".png")) {
                            final ExternalTextureResourceLocation back = TextureHandler.getResource(f3.getPath());
                            if (back != null) {
                                if (!back.isReady()) {
                                    back.loadTexture();
                                }
                                this.button.setBackgroundHover(back.getResourceLocation());
                            }
                        }
                    }
                }
                else if (backAnimationHover != null && AnimationHandler.animationExists(backAnimationHover)) {
                    this.button.setBackgroundHover(AnimationHandler.getAnimation(backAnimationHover));
                }
            }
            this.updateValues();
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (!this.shouldRender()) {
            return;
        }
        this.updateValues();
        if (this.onlyOutgame && Minecraft.func_71410_x().field_71441_e != null) {
            return;
        }
        if (this.onlyMultiplayer && (Minecraft.func_71410_x().field_71441_e == null || Minecraft.func_71410_x().func_71387_A())) {
            return;
        }
        if (this.onlySingleplayer && (Minecraft.func_71410_x().field_71441_e == null || !Minecraft.func_71410_x().func_71387_A())) {
            return;
        }
        this.button.alpha = this.opacity;
        final int x = this.getPosX(menu);
        final int y = this.getPosY(menu);
        this.button.field_146128_h = x;
        this.button.field_146129_i = y;
        if (this.button.func_146115_a() && this.button.field_146124_l) {
            if (this.hoverLabel != null) {
                this.button.field_146126_j = this.hoverLabel;
            }
            else {
                this.button.field_146126_j = this.value;
            }
            if (this.hoverSound != null && !this.hover) {
                this.hover = true;
                SoundHandler.resetSound(this.hoverSound);
                SoundHandler.playSound(this.hoverSound);
            }
        }
        else {
            this.button.field_146126_j = this.value;
            this.hover = false;
        }
        this.button.func_191745_a(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
    }
    
    protected void updateValues() {
        if (this.tooltip != null) {
            this.button.setDescription(StringUtils.splitLines(PlaceholderParser.replacePlaceholders(this.tooltip), "%n%"));
        }
        if (this.labelRaw != null) {
            if (!CustomizationItemBase.isEditorActive()) {
                this.value = PlaceholderParser.replacePlaceholders(this.labelRaw);
            }
            else {
                this.value = StringUtils.convertFormatCodes(this.labelRaw, "&", "§");
            }
        }
        if (this.hoverLabelRaw != null) {
            if (!CustomizationItemBase.isEditorActive()) {
                this.hoverLabel = PlaceholderParser.replacePlaceholders(this.hoverLabelRaw);
            }
            else {
                this.hoverLabel = StringUtils.convertFormatCodes(this.hoverLabelRaw, "&", "§");
            }
        }
    }
    
    @Override
    public boolean shouldRender() {
        return this.button != null && super.shouldRender();
    }
    
    public AdvancedButton getButton() {
        return this.button;
    }
    
    public Long getId() {
        int ori = 0;
        if (this.orientation.equalsIgnoreCase("original")) {
            ori = 1;
        }
        else if (this.orientation.equalsIgnoreCase("top-left")) {
            ori = 2;
        }
        else if (this.orientation.equalsIgnoreCase("mid-left")) {
            ori = 3;
        }
        else if (this.orientation.equalsIgnoreCase("bottom-left")) {
            ori = 4;
        }
        else if (this.orientation.equalsIgnoreCase("top-centered")) {
            ori = 5;
        }
        else if (this.orientation.equalsIgnoreCase("mid-centered")) {
            ori = 6;
        }
        else if (this.orientation.equalsIgnoreCase("bottom-centered")) {
            ori = 7;
        }
        else if (this.orientation.equalsIgnoreCase("top-right")) {
            ori = 8;
        }
        else if (this.orientation.equalsIgnoreCase("mid-right")) {
            ori = 9;
        }
        else if (this.orientation.equalsIgnoreCase("bottom-right")) {
            ori = 10;
        }
        final String idRaw = "00" + ori + "" + Math.abs(this.posX) + "" + Math.abs(this.posY) + "" + Math.abs(this.getWidth());
        long id = 0L;
        if (MathUtils.isLong(idRaw)) {
            id = Long.parseLong(idRaw);
        }
        return id;
    }
    
    @Override
    public List<ButtonScriptEngine.ActionContainer> getActionList() {
        return this.actions;
    }
}
