// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCoresample;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderCoresample extends TileEntitySpecialRenderer<TileEntityCoresample>
{
    public void render(final TileEntityCoresample tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!tile.func_145831_w().func_175668_a(tile.func_174877_v(), false) || tile.coresample == null) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179140_f();
        GlStateManager.func_179137_b(x + 0.5, y + 0.54864, z + 0.52903);
        GlStateManager.func_179114_b((tile.facing == EnumFacing.NORTH) ? 180.0f : ((tile.facing == EnumFacing.WEST) ? -90.0f : ((tile.facing == EnumFacing.EAST) ? 90.0f : 0.0f)), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-45.0f, 1.0f, 0.0f, 0.0f);
        ClientUtils.mc().func_175599_af().func_181564_a(tile.coresample, ItemCameraTransforms.TransformType.FIXED);
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
}
