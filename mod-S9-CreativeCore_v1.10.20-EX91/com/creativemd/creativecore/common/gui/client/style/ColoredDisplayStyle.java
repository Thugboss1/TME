// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.client.style;

import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import org.lwjgl.util.Color;

public class ColoredDisplayStyle extends DisplayStyle
{
    public Color color;
    
    public ColoredDisplayStyle(final Color color) {
        this.color = color;
    }
    
    public ColoredDisplayStyle(final int r, final int g, final int b) {
        this(new Color(r, g, b));
    }
    
    public ColoredDisplayStyle(final int r, final int g, final int b, final int a) {
        this(new Color(r, g, b, a));
    }
    
    public ColoredDisplayStyle(final byte r, final byte g, final byte b) {
        this(new Color(r, g, b));
    }
    
    public ColoredDisplayStyle(final byte r, final byte g, final byte b, final byte a) {
        this(new Color(r, g, b, a));
    }
    
    public ColoredDisplayStyle(final int color) {
        this(ColorUtils.IntToRGB(color));
    }
    
    public ColoredDisplayStyle(final Vec3d color) {
        this(new Color((byte)color.field_72450_a, (byte)color.field_72448_b, (byte)color.field_72449_c));
    }
    
    public ColoredDisplayStyle(final Vec3i color) {
        this(new Color(color.func_177958_n(), color.func_177956_o(), color.func_177952_p()));
    }
    
    @Override
    public void renderStyle(final GuiRenderHelper helper, final int width, final int height) {
        helper.renderColorPlate(this.color, width, height);
    }
}
