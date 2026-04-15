// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TERemoteThermalMonitorRenderer extends TileEntitySpecialRenderer<TileEntityRemoteThermalMonitor>
{
    private static final ResourceLocation TEXTURE;
    
    public void render(final TileEntityRemoteThermalMonitor te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeRenderer.rotateBlock(te.getFacing(), te.getRotation());
        if (destroyStage > -1) {
            this.func_147499_a(TERemoteThermalMonitorRenderer.field_178460_a[destroyStage]);
            CubeRenderer.DESTROY.render(0.03125f);
        }
        else {
            this.func_147499_a(TERemoteThermalMonitorRenderer.TEXTURE);
            CubeRenderer.MODEL.render(0.03125f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(0.0f, -0.5f, 0.001f);
            final int status = te.getStatus();
            final int heat = te.getHeat();
            final int level = te.getHeatLevel();
            if (status > -2) {
                double rate = 1.0;
                if (status > -1) {
                    rate = Math.round((1.0 - Math.min(heat / (double)level, 1.0)) * 16.0) / 16.0;
                }
                final Tessellator tessellator = Tessellator.func_178181_a();
                final BufferBuilder bufferbuilder = tessellator.func_178180_c();
                bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                bufferbuilder.func_181662_b(rate, 0.0, 0.0).func_187315_a(rate * 0.25, 0.0).func_181675_d();
                bufferbuilder.func_181662_b(1.0, 0.0, 0.0).func_187315_a(0.25, 0.0).func_181675_d();
                bufferbuilder.func_181662_b(1.0, 0.75, 0.0).func_187315_a(0.25, 0.1875).func_181675_d();
                bufferbuilder.func_181662_b(rate, 0.75, 0.0).func_187315_a(rate * 0.25, 0.1875).func_181675_d();
                tessellator.func_78381_a();
            }
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(-0.5f, -0.125f, 0.0f);
            GlStateManager.func_179152_a(0.015625f, 0.015625f, 0.015625f);
            final String text = Integer.toString(level);
            this.func_147498_b().func_78276_b(text, -this.func_147498_b().func_78256_a(text) / 2, -this.func_147498_b().field_78288_b, 0);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/blocks/remote_thermal_monitor/all.png");
    }
}
