// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.Screen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanelExtender;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TEAdvancedInfoPanelExtenderRenderer extends TileEntitySpecialRenderer<TileEntityAdvancedInfoPanelExtender>
{
    private static final ResourceLocation TEXTURE;
    
    public void render(final TileEntityAdvancedInfoPanelExtender te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeRenderer.rotateBlock(te.getFacing(), te.getRotation());
        final int color = te.getColored() ? te.getColorBackground() : -12171706;
        if (destroyStage > -1) {
            this.func_147499_a(TEAdvancedInfoPanelExtenderRenderer.field_178460_a[destroyStage]);
        }
        else {
            this.func_147499_a(TEAdvancedInfoPanelExtenderRenderer.TEXTURE);
        }
        final int textureId = te.findTexture();
        byte thickness = te.getThickness();
        if (thickness < 1 || thickness > 16) {
            thickness = 16;
        }
        final int rotateHor = te.getRotateHor() / 7;
        final int rotateVert = te.getRotateVert() / 7;
        if (thickness == 16 && rotateHor == 0 && rotateVert == 0) {
            if (destroyStage > -1) {
                CubeRenderer.DESTROY.render(0.03125f);
            }
            else {
                CubeRenderer.MODEL.render(0.03125f);
                this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
                TileEntityInfoPanelRenderer.drawFace(te.findTexture(), color, te.getPowered());
            }
        }
        else {
            final Screen screen = te.getScreen();
            if (screen != null) {
                final RotationOffset offset = new RotationOffset(thickness * 2, rotateHor, rotateVert).addOffset(screen, te.func_174877_v(), te.getFacing(), te.getRotation());
                if (destroyStage > -1) {
                    new CubeRenderer(0.0f, 0.0f, 0.0f, 32, 32, 32, 32.0f, 32.0f, 0, 0, offset, false).render(0.03125f);
                }
                else {
                    CubeRenderer.getModel(offset).render(0.03125f);
                    this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
                    CubeRenderer.getFaceModel(offset, textureId).render(0.03125f, color);
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/blocks/info_panel/extender_advanced_all.png");
    }
}
