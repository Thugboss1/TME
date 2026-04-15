// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.BakedQuad;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.Arrays;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.World;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretGun;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderTurret extends TileEntitySpecialRenderer<TileEntityTurret>
{
    public void render(final TileEntityTurret tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.isDummy() || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = tile.func_174877_v();
        IBlockState state = this.func_178459_a().func_180495_p(blockPos);
        if (state.func_177230_c() != IEContent.blockMetalDevice1) {
            return;
        }
        state = state.func_177230_c().func_176221_a(state, (IBlockAccess)this.func_178459_a(), blockPos);
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        GlStateManager.func_179114_b(tile.rotationYaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(tile.rotationPitch, (float)tile.facing.func_82599_e(), 0.0f, (float)(-tile.facing.func_82601_c()));
        renderModelPart(blockRenderer, tessellator, worldRenderer, tile.func_145831_w(), state, model, tile.func_174877_v(), true, "gun");
        if (tile instanceof TileEntityTurretGun) {
            if (((TileEntityTurretGun)tile).cycleRender > 0) {
                float cycle = 0.0f;
                if (((TileEntityTurretGun)tile).cycleRender > 3) {
                    cycle = (5 - ((TileEntityTurretGun)tile).cycleRender) / 2.0f;
                }
                else {
                    cycle = ((TileEntityTurretGun)tile).cycleRender / 3.0f;
                }
                GlStateManager.func_179137_b(-tile.facing.func_82601_c() * cycle * 0.3125, 0.0, -tile.facing.func_82599_e() * cycle * 0.3125);
            }
            renderModelPart(blockRenderer, tessellator, worldRenderer, tile.func_145831_w(), state, model, tile.func_174877_v(), false, "action");
        }
        GlStateManager.func_179121_F();
    }
    
    public static void renderModelPart(final BlockRendererDispatcher blockRenderer, final Tessellator tessellator, final BufferBuilder worldRenderer, final World world, IBlockState state, final IBakedModel model, BlockPos pos, final boolean isFirst, final String... parts) {
        pos = pos.func_177984_a();
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)Arrays.asList(parts), true));
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5, 0.0, -0.5);
        final long randomLong = MathHelper.func_180186_a((Vec3i)pos);
        final int light = world.func_175626_b(pos, 0);
        final List<BakedQuad> quads = model.func_188616_a(state, (EnumFacing)null, randomLong);
        ClientUtils.renderModelTESRFancy(quads, worldRenderer, world, pos, !isFirst);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
    }
}
