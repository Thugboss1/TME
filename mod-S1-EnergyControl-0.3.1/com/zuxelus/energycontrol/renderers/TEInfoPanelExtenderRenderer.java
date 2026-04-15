// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.renderers;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.GlStateManager;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanelExtender;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanelExtender;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TEInfoPanelExtenderRenderer extends TileEntitySpecialRenderer<TileEntityInfoPanelExtender>
{
    private static final ResourceLocation TEXTURE;
    
    public void render(final TileEntityInfoPanelExtender te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te instanceof TileEntityHoloPanelExtender) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        CubeRenderer.rotateBlock(te.getFacing(), te.getRotation());
        final int color = te.getColored() ? te.getColorBackground() : -16724992;
        if (destroyStage > -1) {
            this.func_147499_a(TEInfoPanelExtenderRenderer.field_178460_a[destroyStage]);
            CubeRenderer.DESTROY.render(0.03125f);
        }
        else {
            this.func_147499_a(TEInfoPanelExtenderRenderer.TEXTURE);
            CubeRenderer.MODEL.render(0.03125f);
            this.func_147499_a(TileEntityInfoPanelRenderer.SCREEN);
            TileEntityInfoPanelRenderer.drawFace(te.findTexture(), color, te.getPowered());
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/blocks/info_panel/extender_all.png");
    }
}
