// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderCrusher extends TileEntitySpecialRenderer<TileEntityCrusher>
{
    public void render(final TileEntityCrusher te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.formed || te.isDummy() || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = te.func_174877_v();
        IBlockState state = this.func_178459_a().func_180495_p(blockPos);
        if (state.func_177230_c() != IEContent.blockMetalMultiblock) {
            return;
        }
        state = state.func_177230_c().func_176221_a(state, (IBlockAccess)this.func_178459_a(), blockPos);
        state = state.func_177226_a((IProperty)IEProperties.DYNAMICRENDER, (Comparable)true);
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        final boolean b = te.shouldRenderAsActive();
        final float angle = te.animation_barrelRotation + (b ? (18.0f * partialTicks) : 0.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179137_b(0.5, 1.5, 0.5);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        GlStateManager.func_179137_b(te.facing.func_82601_c() * 0.5, 0.0, te.facing.func_82599_e() * 0.5);
        GlStateManager.func_179114_b(angle, (float)(-te.facing.func_82599_e()), 0.0f, (float)te.facing.func_82601_c());
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - blockPos.func_177958_n(), -0.5 - blockPos.func_177956_o(), -0.5 - blockPos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), model, state, blockPos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179114_b(-angle, (float)(-te.facing.func_82599_e()), 0.0f, (float)te.facing.func_82601_c());
        GlStateManager.func_179109_b((float)(te.facing.func_82601_c() * -1), 0.0f, (float)(te.facing.func_82599_e() * -1));
        GlStateManager.func_179114_b(-angle, (float)(-te.facing.func_82599_e()), 0.0f, (float)te.facing.func_82601_c());
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - blockPos.func_177958_n(), -0.5 - blockPos.func_177956_o(), -0.5 - blockPos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), model, state, blockPos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179114_b(angle, (float)(-te.facing.func_82599_e()), 0.0f, (float)te.facing.func_82601_c());
        RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
    }
}
