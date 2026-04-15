// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TEThermalMonitorRenderer extends TileEntitySpecialRenderer<TileEntityThermalMonitor>
{
    private static final ResourceLocation TEXTURE0;
    private static final ResourceLocation TEXTURE1;
    private static final ResourceLocation TEXTURE2;
    
    public void render(final TileEntityThermalMonitor te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeSmallRenderer.rotateBlock(te.getFacing(), te.getRotation());
        if (destroyStage > -1) {
            this.func_147499_a(TEThermalMonitorRenderer.field_178460_a[destroyStage]);
            CubeSmallRenderer.DESTROY.render(0.03125f);
        }
        else {
            switch (te.getStatus()) {
                case 0: {
                    this.func_147499_a(TEThermalMonitorRenderer.TEXTURE1);
                    break;
                }
                case 1: {
                    this.func_147499_a(TEThermalMonitorRenderer.TEXTURE2);
                    break;
                }
                default: {
                    this.func_147499_a(TEThermalMonitorRenderer.TEXTURE0);
                    break;
                }
            }
            CubeSmallRenderer.MODEL.render(0.03125f);
            final int value = te.getHeatLevel();
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(-0.5f, -0.55f, -0.4376f);
            GlStateManager.func_179152_a(0.015625f, 0.015625f, 0.015625f);
            this.func_147498_b().func_78276_b(String.valueOf(value), -this.func_147498_b().func_78256_a(String.valueOf(value)) / 2, -this.func_147498_b().field_78288_b, 0);
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        TEXTURE0 = new ResourceLocation("energycontrol", "textures/blocks/thermal_monitor/all0.png");
        TEXTURE1 = new ResourceLocation("energycontrol", "textures/blocks/thermal_monitor/all1.png");
        TEXTURE2 = new ResourceLocation("energycontrol", "textures/blocks/thermal_monitor/all2.png");
    }
}
