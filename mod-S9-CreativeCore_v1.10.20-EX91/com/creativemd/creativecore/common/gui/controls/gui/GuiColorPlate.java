// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import net.minecraft.util.math.Vec3i;
import com.creativemd.creativecore.common.gui.client.style.TextureStretchDisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiColorPlate extends GuiControl
{
    private Color color;
    private DisplayStyle colorPlate;
    private DisplayStyle backgroundPlate;
    
    public GuiColorPlate(final String name, final int x, final int y, final int width, final int height, final Color color) {
        super(name, x, y, width, height);
        this.backgroundPlate = new TextureStretchDisplayStyle(GuiColorPlate.guiUtilsImage, 224, 240, 16, 16);
        this.marginWidth = 0;
        this.setColor(color);
    }
    
    public GuiColorPlate(final String name, final int x, final int y, final int width, final int height, final Vec3i color) {
        super(name, x, y, width, height);
        this.marginWidth = 0;
        this.backgroundPlate = new TextureStretchDisplayStyle(GuiColorPlate.guiUtilsImage, 224, 240, 16, 16);
        this.setColor(new Color(color.func_177958_n(), color.func_177956_o(), color.func_177952_p()));
    }
    
    public void setColor(final Vec3i color) {
        this.setColor(new Color((byte)color.func_177958_n(), (byte)color.func_177956_o(), (byte)color.func_177952_p()));
    }
    
    public void setColor(final Color color) {
        this.color = color;
        this.colorPlate = new ColoredDisplayStyle(color);
    }
    
    public Color getColor() {
        return this.color;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        this.backgroundPlate.renderStyle(helper, width, height);
        this.colorPlate.renderStyle(helper, width, height);
    }
    
    @Override
    public boolean hasBackground() {
        return false;
    }
}
