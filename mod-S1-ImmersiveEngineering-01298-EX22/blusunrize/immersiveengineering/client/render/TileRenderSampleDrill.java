// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import com.google.common.collect.Lists;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderSampleDrill extends TileEntitySpecialRenderer<TileEntitySampleDrill>
{
    public void render(final TileEntitySampleDrill tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.isDummy() || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
        final BlockPos blockPos = tile.func_174877_v();
        final IBakedModel model = blockRenderer.func_184389_a(state);
        if (state.func_177230_c() != IEContent.blockMetalDevice1) {
            return;
        }
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)Lists.newArrayList((Object[])new String[] { "drill" }), true));
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        this.func_147499_a(TextureMap.field_110575_b);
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
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final int max = Config.IEConfig.Machines.coredrill_time;
        if (tile.process > 0 && tile.process < max) {
            GlStateManager.func_179114_b((tile.process + partialTicks) * 22.5f % 360.0f, 0.0f, 1.0f, 0.0f);
            float push = tile.process / (float)max;
            if (tile.process > max / 2) {
                push = 1.0f - push;
            }
            GlStateManager.func_179109_b(0.0f, -2.8f * push, 0.0f);
        }
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - blockPos.func_177958_n(), -0.5 - blockPos.func_177956_o(), -0.5 - blockPos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)tile.func_145831_w(), model, state, tile.func_174877_v(), worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
    }
}
