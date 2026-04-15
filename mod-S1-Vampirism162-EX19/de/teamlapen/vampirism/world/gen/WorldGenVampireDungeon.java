// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.block.material.Material;
import de.teamlapen.vampirism.world.VampirismWorldData;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import de.teamlapen.vampirism.tileentity.TileAltarInspiration;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fluids.FluidStack;
import de.teamlapen.vampirism.items.BloodBottleFluidHandler;
import de.teamlapen.vampirism.core.ModFluids;
import de.teamlapen.vampirism.tileentity.TileBloodContainer;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenVampireDungeon extends WorldGenerator
{
    private static final String TAG = "vampireDungeon";
    
    public boolean func_180709_b(final World worldIn, final Random rand, final BlockPos position) {
        final int sizeX = rand.nextInt(2) + 2;
        final int lx = -sizeX - 1;
        final int hx = sizeX + 1;
        final int sizeZ = rand.nextInt(2) + 2;
        final int lz = -sizeZ - 1;
        final int hz = sizeZ + 1;
        int airSpaces = 0;
        for (int ax = lx; ax <= hx; ++ax) {
            for (int ay = -1; ay <= 4; ++ay) {
                for (int az = lz; az <= hz; ++az) {
                    final BlockPos blockpos = position.func_177982_a(ax, ay, az);
                    final Material material = worldIn.func_180495_p(blockpos).func_185904_a();
                    final boolean flag = material.func_76220_a();
                    if (ay == -1 && !flag) {
                        return false;
                    }
                    if (ay == 4 && !flag) {
                        return false;
                    }
                    if ((ax == lx || ax == hx || az == lz || az == hz) && ay == 0 && worldIn.func_175623_d(blockpos) && worldIn.func_175623_d(blockpos.func_177984_a())) {
                        ++airSpaces;
                    }
                }
            }
        }
        if (airSpaces >= 1 && airSpaces <= 5) {
            for (int ax = lx; ax <= hx; ++ax) {
                for (int ay = 4; ay >= -1; --ay) {
                    for (int az = lz; az <= hz; ++az) {
                        final BlockPos blockpos2 = position.func_177982_a(ax, ay, az);
                        if (ax != lx && ay != -1 && az != lz && ax != hx && ay != 4 && az != hz) {
                            if (worldIn.func_180495_p(blockpos2).func_177230_c() != Blocks.field_150486_ae) {
                                worldIn.func_175698_g(blockpos2);
                            }
                        }
                        else if (blockpos2.func_177956_o() >= 0 && !worldIn.func_180495_p(blockpos2.func_177977_b()).func_185904_a().func_76220_a()) {
                            worldIn.func_175698_g(blockpos2);
                        }
                        else if (worldIn.func_180495_p(blockpos2).func_185904_a().func_76220_a() && worldIn.func_180495_p(blockpos2).func_177230_c() != Blocks.field_150486_ae) {
                            if (ay == -1 || ay == 4) {
                                if (rand.nextInt(40) == 0) {
                                    worldIn.func_180501_a(blockpos2, ModBlocks.castle_block.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)BlockCastleBlock.EnumType.DARK_BRICK_BLOODY), 2);
                                }
                                else {
                                    worldIn.func_180501_a(blockpos2, ModBlocks.castle_block.func_176223_P().func_177226_a((IProperty)BlockCastleBlock.VARIANT, (Comparable)BlockCastleBlock.EnumType.DARK_BRICK), 2);
                                }
                            }
                            else {
                                worldIn.func_180501_a(blockpos2, Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.SPRUCE), 2);
                            }
                        }
                    }
                }
            }
            for (int i = 0; i < 2; ++i) {
                for (int j = 0; j < 3; ++j) {
                    final int l4 = position.func_177958_n() + rand.nextInt(sizeX * 2 + 1) - sizeX;
                    final int i2 = position.func_177956_o();
                    final int j2 = position.func_177952_p() + rand.nextInt(sizeZ * 2 + 1) - sizeZ;
                    final BlockPos blockpos3 = new BlockPos(l4, i2, j2);
                    if (worldIn.func_175623_d(blockpos3)) {
                        int solidSides = 0;
                        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                            if (worldIn.func_180495_p(blockpos3.func_177972_a(enumfacing)).func_185904_a().func_76220_a()) {
                                ++solidSides;
                            }
                        }
                        if (solidSides == 1) {
                            worldIn.func_180501_a(blockpos3, Blocks.field_150486_ae.func_176458_f(worldIn, blockpos3, Blocks.field_150486_ae.func_176223_P()), 2);
                            final TileEntity tileentity1 = worldIn.func_175625_s(blockpos3);
                            if (tileentity1 instanceof TileEntityChest) {
                                ((TileEntityChest)tileentity1).func_189404_a(LootHandler.STRUCTURE_VAMPIRE_DUNGEON, rand.nextLong());
                                break;
                            }
                            VampirismMod.log.w("vampireDungeon", "Failed to generate dungeon chest at (%s)", VampirismWorldGen.debug ? blockpos3 : "hidden");
                            break;
                        }
                    }
                }
                for (int j = 0; j < 3; ++j) {
                    final int l4 = position.func_177958_n() + rand.nextInt(sizeX * 2 + 1) - sizeX;
                    final int i2 = position.func_177956_o();
                    final int j2 = position.func_177952_p() + rand.nextInt(sizeZ * 2 + 1) - sizeZ;
                    final BlockPos blockpos3 = new BlockPos(l4, i2, j2);
                    if (worldIn.func_175623_d(blockpos3)) {
                        int solidSides = 0;
                        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                            if (worldIn.func_180495_p(blockpos3.func_177972_a(enumfacing)).func_185904_a().func_76220_a()) {
                                ++solidSides;
                            }
                        }
                        if (solidSides == 2) {
                            worldIn.func_180501_a(blockpos3, ModBlocks.blood_container.func_176223_P(), 2);
                            final TileEntity tileentity1 = worldIn.func_175625_s(blockpos3);
                            if (tileentity1 instanceof TileBloodContainer) {
                                ((TileBloodContainer)tileentity1).setFluidStack(new FluidStack(ModFluids.blood, BloodBottleFluidHandler.getAdjustedAmount((int)(12600.0f * rand.nextFloat()))));
                                break;
                            }
                            VampirismMod.log.w("vampireDungeon", "Failed to generate blood container in dungeon at (%s)", VampirismWorldGen.debug ? blockpos3 : "hidden");
                            break;
                        }
                    }
                }
                for (int j = 0; j < 7; ++j) {
                    final int l4 = position.func_177958_n() + rand.nextInt(sizeX * 2 + 1) - sizeX;
                    final int i2 = position.func_177956_o();
                    final int j2 = position.func_177952_p() + rand.nextInt(sizeZ * 2 + 1) - sizeZ;
                    final BlockPos blockpos3 = new BlockPos(l4, i2, j2);
                    if (WorldEntitySpawner.func_180267_a(EntityLiving.SpawnPlacementType.ON_GROUND, worldIn, blockpos3)) {
                        final EntityAdvancedVampire vampire = new EntityAdvancedVampire(worldIn);
                        vampire.func_70107_b((double)l4, i2 + 0.3, (double)j2);
                        if (vampire.func_70601_bi()) {
                            worldIn.func_72838_d((Entity)vampire);
                            break;
                        }
                        vampire.func_70106_y();
                    }
                }
            }
            worldIn.func_180501_a(position, ModBlocks.altar_inspiration.func_176223_P(), 2);
            final TileEntity tileentity2 = worldIn.func_175625_s(position);
            if (tileentity2 instanceof TileAltarInspiration && tileentity2.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
                ((IFluidHandler)tileentity2.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)).fill(new FluidStack(ModFluids.blood, (int)(10000.0f * rand.nextFloat())), true);
                VampirismWorldData.get(worldIn).addNewVampireDungeon(position);
            }
            else {
                VampirismMod.log.w("vampireDungeon", "Failed to generate altar of inspiration in dungeon at (%s)", VampirismWorldGen.debug ? position : "hidden");
            }
            if (VampirismWorldGen.debug) {
                VampirismMod.log.i("vampireDungeon", "Generated vampire dungeon at %s", position);
            }
            return true;
        }
        return false;
    }
}
