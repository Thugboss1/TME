// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public abstract class WidgetClickMCButtonBase extends WidgetClickBase
{
    public static final ResourceLocation vanillaButtonTexture;
    public boolean visible;
    public boolean enabled;
    
    public WidgetClickMCButtonBase(final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
        this.visible = true;
        this.enabled = true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (!this.visible) {
            return;
        }
        manager.func_110577_a(WidgetClickMCButtonBase.vanillaButtonTexture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int hoverState = this.getHoverState(this.hover);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179112_b(770, 771);
        final int x = guiLeft + this.getX();
        final int y = guiTop + this.getY();
        final int h = this.getH();
        final int w2 = this.getW() / 2;
        final int v = 46 + hoverState * 20;
        final int u2 = 200 - w2;
        if (h == 20) {
            gui.func_73729_b(x, y, 0, v, w2, h);
            gui.func_73729_b(x + w2, y, u2, v, w2, h);
        }
        else if (h < 20) {
            final int h2 = h / 2;
            gui.func_73729_b(x, y, 0, v, w2, h2);
            gui.func_73729_b(x + w2, y, u2, v, w2, h2);
            final int v2 = v + 20 - (h - h2);
            gui.func_73729_b(x, y + h - h2, 0, v2, w2, h - h2);
            gui.func_73729_b(x + w2, y + h - h2, u2, v2, w2, h - h2);
        }
        else {
            gui.func_73729_b(x, y, 0, v, w2, 10);
            gui.func_73729_b(x + w2, y, u2, v, w2, 10);
            final int y2 = y + h - 10;
            for (int k = y + 10; k < y2; k += 10) {
                final int dk = Math.min(k + 10, y2) - k;
                gui.func_73729_b(x, k, 0, v + 5, w2, dk);
                gui.func_73729_b(x + w2, k, u2, v + 5, w2, dk);
            }
            gui.func_73729_b(x, y2, 0, v + 10, w2, 10);
            gui.func_73729_b(x + w2, y2, u2, v + 10, w2, 10);
        }
    }
    
    @SideOnly(Side.CLIENT)
    private int getHoverState(final boolean hover) {
        int i = 1;
        if (!this.enabled) {
            i = 0;
        }
        else if (this.mouseOver) {
            i = 2;
        }
        return i;
    }
    
    static {
        vanillaButtonTexture = new ResourceLocation("textures/gui/widgets.png");
    }
}
