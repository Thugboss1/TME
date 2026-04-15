// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.feature;

import thecodex6824.thaumicaugmentation.common.entity.EntityDimensionalFracture;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import com.google.common.math.DoubleMath;
import java.util.Random;
import net.minecraft.world.World;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import thecodex6824.thaumicaugmentation.common.world.WorldDataCache;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import java.util.HashMap;
import thecodex6824.thaumicaugmentation.common.util.WeightedRandom;

public final class FractureUtils
{
    private static final int WORLD_BORDER_MAX = 29999984;
    private static WeightedRandom<Integer> dimPicker;
    
    private FractureUtils() {
    }
    
    private static void reloadDimensionCache() {
        final HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (final String s : TAConfig.fractureDimList.getValue()) {
            final String[] components = s.split("=", 2);
            Label_0311: {
                if (components.length == 2) {
                    int dim = 0;
                    try {
                        dim = Integer.parseInt(components[0]);
                    }
                    catch (final NumberFormatException ex) {
                        ThaumicAugmentation.getLogger().warn("Invalid FractureDimList dim entry, invalid dim: " + s);
                        break Label_0311;
                    }
                    int chance = 0;
                    try {
                        chance = Integer.parseInt(components[1]);
                    }
                    catch (final NumberFormatException ex2) {
                        ThaumicAugmentation.getLogger().warn("Invalid FractureDimList chance entry, invalid chance: " + s);
                        break Label_0311;
                    }
                    if (dim != TADimensions.EMPTINESS.func_186068_a()) {
                        if (chance > 0) {
                            if (WorldDataCache.getData(dim) != null) {
                                map.put(dim, chance);
                            }
                            else {
                                ThaumicAugmentation.getLogger().debug("Invalid FractureDimList dim entry, dim not present: " + s);
                            }
                        }
                        else if (chance < 0) {
                            ThaumicAugmentation.getLogger().warn("Invalid FractureDimList chance entry, negative chance: " + s);
                        }
                    }
                    else {
                        ThaumicAugmentation.getLogger().warn("Invalid FractureDimList dim entry, cannot specify Emptiness dim: " + s);
                    }
                }
                else {
                    ThaumicAugmentation.getLogger().warn("Invalid FractureDimList entry, wrong format: " + s);
                }
            }
        }
        FractureUtils.dimPicker = new WeightedRandom<Integer>((List<Integer>)ImmutableList.copyOf((Collection)map.keySet()), (List<Integer>)ImmutableList.copyOf((Collection)map.values()));
    }
    
    public static void initDimensionCache() {
        if (!TAConfig.disableEmptiness.getValue()) {
            reloadDimensionCache();
            TAConfig.addConfigListener(() -> reloadDimensionCache());
        }
    }
    
    public static double movementRatio(final World world) {
        return world.field_73011_w.getMovementFactor() / TAConfig.emptinessMoveFactor.getValue();
    }
    
    public static WorldDataCache.WorldData pickRandomDimension(final Random rand, final double maxFactor) {
        if (FractureUtils.dimPicker == null || FractureUtils.dimPicker.isEmpty()) {
            return null;
        }
        WeightedRandom<Integer> currentPicker = FractureUtils.dimPicker;
        do {
            final int dimID = currentPicker.get(rand);
            final WorldDataCache.WorldData dim = WorldDataCache.getData(dimID);
            if (dim != null && dim.getMovementFactor() <= maxFactor + 1.0E-5) {
                return dim;
            }
            currentPicker = currentPicker.removeChoice(dimID);
        } while (!currentPicker.isEmpty());
        return null;
    }
    
    public static boolean wouldLinkToDim(final Random rand, final int chunkX, final int chunkZ, final int targetDim) {
        return targetDim == pickRandomDimension(rand, calcMaxSafeFactor(TAConfig.emptinessMoveFactor.getValue(), chunkX, chunkZ)).getDimensionID();
    }
    
    public static boolean isDimAllowedForLinking(final int dim) {
        if (FractureUtils.dimPicker == null) {
            initDimensionCache();
        }
        return FractureUtils.dimPicker.hasChoice(dim);
    }
    
    public static double calcMaxSafeFactor(final double moveFactor, final int chunkX, final int chunkZ) {
        return Math.min(Math.abs(chunkX), Math.abs(chunkZ)) * moveFactor;
    }
    
    public static int scaleChunkCoord(final int coord, final double factor) {
        if (DoubleMath.isMathematicalInteger(factor)) {
            final int integralFactor = (int)Math.floor(factor);
            return coord * integralFactor;
        }
        final int integralFactor = (int)Math.round(1.0 / factor);
        return coord / integralFactor;
    }
    
