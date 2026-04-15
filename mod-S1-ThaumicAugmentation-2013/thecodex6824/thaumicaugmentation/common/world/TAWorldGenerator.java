// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.event.QueuedWorldGenManager;
import thaumcraft.api.aura.AuraHelper;
import thecodex6824.thaumicaugmentation.common.world.biome.IFluxBiome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import java.util.Random;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import thecodex6824.thaumicaugmentation.common.world.feature.FractureUtils;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.common.world.feature.WorldGenDimensionalFracture;
import net.minecraftforge.fml.common.IWorldGenerator;

public final class TAWorldGenerator implements IWorldGenerator
{
    private static final int WORLD_BORDER_MAX = 29999984;
    private static WorldGenDimensionalFracture FRACTURE_GEN;
    
    private static boolean wouldLink(final World world, final int chunkX, final int chunkZ) {
        final double factor = FractureUtils.movementRatio(world);
        final int scaledX = FractureUtils.scaleChunkCoord(chunkX, factor);
        final int scaledZ = FractureUtils.scaleChunkCoord(chunkZ, factor);
        if (Math.abs(scaledX) >= 1874999 || Math.abs(scaledZ) >= 1874999 || scaledX == FractureUtils.scaleChunkCoord(chunkX - (int)Math.signum((float)chunkX), factor) || scaledZ == FractureUtils.scaleChunkCoord(chunkZ - (int)Math.signum((float)chunkZ), factor)) {
            return false;
        }
        final WorldDataCache.WorldData emptiness = WorldDataCache.getData(TADimensions.EMPTINESS.func_186068_a());
        if (emptiness != null) {
            final Random test = new Random(emptiness.getWorldSeed());
            final long xSeed = test.nextLong() >> 3;
            final long zSeed = test.nextLong() >> 3;
            test.setSeed(xSeed * scaledX + zSeed * scaledZ ^ emptiness.getWorldSeed());
            if (test.nextInt(TAConfig.fractureGenChance.getValue()) == 0) {
                MathHelper.func_76136_a(test, -2, 2);
                MathHelper.func_76136_a(test, -2, 2);
                return FractureUtils.wouldLinkToDim(test, scaledX, scaledZ, world.field_73011_w.getDimension());
            }
        }
        return false;
    }
    
    private static BlockPos getTopValidSpot(final World world, final int x, final int z, final boolean allowVoid) {
        final BlockPos pos = new BlockPos(x, 0, z);
        for (int y = Math.min(Math.max(world.func_72940_L() - 1, 0), 255); y >= 0; --y) {
            final BlockPos check = pos.func_177982_a(0, y, 0);
            final IBlockState state = world.func_180495_p(check);
            if (state.func_185904_a().func_76230_c() && !state.func_177230_c().isLeaves(state, (IBlockAccess)world, check) && !state.func_177230_c().isFoliage((IBlockAccess)world, check) && state.func_185887_b(world, check) >= 0.0f && world.func_180495_p(check.func_177984_a()).func_177230_c().isAir(world.func_180495_p(check.func_177984_a()), (IBlockAccess)world, check)) {
                return pos.func_177982_a(0, y + 2, 0);
            }
        }
        return allowVoid ? new BlockPos(x, Math.min(world.field_73011_w.func_76557_i(), Math.max(world.func_72940_L() - 1, 0)), z) : null;
    }
    
    public static void generateFractures(final Random random, final int chunkX, final int chunkZ, final World world) {
        if (world.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
            if (random.nextInt(TAConfig.fractureGenChance.getValue()) == 0) {
                final int posX = chunkX * 16 + 8 + MathHelper.func_76136_a(random, -2, 2);
                final int posZ = chunkZ * 16 + 8 + MathHelper.func_76136_a(random, -2, 2);
                if (Math.abs(posX) < 29999984 && Math.abs(posZ) < 29999984) {
                    TAWorldGenerator.FRACTURE_GEN.func_180709_b(world, random, getTopValidSpot(world, posX, posZ, true));
                }
            }
        }
        else if (FractureUtils.isDimAllowedForLinking(world.field_73011_w.getDimension()) && wouldLink(world, chunkX, chunkZ)) {
            final int posX = chunkX * 16 + 8 + MathHelper.func_76136_a(random, -2, 2);
            final int posZ = chunkZ * 16 + 8 + MathHelper.func_76136_a(random, -2, 2);
            TAWorldGenerator.FRACTURE_GEN.func_180709_b(world, random, getTopValidSpot(world, posX, posZ, true));
        }
    }
    
    public void generate(Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        random = new Random(world.func_72905_C());
        long xSeed = random.nextLong() >> 3;
        long zSeed = random.nextLong() >> 3;
        random.setSeed(xSeed * chunkX + zSeed * chunkZ ^ world.func_72905_C());
        if (!TAConfig.disableEmptiness.getValue()) {
            if (world.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
                final BlockPos pos = new BlockPos(chunkX * 16, 0, chunkZ * 16);
                final Biome biome = world.func_180494_b(pos);
                if (biome instanceof IFluxBiome) {
                    final float flux = AuraHelper.getAuraBase(world, pos) * ((IFluxBiome)biome).getBaseFluxConcentration();
                    AuraHelper.drainVis(world, pos, flux, false);
                    AuraHelper.polluteAura(world, pos, flux, false);
                }
            }
            if (TAConfig.fractureGenChance.getValue() > 0) {
                if (WorldDataCache.isInitialized()) {
                    generateFractures(random, chunkX, chunkZ, world);
                }
                else {
                    final Random rand = new Random(world.func_72905_C());
                    xSeed = random.nextLong() >> 3;
                    zSeed = random.nextLong() >> 3;
                    rand.setSeed(xSeed * chunkX + zSeed * chunkZ ^ world.func_72905_C());
                    QueuedWorldGenManager.enqueueGeneration(() -> {
                        generateFractures(rand, chunkX, chunkZ, world);
                        world.func_72964_e(chunkX, chunkZ).func_76630_e();
                    });
                }
            }
        }
    }
    
    static {
        TAWorldGenerator.FRACTURE_GEN = new WorldGenDimensionalFracture();
    }
}
