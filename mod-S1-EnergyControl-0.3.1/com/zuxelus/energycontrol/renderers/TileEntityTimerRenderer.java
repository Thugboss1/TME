// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityTimer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileEntityTimerRenderer extends TileEntitySpecialRenderer<TileEntityTimer>
{
    private static final ResourceLocation TEXTURE;
    private static final ResourceLocation TEXTURE_ACTIVE;
    
    public void render(final TileEntityTimer te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeSmallRenderer.rotateBlock(te.getFacing(), te.getRotation());
        if (destroyStage > -1) {
            this.func_147499_a(TileEntityTimerRenderer.field_178460_a[destroyStage]);
            CubeSmallRenderer.DESTROY.render(0.03125f);
        }
        else {
            this.func_147499_a(te.getIsWorking() ? TileEntityTimerRenderer.TEXTURE : TileEntityTimerRenderer.TEXTURE_ACTIVE);
            CubeSmallRenderer.MODEL.render(0.03125f);
            final String time = te.getTimeString();
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(-0.5f, -0.425f, -0.4376f);
            GlStateManager.func_179152_a(0.015625f, 0.015625f, 0.015625f);
            this.func_147498_b().func_78276_b(time, -this.func_147498_b().func_78256_a(time) / 2, -this.func_147498_b().field_78288_b, 0);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/blocks/timer/all.png");
        TEXTURE_ACTIVE = new ResourceLocation("energycontrol:textures/blocks/timer/active.png");
    }
}
