// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import de.keksuccino.konkrete.rendering.RenderUtils;
import java.io.IOException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.awt.Color;

public class ShapeCustomizationItem extends CustomizationItemBase
{
    public Shape shape;
    protected String colorString;
    protected Color color;
    
    public ShapeCustomizationItem(final PropertiesSection item) {
        super(item);
        this.colorString = "#ffffff";
        this.color = Color.WHITE;
        if (this.action.equals("addshape")) {
            final String sh = item.getEntryValue("shape");
            if (sh != null) {
                this.value = sh;
                this.shape = Shape.byName(sh);
            }
            final String c = item.getEntryValue("color");
            if (c != null) {
                this.setColor(c);
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (this.shouldRender() && this.shape != null) {
            int alpha = this.color.getAlpha();
            final int i = MathHelper.func_76123_f(this.opacity * 255.0f);
            if (i < alpha) {
                alpha = i;
            }
            final Color c = new Color(this.color.getRed(), this.color.getGreen(), this.color.getBlue(), alpha);
            if (this.shape == Shape.RECTANGLE) {
                func_73734_a(this.getPosX(menu), this.getPosY(menu), this.getPosX(menu) + this.getWidth(), this.getPosY(menu) + this.getHeight(), c.getRGB());
            }
        }
    }
    
    public void setColor(final String hex) {
        if (hex != null) {
            final Color c = RenderUtils.getColorFromHexString(hex);
            if (c != null) {
                this.color = c;
                this.colorString = hex;
                return;
            }
        }
        this.color = Color.WHITE;
        this.colorString = "#ffffff";
    }
    
    public String getColorString() {
        return this.colorString;
    }
    
    public Color getColor() {
        return this.color;
    }
    
    public enum Shape
    {
        RECTANGLE("rectangle");
        
        public String name;
        
        private Shape(final String name) {
            this.name = name;
        }
        
        public static Shape byName(String name) {
            name = name.toLowerCase();
            for (final Shape s : values()) {
                if (s.name.equals(name)) {
                    return s;
                }
            }
            return null;
        }
    }
}
