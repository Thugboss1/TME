// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.client;

import net.minecraftforge.fml.common.Loader;
import slimeknights.tconstruct.library.smeltery.IFaucetDepth;
import knightminer.ceramics.library.IFaucetDepthFallback;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import knightminer.ceramics.blocks.BlockFaucet;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import knightminer.ceramics.tileentity.TileFaucet;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class FaucetRenderer extends TileEntitySpecialRenderer<TileFaucet>
{
    static IDepthGetter depth;
    
    public void render(@Nonnull final TileFaucet te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.isPouring || te.drained == null) {
            return;
        }
        final World world = te.func_145831_w();
        final BlockPos pos = te.func_174877_v();
        final BlockPos below = pos.func_177977_b();
        final IBlockState belowState = world.func_180495_p(below);
        final float yMin = -FaucetRenderer.depth.getDepth(world, below, belowState);
        if (te.direction == EnumFacing.UP) {
            RenderUtils.renderFluidCuboid(te.drained, te.func_174877_v(), x, y, z, 0.375, 0.0, 0.375, 0.625, 1.0, 0.625);
            if (yMin < 0.0f) {
                RenderUtils.renderFluidCuboid(te.drained, te.func_174877_v(), x, y, z, 0.375, yMin, 0.375, 0.625, 0.0, 0.625);
            }
        }
        else if (te.direction.func_176736_b() >= 0) {
            final IBlockState state = world.func_180495_p(pos);
            boolean connected = false;
            if (state.func_177230_c() instanceof BlockFaucet) {
                connected = (boolean)state.func_185899_b((IBlockAccess)world, pos).func_177229_b((IProperty)BlockFaucet.CONNECTED);
            }
            final float r = -90.0f * (2 + te.direction.func_176736_b());
            final float o = 0.5f;
            RenderUtils.pre(x, y, z);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder renderer = tessellator.func_178180_c();
            renderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final int color = te.drained.getFluid().getColor(te.drained);
            final int brightness = te.func_145831_w().func_175626_b(te.func_174877_v(), te.drained.getFluid().getLuminosity());
            final TextureAtlasSprite flowing = Minecraft.func_71410_x().func_147117_R().getTextureExtry(te.drained.getFluid().getFlowing(te.drained).toString());
            GlStateManager.func_179109_b(o, 0.0f, o);
            GlStateManager.func_179114_b(r, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(-o, 0.0f, -o);
            final double x2 = 0.375;
            final double x3 = 0.625;
            double y2 = 0.375;
            double y3 = 0.625;
            double z2 = connected ? -0.0625 : 0.0;
            double z3 = 0.375;
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.NORTH, color, brightness, true);
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.UP, color, brightness, true);
            y2 = 0.0;
            z2 = 0.375;
            z3 = 0.5;
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.NORTH, color, brightness, true);
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.EAST, color, brightness, true);
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.SOUTH, color, brightness, true);
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.WEST, color, brightness, true);
            RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.UP, color, brightness, true);
            if (yMin < 0.0f) {
                y2 = yMin;
                y3 = 0.0;
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.DOWN, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.NORTH, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.EAST, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.SOUTH, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.WEST, color, brightness, true);
            }
            else {
                RenderUtils.putTexturedQuad(renderer, flowing, x2, y2, z2, x3 - x2, y3 - y2, z3 - z2, EnumFacing.DOWN, color, brightness, true);
            }
            tessellator.func_78381_a();
            RenderUtils.post();
        }
    }
    
    static {
        if (Loader.isModLoaded("tconstruct")) {
            FaucetRenderer.depth = ((world, pos, state) -> {
                if (state.func_177230_c() instanceof IFaucetDepth) {
                    return ((IFaucetDepth)state.func_177230_c()).getFlowDepth(world, pos, state);
                }
                else {
                    return 0.9375f;
                }
            });
        }
        else {
            FaucetRenderer.depth = ((world, pos, state) -> {
                if (state.func_177230_c() instanceof IFaucetDepthFallback) {
                    return ((IFaucetDepthFallback)state.func_177230_c()).getFlowDepth(world, pos, state);
                }
                else {
                    return 0.9375f;
                }
            });
        }
    }
    
    interface IDepthGetter
    {
        float getDepth(final World p0, final BlockPos p1, final IBlockState p2);
    }
}
