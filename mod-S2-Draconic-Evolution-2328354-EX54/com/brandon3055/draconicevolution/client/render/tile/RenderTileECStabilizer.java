// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.model.ModelLargeECStabilizer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyCoreStabilizer;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileECStabilizer extends TESRBase<TileEnergyCoreStabilizer>
{
    private static ModelLargeECStabilizer largeModel;
    
    public RenderTileECStabilizer() {
        RenderTileECStabilizer.largeModel = new ModelLargeECStabilizer();
    }
    
    public void render(final TileEnergyCoreStabilizer te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        GlStateManager.func_179084_k();
        this.setLighting(200.0f);
        EnumFacing facing;
        if (te.isCoreActive.value) {
            facing = te.coreDirection;
        }
        else {
            facing = EnumFacing.func_181076_a(EnumFacing.AxisDirection.POSITIVE, te.multiBlockAxis);
        }
        if (facing.func_176740_k() == EnumFacing.Axis.X || facing.func_176740_k() == EnumFacing.Axis.Y) {
            GlStateManager.func_179114_b(-90.0f, (float)(-facing.func_96559_d()), (float)facing.func_82601_c(), 0.0f);
        }
        else if (facing == EnumFacing.SOUTH) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        this.renderRing(te, partialTicks);
        this.resetLighting();
        GlStateManager.func_179121_F();
    }
    
    private void renderRing(final TileEnergyCoreStabilizer te, final float partialTicks) {
        if (!te.isValidMultiBlock.value) {
            return;
        }
        GlStateManager.func_179094_E();
        ResourceHelperDE.bindTexture("textures/blocks/particle_gen/stabilizer_large.png");
        GlStateManager.func_179114_b(te.rotation + (te.isCoreActive.value ? partialTicks : 0.0f), 0.0f, 0.0f, 1.0f);
        RenderTileECStabilizer.largeModel.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }
}
