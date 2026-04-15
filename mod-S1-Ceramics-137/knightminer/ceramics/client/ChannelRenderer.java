// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import knightminer.ceramics.blocks.BlockChannel;
import knightminer.ceramics.blocks.BlockBarrel;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import knightminer.ceramics.tileentity.TileChannel;
import net.minecraftforge.client.model.animation.FastTESR;

public class ChannelRenderer extends FastTESR<TileChannel>
{
    private static Minecraft mc;
    
    public void renderTileEntityFast(@Nonnull final TileChannel te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder renderer) {
        final FluidStack fluidStack = te.getTank().getFluid();
        if (fluidStack == null) {
            return;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (fluid == null) {
            return;
        }
        final World world = te.func_145831_w();
        final BlockPos pos = te.func_174877_v();
        renderer.func_178969_c(x, y, z);
        final int color = fluid.getColor(fluidStack);
        final int brightness = te.func_145831_w().func_175626_b(te.func_174877_v(), fluid.getLuminosity());
        final TextureMap map = ChannelRenderer.mc.func_147117_R();
        final TextureAtlasSprite still = map.getTextureExtry(fluid.getStill(fluidStack).toString());
        final TextureAtlasSprite flowing = map.getTextureExtry(fluid.getFlowing(fluidStack).toString());
        double x2 = 0.0;
        double z2 = 0.0;
        double x3 = 0.0;
        double z3 = 0.0;
        double barrelOffset = 0.0;
        EnumFacing rotation = null;
        EnumFacing oneOutput = null;
        int outputs = 0;
        for (final EnumFacing side : EnumFacing.field_176754_o) {
            final TileChannel.ChannelConnection connection = te.getConnection(side);
            if (TileChannel.ChannelConnection.canFlow(connection)) {
                if (te.isFlowing(side)) {
                    final BlockPos offsetPos = pos.func_177972_a(side);
                    if (connection == TileChannel.ChannelConnection.OUT && world.func_180495_p(offsetPos).func_177230_c() instanceof BlockBarrel) {
                        barrelOffset = 0.0625;
                    }
                    else {
                        barrelOffset = 0.0;
                    }
                    switch (side) {
                        case NORTH: {
                            x2 = 0.375;
                            z2 = 0.0 - barrelOffset;
                            x3 = 0.625;
                            z3 = 0.375;
                            break;
                        }
                        case SOUTH: {
                            x2 = 0.375;
                            z2 = 0.625;
                            x3 = 0.625;
                            z3 = 1.0 + barrelOffset;
                            break;
                        }
                        case WEST: {
                            x2 = 0.0 - barrelOffset;
                            z2 = 0.375;
                            x3 = 0.375;
                            z3 = 0.625;
                            break;
                        }
                        case EAST: {
                            x2 = 0.625;
                            z2 = 0.375;
                            x3 = 1.0 + barrelOffset;
                            z3 = 0.625;
                            break;
                        }
                    }
                    if (!(world.func_180495_p(offsetPos).func_177230_c() instanceof BlockChannel)) {
                        RenderUtils.putTexturedQuad(renderer, flowing, x2, 0.375, z2, x3 - x2, 0.09375, z3 - z2, side, color, brightness, true);
                    }
                    if (connection == TileChannel.ChannelConnection.IN) {
                        rotation = side;
                    }
                    else {
                        rotation = side.func_176734_d();
                        ++outputs;
                        oneOutput = rotation;
                    }
                    RenderUtils.putRotatedQuad(renderer, flowing, x2, 0.46875, z2, x3 - x2, z3 - z2, rotation, color, brightness, true);
                }
                else {
                    RenderUtils.putTexturedQuad(renderer, flowing, 0.375, 0.375, 0.375, 0.25, 0.09375, 0.25, side, color, brightness, true);
                }
            }
        }
        if (outputs == 1) {
            RenderUtils.putRotatedQuad(renderer, flowing, 0.375, 0.46875, 0.375, 0.25, 0.25, oneOutput, color, brightness, true);
        }
        else {
            RenderUtils.putTexturedQuad(renderer, still, 0.375, 0.46875, 0.375, 0.25, 0.0, 0.25, EnumFacing.UP, color, brightness, false);
        }
        if (te.isConnectedDown()) {
            final double xz1 = 0.375;
            final double wd = 0.25;
            double y2;
            double h;
            if (te.isFlowingDown()) {
                final BlockPos below = pos.func_177977_b();
                final IBlockState state = world.func_180495_p(below);
                final float yMin = -FaucetRenderer.depth.getDepth(world, below, state);
                y2 = 0.0;
                h = 0.125;
                RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.NORTH, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.EAST, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.SOUTH, color, brightness, true);
                RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.WEST, color, brightness, true);
                if (yMin < 0.0f) {
                    y2 = yMin;
                    h = -yMin;
                    RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.NORTH, color, brightness, true);
                    RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.EAST, color, brightness, true);
                    RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.SOUTH, color, brightness, true);
                    RenderUtils.putTexturedQuad(renderer, flowing, xz1, y2, xz1, wd, h, wd, EnumFacing.WEST, color, brightness, true);
                }
            }
            else {
                y2 = 0.375;
                h = 0.0;
            }
            RenderUtils.putTexturedQuad(renderer, still, xz1, y2, xz1, wd, h, wd, EnumFacing.DOWN, color, brightness, false);
        }
    }
    
    static {
        ChannelRenderer.mc = Minecraft.func_71410_x();
    }
}