    public static BlockPos scaleBlockPosFromEmptiness(final BlockPos pos, final double moveFactor, final long seed) {
        final double factor = TAConfig.emptinessMoveFactor.getValue() / moveFactor;
        final int chunkX = scaleChunkCoord(pos.func_177958_n() >> 4, factor);
        final int chunkZ = scaleChunkCoord(pos.func_177952_p() >> 4, factor);
        final Random rand = new Random(seed);
        final long xSeed = rand.nextLong() >> 3;
        final long zSeed = rand.nextLong() >> 3;
        rand.setSeed(xSeed * chunkX + zSeed * chunkZ ^ seed);
        final int offsetX = 8 + MathHelper.func_76136_a(rand, -2, 2);
        final int offsetZ = 8 + MathHelper.func_76136_a(rand, -2, 2);
        return new BlockPos(chunkX * 16 + offsetX, 0, chunkZ * 16 + offsetZ);
    }
    
    public static BlockPos scaleBlockPosToEmptiness(final BlockPos pos, final double moveFactor, final long seed) {
        final double factor = moveFactor / TAConfig.emptinessMoveFactor.getValue();
        final int chunkX = scaleChunkCoord(pos.func_177958_n() >> 4, factor);
        final int chunkZ = scaleChunkCoord(pos.func_177952_p() >> 4, factor);
        final Random rand = new Random(seed);
        final long xSeed = rand.nextLong() >> 3;
        final long zSeed = rand.nextLong() >> 3;
        rand.setSeed(xSeed * chunkX + zSeed * chunkZ ^ seed);
        if (rand.nextInt(TAConfig.fractureGenChance.getValue()) != 0) {
            ThaumicAugmentation.getLogger().warn("A fracture is generating, but its destination fracture will not? This is probably a bug.");
            ThaumicAugmentation.getLogger().debug("Dest dim: emptiness");
            ThaumicAugmentation.getLogger().debug("Src pos: " + pos);
        }
        final int offsetX = 8 + MathHelper.func_76136_a(rand, -2, 2);
        final int offsetZ = 8 + MathHelper.func_76136_a(rand, -2, 2);
        return new BlockPos(chunkX * 16 + offsetX, 0, chunkZ * 16 + offsetZ);
    }
    
    private static void doRedo(final Random rand, final EntityDimensionalFracture fracture) {
        if (fracture.func_130014_f_().field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
            final WorldDataCache.WorldData dim = pickRandomDimension(rand, calcMaxSafeFactor(TAConfig.emptinessMoveFactor.getValue(), fracture.field_70176_ah, fracture.field_70164_aj));
            if (dim != null) {
                final BlockPos scaled = scaleBlockPosFromEmptiness(fracture.func_180425_c(), dim.getMovementFactor(), dim.getWorldSeed());
                if (Math.abs(scaled.func_177958_n()) < 29999984 && Math.abs(scaled.func_177952_p()) < 29999984) {
                    fracture.setLinkLocated(false);
                    fracture.setLinkedDimension(dim.getDimensionID());
                    fracture.setLinkedPosition(scaled);
                }
            }
        }
        else {
            final WorldDataCache.WorldData dim = WorldDataCache.getData(TADimensions.EMPTINESS.func_186068_a());
            if (dim != null) {
                final BlockPos scaled = scaleBlockPosToEmptiness(fracture.func_180425_c(), fracture.func_130014_f_().field_73011_w.getMovementFactor(), dim.getWorldSeed());
                if (Math.abs(scaled.func_177958_n()) < 29999984 && Math.abs(scaled.func_177952_p()) < 29999984) {
                    fracture.setLinkLocated(false);
                    fracture.setLinkedDimension(dim.getDimensionID());
                    fracture.setLinkedPosition(scaled);
                }
            }
        }
    }
    
    public static void redoFractureLinkage(final EntityDimensionalFracture fracture) {
        final Random rand = new Random(fracture.func_130014_f_().func_72905_C());
        final long xSeed = rand.nextLong() >> 3;
        final long zSeed = rand.nextLong() >> 3;
        rand.setSeed(xSeed * fracture.field_70176_ah + zSeed * fracture.field_70164_aj ^ fracture.func_130014_f_().func_72905_C());
        if (fracture.func_130014_f_().field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
            if (rand.nextInt(TAConfig.fractureGenChance.getValue()) == 0) {
                if (Math.abs(fracture.field_70165_t) < 2.9999984E7 && Math.abs(fracture.field_70161_v) < 2.9999984E7) {
                    MathHelper.func_76136_a(rand, -2, 2);
                    MathHelper.func_76136_a(rand, -2, 2);
                    doRedo(rand, fracture);
                }
            }
            else {
                ThaumicAugmentation.getLogger().warn("A fracture failed to generate when redoing its link. This is probably a bad thing.");
            }
        }
        else if (isDimAllowedForLinking(fracture.func_130014_f_().field_73011_w.getDimension()) && wouldLinkToDim(rand, fracture.field_70176_ah, fracture.field_70164_aj, fracture.func_130014_f_().field_73011_w.getDimension())) {
            MathHelper.func_76136_a(rand, -2, 2);
            MathHelper.func_76136_a(rand, -2, 2);
            doRedo(rand, fracture);
        }
    }
}
