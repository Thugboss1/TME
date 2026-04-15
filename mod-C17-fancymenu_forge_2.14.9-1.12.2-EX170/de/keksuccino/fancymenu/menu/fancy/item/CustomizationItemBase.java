// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import net.minecraft.client.gui.Gui;

public abstract class CustomizationItemBase extends Gui
{
    public String value;
    public String action;
    public int posX;
    public int posY;
    public String orientation;
    public String orientationElementIdentifier;
    public CustomizationItemBase orientationElement;
    public int width;
    public int height;
    public String advancedWidth;
    public String advancedHeight;
    public String advancedPosX;
    public String advancedPosY;
    public volatile boolean delayAppearance;
    public volatile boolean delayAppearanceEverytime;
    public volatile float delayAppearanceSec;
    public volatile boolean visible;
    public volatile boolean fadeIn;
    public volatile float fadeInSpeed;
    public volatile float opacity;
    public LoadingRequirementContainer loadingRequirementContainer;
    protected String actionId;
    
    public CustomizationItemBase(final PropertiesSection item) {
        this.posX = 0;
        this.posY = 0;
        this.orientation = "top-left";
        this.orientationElementIdentifier = null;
        this.orientationElement = null;
        this.width = -1;
        this.height = -1;
        this.delayAppearance = false;
        this.delayAppearanceEverytime = false;
        this.delayAppearanceSec = 1.0f;
        this.visible = true;
        this.fadeIn = false;
        this.fadeInSpeed = 1.0f;
        this.opacity = 1.0f;
        this.action = item.getEntryValue("action");
        this.actionId = item.getEntryValue("actionid");
        if (this.actionId == null) {
            this.actionId = MenuCustomization.generateRandomActionId();
        }
        final String fi = item.getEntryValue("fadein");
        if (fi != null && fi.equalsIgnoreCase("true")) {
            this.fadeIn = true;
        }
        final String fis = item.getEntryValue("fadeinspeed");
        if (fis != null && MathUtils.isFloat(fis)) {
            this.fadeInSpeed = Float.parseFloat(fis);
        }
        final String da = item.getEntryValue("delayappearance");
        if (da != null && da.equalsIgnoreCase("true")) {
            this.delayAppearance = true;
        }
        final String legacyDa = item.getEntryValue("hideforseconds");
        if (legacyDa != null) {
            this.delayAppearance = true;
        }
        final String dae = item.getEntryValue("delayappearanceeverytime");
        if (dae != null && dae.equalsIgnoreCase("true")) {
            this.delayAppearanceEverytime = true;
        }
        final String legacyDae = item.getEntryValue("delayonlyfirsttime");
        if (legacyDae != null && legacyDae.equalsIgnoreCase("false")) {
            this.delayAppearanceEverytime = true;
        }
        final String das = item.getEntryValue("delayappearanceseconds");
        if (das != null && MathUtils.isFloat(das)) {
            this.delayAppearanceSec = Float.parseFloat(das);
        }
        if (legacyDa != null && MathUtils.isFloat(legacyDa)) {
            this.delayAppearanceSec = Float.parseFloat(legacyDa);
        }
        String x = item.getEntryValue("x");
        String y = item.getEntryValue("y");
        if (x != null) {
            x = PlaceholderParser.replacePlaceholders(x);
            if (MathUtils.isInteger(x)) {
                this.posX = Integer.parseInt(x);
            }
        }
        if (y != null) {
            y = PlaceholderParser.replacePlaceholders(y);
            if (MathUtils.isInteger(y)) {
                this.posY = Integer.parseInt(y);
            }
        }
        final String o = item.getEntryValue("orientation");
        if (o != null) {
            this.orientation = o;
        }
        final String oe = item.getEntryValue("orientation_element");
        if (oe != null) {
            this.orientationElementIdentifier = oe;
        }
        String w = item.getEntryValue("width");
        if (w != null) {
            w = PlaceholderParser.replacePlaceholders(w);
            if (MathUtils.isInteger(w)) {
                this.width = Integer.parseInt(w);
            }
            if (this.width < 0) {
                this.width = 0;
            }
        }
        String h = item.getEntryValue("height");
        if (h != null) {
            h = PlaceholderParser.replacePlaceholders(h);
            if (MathUtils.isInteger(h)) {
                this.height = Integer.parseInt(h);
            }
            if (this.height < 0) {
                this.height = 0;
            }
        }
        this.advancedWidth = item.getEntryValue("advanced_width");
        this.advancedHeight = item.getEntryValue("advanced_height");
        this.advancedPosX = item.getEntryValue("advanced_posx");
        this.advancedPosY = item.getEntryValue("advanced_posy");
        this.loadingRequirementContainer = LoadingRequirementContainer.deserializeRequirementContainer(item);
    }
    
    public abstract void render(final GuiScreen p0) throws IOException;
    
