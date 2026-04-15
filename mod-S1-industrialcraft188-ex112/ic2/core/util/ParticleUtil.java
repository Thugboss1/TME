// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import net.minecraft.client.renderer.block.model.IBakedModel;
import ic2.core.block.state.Ic2BlockState;
import net.minecraft.world.IBlockAccess;
import ic2.core.model.ISpecialParticleModel;
import ic2.core.model.ModelUtil;
import net.minecraft.util.math.AxisAlignedBB;
import ic2.core.block.TileEntityBlock;
import net.minecraft.block.state.IBlockState;
import java.util.Random;
import net.minecraft.client.particle.Particle;
import ic2.core.block.TeBlockRegistry;
import net.minecraft.client.Minecraft;
import ic2.core.block.ITeBlock;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.client.particle.ParticleBlockDust;
import java.lang.reflect.Constructor;

public class ParticleUtil
{
    private static final Constructor<ParticleBlockDust> particleBlockDust_ctor;
    private static final Constructor<ParticleDigging> particleDigging_ctor;
    
    public static void showFlames(final World world, final BlockPos pos, final EnumFacing facing) {
        if (world.field_73012_v.nextInt(8) != 0) {
            return;
        }
        final double width = 0.625;
        final double height = 0.625;
        final double depthOffset = 0.02;
        double x = pos.func_177958_n() + (facing.func_82601_c() * 1.04 + 1.0) / 2.0;
        final double y = pos.func_177956_o() + world.field_73012_v.nextFloat() * 0.625;
        double z = pos.func_177952_p() + (facing.func_82599_e() * 1.04 + 1.0) / 2.0;
        if (facing.func_176740_k() == EnumFacing.Axis.X) {
            z += world.field_73012_v.nextFloat() * 0.625 - 0.3125;
        }
        else {
            x += world.field_73012_v.nextFloat() * 0.625 - 0.3125;
        }
        world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        world.func_175688_a(EnumParticleTypes.FLAME, x, y, z, 0.0, 0.0, 0.0, new int[0]);
    }
    
    public static void spawnBlockLandParticles(final World world, final BlockPos pos, final double x, final double y, final double z, final int count, final ITeBlock teBlock) {
        final Minecraft mc = Minecraft.func_71410_x();
        final Random rnd = world.field_73012_v;
        if (mc.field_71441_e != world || mc.field_71439_g == null) {
            return;
        }
        if (mc.field_71474_y.field_74362_aa > 1 || (mc.field_71474_y.field_74362_aa == 1 && rnd.nextInt(3) == 0)) {
            return;
        }
        if (mc.field_71439_g.func_70092_e(x, y, z) > 1024.0) {
            return;
        }
        final double speed = 0.15;
        final IBlockState state = TeBlockRegistry.get(teBlock.getIdentifier()).getState(teBlock);
        for (int i = 0; i < count; ++i) {
            final double mx = rnd.nextGaussian() * 0.15;
            final double my = rnd.nextGaussian() * 0.15;
            final double mz = rnd.nextGaussian() * 0.15;
            final ParticleDigging particle = (ParticleDigging)newParticleBlockDust(world, x, y, z, mx, my, mz, state);
            ensureTexture(world, pos, (Particle)particle.func_174845_l(), state);
            mc.field_71452_i.func_78873_a((Particle)particle);
        }
    }
    
