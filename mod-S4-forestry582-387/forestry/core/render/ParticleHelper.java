// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ParticleHelper
{
    @SideOnly(Side.CLIENT)
    public static boolean addBlockHitEffects(final World world, final BlockPos pos, final EnumFacing side, final ParticleManager effectRenderer, final Callback callback) {
        final IBlockState iblockstate = world.func_180495_p(pos);
        if (iblockstate.func_185901_i() != EnumBlockRenderType.INVISIBLE) {
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            final float f = 0.1f;
            final AxisAlignedBB axisalignedbb = iblockstate.func_185900_c((IBlockAccess)world, pos);
            double px = x + world.field_73012_v.nextDouble() * (axisalignedbb.field_72336_d - axisalignedbb.field_72340_a - f * 2.0f) + f + axisalignedbb.field_72340_a;
            double py = y + world.field_73012_v.nextDouble() * (axisalignedbb.field_72337_e - axisalignedbb.field_72338_b - f * 2.0f) + f + axisalignedbb.field_72338_b;
            double pz = z + world.field_73012_v.nextDouble() * (axisalignedbb.field_72334_f - axisalignedbb.field_72339_c - f * 2.0f) + f + axisalignedbb.field_72339_c;
            if (side == EnumFacing.DOWN) {
                py = y + axisalignedbb.field_72338_b - f;
            }
            if (side == EnumFacing.UP) {
                py = y + axisalignedbb.field_72337_e + f;
            }
            if (side == EnumFacing.NORTH) {
                pz = z + axisalignedbb.field_72339_c - f;
            }
            if (side == EnumFacing.SOUTH) {
                pz = z + axisalignedbb.field_72334_f + f;
            }
            if (side == EnumFacing.WEST) {
                px = x + axisalignedbb.field_72340_a - f;
            }
            if (side == EnumFacing.EAST) {
                px = x + axisalignedbb.field_72336_d + f;
            }
            final ParticleDigging fx = (ParticleDigging)effectRenderer.func_178927_a(EnumParticleTypes.BLOCK_DUST.func_179348_c(), px, py, pz, 0.0, 0.0, 0.0, new int[] { Block.func_176210_f(iblockstate) });
            if (fx != null) {
                callback.addHitEffects(fx, world, pos, iblockstate);
                fx.func_174846_a(new BlockPos(x, y, z)).func_70543_e(0.2f).func_70541_f(0.6f);
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean addDestroyEffects(final World world, final Block block, final IBlockState state, final BlockPos pos, final ParticleManager effectRenderer, final Callback callback) {
        if (block != state.func_177230_c()) {
            return false;
        }
        final byte iterations = 4;
        for (int i = 0; i < iterations; ++i) {
            for (int j = 0; j < iterations; ++j) {
                for (int k = 0; k < iterations; ++k) {
                    final double px = pos.func_177958_n() + (i + 0.5) / iterations;
                    final double py = pos.func_177956_o() + (j + 0.5) / iterations;
                    final double pz = pos.func_177952_p() + (k + 0.5) / iterations;
                    final ParticleDigging fx = (ParticleDigging)effectRenderer.func_178927_a(EnumParticleTypes.BLOCK_CRACK.func_179348_c(), px, py, pz, px - pos.func_177958_n() - 0.5, py - pos.func_177956_o() - 0.5, pz - pos.func_177952_p() - 0.5, new int[] { Block.func_176210_f(state) });
                    if (fx != null) {
                        callback.addDestroyEffects(fx.func_174846_a(pos), world, pos, state);
                    }
                }
            }
        }
        return true;
    }
    
    public static class DefaultCallback<B extends Block> implements Callback
    {
        protected final B block;
        
        public DefaultCallback(final B block) {
            this.block = block;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void addHitEffects(final ParticleDigging fx, final World world, final BlockPos pos, final IBlockState state) {
            this.setTexture(fx, world, pos, state);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void addDestroyEffects(final ParticleDigging fx, final World world, final BlockPos pos, final IBlockState state) {
            this.setTexture(fx, world, pos, state);
        }
        
        @SideOnly(Side.CLIENT)
        protected void setTexture(final ParticleDigging fx, final World world, final BlockPos pos, final IBlockState state) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final BlockRendererDispatcher blockRendererDispatcher = minecraft.func_175602_ab();
            final BlockModelShapes blockModelShapes = blockRendererDispatcher.func_175023_a();
            final TextureAtlasSprite texture = blockModelShapes.func_178122_a(state);
            fx.func_187117_a(texture);
        }
    }
    
    public interface Callback
    {
        @SideOnly(Side.CLIENT)
        void addHitEffects(final ParticleDigging p0, final World p1, final BlockPos p2, final IBlockState p3);
        
        @SideOnly(Side.CLIENT)
        void addDestroyEffects(final ParticleDigging p0, final World p1, final BlockPos p2, final IBlockState p3);
    }
}