    public int getPosX(final GuiScreen menu) {
        if (this.advancedPosX != null) {
            final String s = PlaceholderParser.replacePlaceholders(this.advancedPosX).replace(" ", "");
            if (MathUtils.isDouble(s)) {
                return (int)Double.parseDouble(s);
            }
        }
        final int w = menu.field_146294_l;
        int x = this.posX;
        if (this.orientation.equalsIgnoreCase("top-centered")) {
            x += w / 2;
        }
        if (this.orientation.equalsIgnoreCase("mid-centered")) {
            x += w / 2;
        }
        if (this.orientation.equalsIgnoreCase("bottom-centered")) {
            x += w / 2;
        }
        if (this.orientation.equalsIgnoreCase("top-right")) {
            x += w;
        }
        if (this.orientation.equalsIgnoreCase("mid-right")) {
            x += w;
        }
        if (this.orientation.equalsIgnoreCase("bottom-right")) {
            x += w;
        }
        if (this.orientation.equalsIgnoreCase("element") && this.orientationElement != null) {
            x += this.getOrientationElementPosX(menu);
        }
        return x;
    }
    
    public int getPosY(final GuiScreen menu) {
        if (this.advancedPosY != null) {
            final String s = PlaceholderParser.replacePlaceholders(this.advancedPosY).replace(" ", "");
            if (MathUtils.isDouble(s)) {
                return (int)Double.parseDouble(s);
            }
        }
        final int h = menu.field_146295_m;
        int y = this.posY;
        if (this.orientation.equalsIgnoreCase("mid-left")) {
            y += h / 2;
        }
        if (this.orientation.equalsIgnoreCase("bottom-left")) {
            y += h;
        }
        if (this.orientation.equalsIgnoreCase("mid-centered")) {
            y += h / 2;
        }
        if (this.orientation.equalsIgnoreCase("bottom-centered")) {
            y += h;
        }
        if (this.orientation.equalsIgnoreCase("top-right")) {}
        if (this.orientation.equalsIgnoreCase("mid-right")) {
            y += h / 2;
        }
        if (this.orientation.equalsIgnoreCase("bottom-right")) {
            y += h;
        }
        if (this.orientation.equalsIgnoreCase("element") && this.orientationElement != null) {
            y += this.getOrientationElementPosY(menu);
        }
        return y;
    }
    
    public int getOrientationElementPosX(final GuiScreen menu) {
        if (this.orientationElement != null) {
            if (!(this.orientationElement instanceof VanillaButtonCustomizationItem)) {
                return this.orientationElement.getPosX(menu);
            }
            final GuiButton w = ((VanillaButtonCustomizationItem)this.orientationElement).parent.getButton();
            if (w != null) {
                return w.field_146128_h;
            }
        }
        return 0;
    }
    
    public int getOrientationElementPosY(final GuiScreen menu) {
        if (this.orientationElement != null) {
            if (!(this.orientationElement instanceof VanillaButtonCustomizationItem)) {
                return this.orientationElement.getPosY(menu);
            }
            final GuiButton w = ((VanillaButtonCustomizationItem)this.orientationElement).parent.getButton();
            if (w != null) {
                return w.field_146129_i;
            }
        }
        return 0;
    }
    
    public boolean shouldRender() {
        return this.value != null && this.loadingRequirementsMet() && this.visible;
    }
    
    public String getActionId() {
        return this.actionId;
    }
    
    public void setActionId(final String id) {
        this.actionId = id;
    }
    
    protected static boolean isEditorActive() {
        return Minecraft.func_71410_x().field_71462_r instanceof LayoutEditorScreen;
    }
    
    protected boolean loadingRequirementsMet() {
        return isEditorActive() || this.loadingRequirementContainer.requirementsMet();
    }
    
    public int getWidth() {
        if (this.advancedWidth != null) {
            final String s = PlaceholderParser.replacePlaceholders(this.advancedWidth).replace(" ", "");
            if (MathUtils.isDouble(s)) {
                return (int)Double.parseDouble(s);
            }
        }
        return this.width;
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    public int getHeight() {
        if (this.advancedHeight != null) {
            final String s = PlaceholderParser.replacePlaceholders(this.advancedHeight).replace(" ", "");
            if (MathUtils.isDouble(s)) {
                return (int)Double.parseDouble(s);
            }
        }
        return this.height;
    }
    
    public void setHeight(final int height) {
        this.height = height;
    }
    
    public static String fixBackslashPath(final String path) {
        if (path != null) {
            return path.replace("\\", "/");
        }
        return null;
    }
    
    public enum Alignment
    {
        LEFT("left"), 
        RIGHT("right"), 
        CENTERED("centered");
        
        public final String key;
        
        private Alignment(final String key) {
            this.key = key;
        }
        
        public static Alignment getByName(final String name) {
            for (final Alignment a : values()) {
                if (a.key.equals(name)) {
                    return a;
                }
            }
            return null;
        }
    }
}
