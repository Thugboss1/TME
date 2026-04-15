// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface Drawable
{
    @SideOnly(Side.CLIENT)
    void draw(final int p0, final int p1, final int p2, final int p3);
    
    @SideOnly(Side.CLIENT)
    default void drawStatic(final int x, final int y, final int w, final int h) {
        this.draw(x, y, w, h);
    }
    
    @SideOnly(Side.CLIENT)
    default void draw3D() {
        GlStateManager.func_179094_E();
        GlStateManager.func_179139_a(0.0625, 0.0625, 1.0);
        this.draw(-8, -8, 16, 16);
        GlStateManager.func_179121_F();
    }
}
