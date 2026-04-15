// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.client.style;

import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import net.minecraft.util.ResourceLocation;
import javax.vecmath.Vector4f;

public class ColoredTextureDisplayStyle extends TextureDisplayStyle
{
    public Vector4f color;
    
    public ColoredTextureDisplayStyle(final int color, final ResourceLocation location, final int u, final int v) {
        super(location, u, v);
        this.color = new Vector4f(ColorUtils.getRed(color) / 255.0f, ColorUtils.getGreen(color) / 255.0f, ColorUtils.getBlue(color) / 255.0f, ColorUtils.getAlpha(color) / 255.0f);
    }
    
    @Override
    protected void colorize() {
        GlStateManager.func_179131_c(this.color.x, this.color.y, this.color.z, this.color.w);
    }
}
