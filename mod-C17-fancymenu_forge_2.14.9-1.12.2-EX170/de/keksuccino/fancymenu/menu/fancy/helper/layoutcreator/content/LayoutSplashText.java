// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.rendering.RenderUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import java.io.File;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.List;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.item.SplashTextCustomizationItem;

public class LayoutSplashText extends LayoutElement
{
    public LayoutSplashText(final SplashTextCustomizationItem parent, final LayoutEditorScreen handler) {
        super(parent, true, handler);
    }
    
    @Override
    public void init() {
        super.init();
        final AdvancedButton scaleButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.string.setscale", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.string.setscale", new String[0]) + ":", CharacterFilter.getDoubleCharacterFiler(), 240, this::setScaleCallback);
            p.setText("" + this.getObject().scale);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(scaleButton);
        final AdvancedButton rotationButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("helper.creator.items.splash.rotation", new String[0]), true, press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.splash.rotation", new String[0]) + ":", CharacterFilter.getDoubleCharacterFiler(), 240, call -> {
                if (call != null && MathUtils.isFloat(call)) {
                    this.getObject().rotation = Float.parseFloat(call);
                }
                return;
            });
            p.setText("" + this.getObject().rotation);
            PopupHandler.displayPopup((Popup)p);
        });
        this.rightclickMenu.addContent(rotationButton);
        final AdvancedButton colorButton = new AdvancedButton(0, 0, 0, 16, Locals.localize("helper.creator.items.splash.basecolor", new String[0]), true, press -> {
            final FMTextInputPopup t = new FMTextInputPopup(new Color(0, 0, 0, 0), "§l" + Locals.localize("helper.creator.items.splash.basecolor", new String[0]) + ":", null, 240, call -> {
                if (call != null) {
                    if (!call.equals("")) {
                        final Color c = RenderUtils.getColorFromHexString(call);
                        if (c != null) {
                            if (!this.getObject().basecolorString.equalsIgnoreCase(call)) {
                                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                            }
                            this.getObject().basecolor = c;
                            this.getObject().basecolorString = call;
                        }
                    }
                    else {
                        if (!this.getObject().basecolorString.equalsIgnoreCase("#ffff00")) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        this.getObject().basecolorString = "#ffff00";
                        this.getObject().basecolor = new Color(255, 255, 0);
                    }
                }
                return;
            });
            t.setText(this.getObject().basecolorString);
            PopupHandler.displayPopup((Popup)t);
        });
        this.rightclickMenu.addContent(colorButton);
        String shadowLabel = Locals.localize("helper.creator.items.string.setshadow", new String[0]);
        if (this.getObject().shadow) {
            shadowLabel = Locals.localize("helper.creator.items.string.setnoshadow", new String[0]);
        }
        final AdvancedButton shadowButton = new AdvancedButton(0, 0, 0, 0, shadowLabel, true, press -> {
            if (this.getObject().shadow) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.string.setshadow", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().shadow = false;
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.string.setnoshadow", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().shadow = true;
            }
        });
        this.rightclickMenu.addContent(shadowButton);
        String bounceLabel = Locals.localize("helper.creator.items.splash.bounce.off", new String[0]);
        if (this.getObject().bounce) {
            bounceLabel = Locals.localize("helper.creator.items.splash.bounce.on", new String[0]);
        }
        final AdvancedButton bounceButton = new AdvancedButton(0, 0, 0, 0, bounceLabel, true, press -> {
            if (this.getObject().bounce) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.splash.bounce.off", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().bounce = false;
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.splash.bounce.on", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().bounce = true;
            }
        });
        this.rightclickMenu.addContent(bounceButton);
        String refreshLabel = Locals.localize("helper.creator.items.splash.refresh.off", new String[0]);
        if (this.getObject().refreshOnMenuReload) {
            refreshLabel = Locals.localize("helper.creator.items.splash.refresh.on", new String[0]);
        }
        final AdvancedButton refreshButton = new AdvancedButton(0, 0, 0, 0, refreshLabel, true, press -> {
            if (this.getObject().refreshOnMenuReload) {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.splash.refresh.off", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().refreshOnMenuReload = false;
            }
            else {
                ((AdvancedButton)press).field_146126_j = Locals.localize("helper.creator.items.splash.refresh.on", new String[0]);
                this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                this.getObject().refreshOnMenuReload = true;
            }
        });
        refreshButton.setDescription(StringUtils.splitLines(Locals.localize("helper.creator.items.splash.refresh.desc", new String[0]), "%n%"));
        if (this.getObject().text == null) {
            this.rightclickMenu.addContent(refreshButton);
        }
    }
    
    protected float getScale() {
        return this.getObject().scale;
    }
    
    private SplashTextCustomizationItem getObject() {
        return (SplashTextCustomizationItem)this.object;
    }
    
    @Override
    public boolean isGrabberPressed() {
        return false;
    }
    
    @Override
    public int getActiveResizeGrabber() {
        return -1;
    }
    
    public void setScale(final float scale) {
        if (this.getObject().scale != scale) {
            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        }
        this.getObject().scale = scale;
        this.setWidth((int)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.object.value) * scale));
        this.setHeight((int)(7.0f * scale));
    }
    
    private void setScaleCallback(final String scale) {
        if (scale == null) {
            return;
        }
        if (MathUtils.isFloat(scale)) {
            this.setScale(Float.valueOf(scale));
        }
        else {
            LayoutEditorScreen.displayNotification("§c§l" + Locals.localize("helper.creator.items.string.scale.invalidvalue.title", new String[0]), "", Locals.localize("helper.creator.items.string.scale.invalidvalue.desc", new String[0]), "", "", "", "", "");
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
        p1.addEntry("action", "addsplash");
        if (this.getObject().text != null) {
            p1.addEntry("text", this.getObject().text);
        }
        if (this.getObject().splashfile != null) {
            final File home = Minecraft.func_71410_x().field_71412_D;
            String path = this.getObject().splashfile.getAbsolutePath().replace("\\", "/");
            if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
                if (path.startsWith("\\") || path.startsWith("/")) {
                    path = path.substring(1);
                }
            }
            p1.addEntry("splashfilepath", path);
        }
        p1.addEntry("x", "" + this.object.posX);
        p1.addEntry("y", "" + this.object.posY);
        p1.addEntry("orientation", this.object.orientation);
        if (this.object.orientation.equals("element") && this.object.orientationElementIdentifier != null) {
            p1.addEntry("orientation_element", this.object.orientationElementIdentifier);
        }
        p1.addEntry("scale", "" + this.getObject().scale);
        p1.addEntry("shadow", "" + this.getObject().shadow);
        p1.addEntry("rotation", "" + this.getObject().rotation);
        p1.addEntry("basecolor", this.getObject().basecolorString);
        p1.addEntry("refresh", "" + this.getObject().refreshOnMenuReload);
        p1.addEntry("bouncing", "" + this.getObject().bounce);
        p1.addEntry("vanilla-like", "" + this.getObject().vanillaLike);
        this.addLoadingRequirementPropertiesTo(p1);
        l.add(p1);
        return l;
    }
    
    @Override
    protected void renderBorder(final int mouseX, final int mouseY) {
        func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.width, this.object.getPosY(this.handler) + 1, Color.BLUE.getRGB());
        func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler) + this.object.height - 1, this.object.getPosX(this.handler) + this.object.width, this.object.getPosY(this.handler) + this.object.height, Color.BLUE.getRGB());
        func_73734_a(this.object.getPosX(this.handler), this.object.getPosY(this.handler), this.object.getPosX(this.handler) + 1, this.object.getPosY(this.handler) + this.object.height, Color.BLUE.getRGB());
        func_73734_a(this.object.getPosX(this.handler) + this.object.width - 1, this.object.getPosY(this.handler), this.object.getPosX(this.handler) + this.object.width, this.object.getPosY(this.handler) + this.object.height, Color.BLUE.getRGB());
        RenderUtils.setScale(0.5f);
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.orientation", new String[0]) + ": " + this.object.orientation, this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 26, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.posx", new String[0]) + ": " + this.object.getPosX(this.handler), this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 17, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.width", new String[0]) + ": " + this.object.width, this.object.getPosX(this.handler) * 2, this.object.getPosY(this.handler) * 2 - 8, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.posy", new String[0]) + ": " + this.object.getPosY(this.handler), (this.object.getPosX(this.handler) + this.object.width) * 2 + 3, (this.object.getPosY(this.handler) + this.object.height) * 2 - 14, Color.WHITE.getRGB());
        this.func_73731_b(Minecraft.func_71410_x().field_71466_p, Locals.localize("helper.creator.items.border.height", new String[0]) + ": " + this.object.height, (this.object.getPosX(this.handler) + this.object.width) * 2 + 3, (this.object.getPosY(this.handler) + this.object.height) * 2 - 5, Color.WHITE.getRGB());
        RenderUtils.postScale();
    }
}
