// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWatermill;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderWatermill extends TileEntitySpecialRenderer<TileEntityWatermill>
{
    private static List<BakedQuad> quads;
    
    public void render(final TileEntityWatermill tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.isDummy() || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        if (TileRenderWatermill.quads == null) {
            final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
            IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
            if (state.func_177230_c() != IEContent.blockWoodenDevice1) {
                return;
            }
            state = state.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.NORTH);
            TileRenderWatermill.quads = blockRenderer.func_184389_a(state).func_188616_a(state, (EnumFacing)null, 0L);
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        final float dir = (tile.facing.func_185119_l() + 180.0f) % 180.0f;
        final float wheelRotation = 360.0f * (tile.rotation + ((!tile.canTurn || tile.rotation == 0.0f) ? 0.0f : partialTicks) * (float)tile.perTick);
        GlStateManager.func_179114_b(dir, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(wheelRotation, 0.0f, 0.0f, 1.0f);
        RenderHelper.func_74518_a();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5, -0.5, -0.5);
        ClientUtils.renderModelTESRFast(TileRenderWatermill.quads, worldRenderer, tile.func_145831_w(), tile.func_174877_v());
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
    }
    
    public static void reset() {
        TileRenderWatermill.quads = null;
    }
}
