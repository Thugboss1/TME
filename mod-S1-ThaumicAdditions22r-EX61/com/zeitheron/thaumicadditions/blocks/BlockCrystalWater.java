// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import java.util.List;
import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.thaumicadditions.api.fx.TARParticleTypes;
import java.util.ArrayList;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import thaumcraft.common.blocks.world.ore.BlockCrystal;
import net.minecraft.block.properties.IProperty;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.material.Material;
import com.zeitheron.thaumicadditions.init.FluidsTAR;
import com.zeitheron.hammercore.api.INoItemBlock;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockCrystalWater extends BlockFluidClassic implements INoItemBlock
{
    public BlockCrystalWater() {
        super((Fluid)FluidsTAR.CRYSTAL_WATER, Material.field_151586_h);
        this.func_149663_c("crystal_water");
        this.tickRate = 20;
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        if (!world.func_184145_b(pos, (Block)this)) {
            world.func_175684_a(pos, (Block)this, this.tickRate);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        super.func_180650_b(world, pos, state, rand);
        if ((int)state.func_177229_b((IProperty)BlockCrystalWater.LEVEL) > 0) {
            return;
        }
        if (!world.func_184145_b(pos, (Block)this)) {
            world.func_175684_a(pos, (Block)this, this.tickRate);
        }
        if (!world.field_72995_K && rand.nextInt(50) == 0) {
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    final BlockPos ppos = pos.func_177982_a(x, 1, z);
                    if (isCrystalGrowable(world, ppos)) {
                        growCrystal(world, ppos);
                        return;
                    }
                }
            }
        }
    }
    
    public static boolean isCrystalGrowable(final World world, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() instanceof BlockCrystal) {
            final IBlockState state = world.func_180495_p(pos);
            final int size = (int)state.func_177229_b((IProperty)BlockCrystal.SIZE);
            int sources = 0;
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    final BlockPos ppos = pos.func_177982_a(x, -1, z);
                    final IBlockState ibs = world.func_180495_p(ppos);
                    if (ibs.func_177230_c() != BlocksTAR.CRYSTAL_WATER) {
                        return false;
                    }
                    if ((int)ibs.func_177229_b((IProperty)BlockCrystalWater.LEVEL) == 0) {
                        ++sources;
                    }
                }
            }
            return size < 3 && sources >= 2;
        }
        return false;
    }
    
    public static void growCrystal(final World world, final BlockPos pos) {
        if (isCrystalGrowable(world, pos)) {
            final IBlockState state = world.func_180495_p(pos);
            final int size = (int)state.func_177229_b((IProperty)BlockCrystal.SIZE);
            final int sx = world.field_73012_v.nextInt(2) * 2 - 1;
            final int sz = world.field_73012_v.nextInt(2) * 2 - 1;
            final List<BlockPos> poses = new ArrayList<BlockPos>();
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    final BlockPos ppos = pos.func_177982_a(x, -1, z);
                    final IBlockState ibs = world.func_180495_p(ppos);
                    if (ibs.func_177230_c() == BlocksTAR.CRYSTAL_WATER && (int)ibs.func_177229_b((IProperty)BlockCrystalWater.LEVEL) == 0) {
                        poses.add(ppos);
                    }
                }
            }
            if (poses.isEmpty()) {
                return;
            }
            final BlockPos bp = poses.remove(world.field_73012_v.nextInt(poses.size()));
            if (world.field_73012_v.nextBoolean()) {
                world.func_175698_g(bp);
            }
            world.func_180501_a(pos, state.func_177226_a((IProperty)BlockCrystal.SIZE, (Comparable)(size + 1)), 3);
            HCNet.spawnParticle(world, TARParticleTypes.COLOR_CLOUD, bp.func_177958_n() + 0.5, bp.func_177956_o() + 0.7, bp.func_177952_p() + 0.5, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, new int[] { 0, 255, 255, 255, 1 });
        }
    }
}