    public static void spawnBlockRunParticles(final World world, final BlockPos pos, final double x, final double y, final double z, final double xSpeed, final double zSpeed, final ITeBlock block) {
        final IBlockState state = TeBlockRegistry.get(block.getIdentifier()).getState(block);
        final ParticleDigging particle = newParticleDigging(world, x, y, z, xSpeed, 1.5, zSpeed, state);
        ensureTexture(world, pos, (Particle)particle.func_174845_l(), state);
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)particle);
    }
    
    public static void spawnBlockHitParticles(final TileEntityBlock te, final EnumFacing side) {
        spawnBlockHitParticles(te, side, false);
    }
    
    public static void spawnBlockHitParticles(final TileEntityBlock te, final EnumFacing side, final boolean checkTexture) {
        final World world = te.func_145831_w();
        final BlockPos pos = te.func_174877_v();
        final double offset = 0.1;
        final AxisAlignedBB aabb = te.getVisualBoundingBox();
        double x = pos.func_177958_n() + world.field_73012_v.nextDouble() * (aabb.field_72336_d - aabb.field_72340_a - offset * 2.0) + offset + aabb.field_72340_a;
        double y = pos.func_177956_o() + world.field_73012_v.nextDouble() * (aabb.field_72337_e - aabb.field_72338_b - offset * 2.0) + offset + aabb.field_72338_b;
        double z = pos.func_177952_p() + world.field_73012_v.nextDouble() * (aabb.field_72334_f - aabb.field_72339_c - offset * 2.0) + offset + aabb.field_72339_c;
        switch (side) {
            case DOWN: {
                y = pos.func_177956_o() + aabb.field_72338_b - offset;
                break;
            }
            case UP: {
                y = pos.func_177956_o() + aabb.field_72337_e + offset;
                break;
            }
            case NORTH: {
                z = pos.func_177952_p() + aabb.field_72339_c - offset;
                break;
            }
            case SOUTH: {
                z = pos.func_177952_p() + aabb.field_72334_f + offset;
                break;
            }
            case WEST: {
                x = pos.func_177958_n() + aabb.field_72340_a - offset;
                break;
            }
            case EAST: {
                x = pos.func_177958_n() + aabb.field_72336_d + offset;
                break;
            }
            default: {
                throw new IllegalStateException("invalid facing: " + side);
            }
        }
        final ParticleDigging particle = newParticleDigging(world, x, y, z, 0.0, 0.0, 0.0, te.getBlockState());
        particle.func_174846_a(pos);
        particle.func_70543_e(0.2f);
        particle.func_70541_f(0.6f);
        if (checkTexture) {
            ensureTexture(world, pos, (Particle)particle, te.getBlockState());
        }
        Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)particle);
    }
    
    public static void spawnBlockBreakParticles(final TileEntityBlock te) {
        final World world = te.func_145831_w();
        final BlockPos pos = te.func_174877_v();
        final IBlockState state = te.getBlockState();
        final Minecraft mc = Minecraft.func_71410_x();
        for (int x = 0; x < 4; ++x) {
            for (int y = 0; y < 4; ++y) {
                for (int z = 0; z < 4; ++z) {
                    final double xOffset = (x + 0.5) / 4.0;
                    final double yOffset = (y + 0.5) / 4.0;
                    final double zOffset = (z + 0.5) / 4.0;
                    final ParticleDigging particle = newParticleDigging(world, pos.func_177958_n() + xOffset, pos.func_177956_o() + yOffset, pos.func_177952_p() + zOffset, xOffset - 0.5, yOffset - 0.5, zOffset - 0.5, state);
                    particle.func_174846_a(pos);
                    ensureTexture(world, pos, (Particle)particle, state);
                    mc.field_71452_i.func_78873_a((Particle)particle);
                }
            }
        }
    }
    
    public static ParticleBlockDust newParticleBlockDust(final World world, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final IBlockState state) {
        try {
            return ParticleUtil.particleBlockDust_ctor.newInstance(world, xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, state);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static ParticleDigging newParticleDigging(final World world, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final IBlockState state) {
        try {
            return ParticleUtil.particleDigging_ctor.newInstance(world, xCoord, yCoord, zCoord, xSpeed, ySpeed, zSpeed, state);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void ensureTexture(final World world, final BlockPos pos, final Particle particle, IBlockState state) {
        if (pos == null) {
            return;
        }
        final IBakedModel model = ModelUtil.getBlockModel(state);
        if (model instanceof ISpecialParticleModel && ((ISpecialParticleModel)model).needsEnhancing(state)) {
            state = state.func_185899_b((IBlockAccess)world, pos);
            state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
            assert state instanceof Ic2BlockState.Ic2BlockStateInstance;
            ((ISpecialParticleModel)model).enhanceParticle(particle, (Ic2BlockState.Ic2BlockStateInstance)state);
        }
    }
    
    private static Constructor<ParticleBlockDust> getParticleBlockDustCtor() {
        try {
            final Constructor<ParticleBlockDust> ret = ParticleBlockDust.class.getDeclaredConstructor(World.class, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, IBlockState.class);
            ret.setAccessible(true);
            return ret;
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private static Constructor<ParticleDigging> getParticleDiggingCtor() {
        try {
            final Constructor<ParticleDigging> ret = ParticleDigging.class.getDeclaredConstructor(World.class, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, IBlockState.class);
            ret.setAccessible(true);
            return ret;
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        particleBlockDust_ctor = getParticleBlockDustCtor();
        particleDigging_ctor = getParticleDiggingCtor();
    }
}
