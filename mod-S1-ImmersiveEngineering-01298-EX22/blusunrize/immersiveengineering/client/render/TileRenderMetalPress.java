// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderHelper;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalPress;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderMetalPress extends TileEntitySpecialRenderer<TileEntityMetalPress>
{
    public void render(final TileEntityMetalPress te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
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
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        float piston = 0.0f;
        final float[] shift = new float[te.processQueue.size()];
        for (int i = 0; i < shift.length; ++i) {
            final TileEntityMultiblockMetal.MultiblockProcess process = te.processQueue.get(i);
            if (process != null) {
                final float transportTime = 0.4375f;
                final float pressTime = 0.03125f;
                final float fProcess = (process.processTick + (te.shouldRenderAsActive() ? partialTicks : 0.0f)) / process.maxTicks;
                if (fProcess < transportTime) {
                    shift[i] = fProcess / transportTime * 0.5f;
                }
                else if (fProcess < 1.0f - transportTime) {
                    shift[i] = 0.5f;
                }
                else {
                    shift[i] = 0.5f + (fProcess - (1.0f - transportTime)) / transportTime * 0.5f;
                }
                if (!te.mold.func_190926_b() && fProcess >= transportTime && fProcess < 1.0f - transportTime) {
                    if (fProcess < transportTime + pressTime) {
                        piston = (fProcess - transportTime) / pressTime;
                    }
                    else if (fProcess < 1.0f - transportTime - pressTime) {
                        piston = 1.0f;
                    }
                    else {
                        piston = 1.0f - (fProcess - (1.0f - transportTime - pressTime)) / pressTime;
                    }
                }
            }
        }
        GlStateManager.func_179109_b(0.0f, -piston * 0.6875f, 0.0f);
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
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - blockPos.func_177958_n(), -0.5 - blockPos.func_177956_o(), -0.5 - blockPos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), model, state, blockPos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b((te.facing == EnumFacing.SOUTH) ? 180.0f : ((te.facing == EnumFacing.WEST) ? 90.0f : ((te.facing == EnumFacing.EAST) ? -90.0f : 0.0f)), 0.0f, 1.0f, 0.0f);
        if (!te.mold.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 0.34, 0.0);
            GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
            final float scale = 0.75f;
            GlStateManager.func_179152_a(scale, scale, 1.0f);
            ClientUtils.mc().func_175599_af().func_181564_a(te.mold, ItemCameraTransforms.TransformType.FIXED);
            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179109_b(0.0f, piston * 0.6875f, 0.0f);
        GlStateManager.func_179137_b(0.0, -0.35, 1.25);
        for (int i = 0; i < shift.length; ++i) {
            final TileEntityMultiblockMetal.MultiblockProcess process = te.processQueue.get(i);
            if (process != null) {
                if (process instanceof TileEntityMultiblockMetal.MultiblockProcessInWorld) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b(0.0, 0.0, -2.5 * shift[i]);
                    if (piston > 0.92) {
                        GlStateManager.func_179137_b(0.0, 0.92 - piston, 0.0);
                    }
                    final List<ItemStack> displays = ((TileEntityMultiblockMetal.MultiblockProcessInWorld)process).getDisplayItem();
                    if (!displays.isEmpty()) {
                        GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                        final float scale2 = 0.625f;
                        GlStateManager.func_179152_a(scale2, scale2, 1.0f);
                        ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)displays.get(0), ItemCameraTransforms.TransformType.FIXED);
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
        GlStateManager.func_179121_F();
    }
}
