// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.feature;

import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.world.WorldDataCache;
import thecodex6824.thaumicaugmentation.common.util.FractureLocatorSearchManager;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.world.capability.CapabilityFractureLocations;
import thecodex6824.thaumicaugmentation.api.world.capability.IFractureLocations;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.gen.ChunkProviderServer;
import thecodex6824.thaumicaugmentation.api.world.BiomeTerrainBlocks;
import java.util.Random;
import thaumcraft.api.ThaumcraftMaterials;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenDimensionalFracture extends WorldGenerator
{
    private static final int WORLD_BORDER_MAX = 29999984;
    
    protected void func_175903_a(final World world, final BlockPos pos, final IBlockState state) {
        world.func_180501_a(pos, state, 18);
    }
    
    protected static boolean isMaterialReplaceable(final Material mat) {
        return mat == Material.field_151579_a || mat == Material.field_151577_b || mat == Material.field_151578_c || mat == Material.field_151576_e || mat == Material.field_151595_p || mat == Material.field_151597_y || mat == Material.field_151571_B || mat == ThaumcraftMaterials.MATERIAL_TAINT;
    }
    
    protected void generateBiomeTerrain(final World world, final Random rand, final BlockPos fracture, final BiomeTerrainBlocks.TerrainBlocks blocks) {
        if (((ChunkProviderServer)world.func_72863_F()).func_193413_a(world, "EldritchSpire", fracture.func_177979_c(2))) {
            return;
        }
        final int depth = rand.nextInt(2) + 1;
        for (int x = -5; x < 6; ++x) {
            for (int y = 5; y > -6 - depth; --y) {
                for (int z = -5; z < 6; ++z) {
                    final BlockPos pos = fracture.func_177982_a(x, y, z);
                    final IBlockState state = world.func_180495_p(pos);
                    if (Math.abs(x) < 2 && Math.abs(y) < 2 && Math.abs(z) < 2) {
                        if (!state.func_177230_c().isAir(state, (IBlockAccess)world, pos) && state.func_185887_b(world, pos) >= 0.0f) {
                            this.func_175903_a(world, pos, Blocks.field_150350_a.func_176223_P());
                        }
                    }
                    else if (Math.abs(x) + Math.abs(y) + Math.abs(z) < 9 && ((!world.func_175623_d(pos) && isMaterialReplaceable(state.func_185904_a())) || y < -1) && !state.func_185904_a().func_76224_d() && state.func_185887_b(world, pos) >= 0.0f) {
                        final int chanceFactor = Math.abs(x * x) + Math.abs(y) + Math.abs(z * z);
                        if (chanceFactor < 5 || rand.nextInt(chanceFactor - 4) == 0) {
                            final IBlockState up = world.func_180495_p(pos.func_177984_a());
                            this.func_175903_a(world, pos, up.func_177230_c().isAir(up, (IBlockAccess)world, pos.func_177984_a()) ? blocks.getTopState() : blocks.getFillerState());
                        }
                    }
                }
            }
        }
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos position) {
        if (world.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
            final WorldDataCache.WorldData dim = FractureUtils.pickRandomDimension(rand, FractureUtils.calcMaxSafeFactor(TAConfig.emptinessMoveFactor.getValue(), position.func_177958_n() >> 4, position.func_177952_p() >> 4));
            if (dim != null) {
                final BlockPos scaled = FractureUtils.scaleBlockPosFromEmptiness(position, dim.getMovementFactor(), dim.getWorldSeed());
                if (Math.abs(scaled.func_177958_n()) < 29999984 && Math.abs(scaled.func_177952_p()) < 29999984) {
                    final Biome linkedBiome = dim.getBiomeProvider().func_180631_a(scaled);
                    this.generateBiomeTerrain(world, rand, position, BiomeTerrainBlocks.getTerrainBlocksForBiome(linkedBiome));
                    final BlockPos placeAt = new BlockPos(position.func_177958_n(), position.func_177956_o() - 1, position.func_177952_p());
                    final EntityDimensionalFracture fracture = new EntityDimensionalFracture(world);
                    fracture.func_70012_b(placeAt.func_177958_n() + 0.5, (double)placeAt.func_177956_o(), placeAt.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
                    fracture.setLinkedDimension(dim.getDimensionID());
                    fracture.setLinkedPosition(scaled);
                    fracture.setDestinationBiome(linkedBiome);
                    world.func_72838_d((Entity)fracture);
                    final IFractureLocations loc = (IFractureLocations)world.func_175726_f(placeAt).getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
                    if (loc != null) {
                        loc.addFractureLocation(placeAt);
                        FractureLocatorSearchManager.addFractureLocation(world, placeAt);
                    }
                    return true;
                }
            }
        }
        else {
            final WorldDataCache.WorldData dim = WorldDataCache.getData(TADimensions.EMPTINESS.func_186068_a());
            if (dim != null) {
                final BlockPos scaled = FractureUtils.scaleBlockPosToEmptiness(position, world.field_73011_w.getMovementFactor(), dim.getWorldSeed());
                if (Math.abs(scaled.func_177958_n()) < 29999984 && Math.abs(scaled.func_177952_p()) < 29999984) {
                    final Biome linkedBiome = dim.getBiomeProvider().func_180631_a(scaled);
                    this.generateBiomeTerrain(world, rand, position, BiomeTerrainBlocks.getTerrainBlocksForBiome(linkedBiome));
                    final BlockPos placeAt = new BlockPos(position.func_177958_n(), position.func_177956_o() - 1, position.func_177952_p());
                    final EntityDimensionalFracture fracture = new EntityDimensionalFracture(world);
                    fracture.func_70012_b(placeAt.func_177958_n() + 0.5, (double)placeAt.func_177956_o(), placeAt.func_177952_p() + 0.5, (float)rand.nextInt(360), 0.0f);
                    fracture.setLinkedDimension(dim.getDimensionID());
                    fracture.setLinkedPosition(scaled);
                    fracture.setDestinationBiome(linkedBiome);
                    world.func_72838_d((Entity)fracture);
                    final IFractureLocations loc = (IFractureLocations)world.func_175726_f(placeAt).getCapability((Capability)CapabilityFractureLocations.FRACTURE_LOCATIONS, (EnumFacing)null);
                    if (loc != null) {
                        loc.addFractureLocation(placeAt);
                        FractureLocatorSearchManager.addFractureLocation(world, placeAt);
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
