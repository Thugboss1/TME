// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen;

import net.minecraft.block.Block;
import appeng.api.features.IWorldGen;
import appeng.core.features.registries.WorldGenRegistry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import appeng.api.definitions.IBlockDefinition;
import appeng.api.definitions.IBlocks;
import appeng.core.AEConfig;
import appeng.api.AEApi;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;

public final class QuartzWorldGen implements IWorldGenerator
{
    private final WorldGenMinable oreNormal;
    private final WorldGenMinable oreCharged;
    
    public QuartzWorldGen() {
        final IBlocks blocks = AEApi.instance().definitions().blocks();
        final IBlockDefinition oreDefinition = blocks.quartzOre();
        final IBlockDefinition chargedDefinition = blocks.quartzOreCharged();
        this.oreNormal = oreDefinition.maybeBlock().map(b -> new WorldGenMinable(b.func_176223_P(), AEConfig.instance().getQuartzOresPerCluster())).orElse(null);
        this.oreCharged = chargedDefinition.maybeBlock().map(b -> new WorldGenMinable(b.func_176223_P(), AEConfig.instance().getQuartzOresPerCluster())).orElse(null);
    }
    
    public void generate(final Random r, final int chunkX, final int chunkZ, final World w, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        if (this.oreNormal == null && this.oreCharged == null) {
            return;
        }
        int seaLevel = w.field_73011_w.func_76557_i() + 1;
        if (seaLevel < 20) {
            final int x = (chunkX << 4) + 8;
            final int z = (chunkZ << 4) + 8;
            seaLevel = w.func_189649_b(x, z);
        }
        final double oreDepthMultiplier = AEConfig.instance().getQuartzOresClusterAmount() * seaLevel / 64;
        for (int scale = (int)Math.round(r.nextGaussian() * Math.sqrt(oreDepthMultiplier) + oreDepthMultiplier), cnt = 0; cnt < (r.nextBoolean() ? (scale * 2) : scale) / 2; ++cnt) {
            boolean isCharged = false;
            if (this.oreCharged != null) {
                isCharged = (r.nextFloat() > AEConfig.instance().getSpawnChargedChance());
            }
            final WorldGenMinable whichOre = isCharged ? this.oreCharged : this.oreNormal;
            if (whichOre != null && shouldGenerate(isCharged, w)) {
                final int cx = chunkX * 16 + r.nextInt(16);
                final int cy = r.nextInt(40 * seaLevel / 64) + r.nextInt(22 * seaLevel / 64) + 12 * seaLevel / 64;
                final int cz = chunkZ * 16 + r.nextInt(16);
                whichOre.func_180709_b(w, r, new BlockPos(cx, cy, cz));
            }
        }
    }
    
    private static boolean shouldGenerate(final boolean isCharged, final World w) {
        return WorldGenRegistry.INSTANCE.isWorldGenEnabled(isCharged ? IWorldGen.WorldGenType.CHARGED_CERTUS_QUARTZ : IWorldGen.WorldGenType.CERTUS_QUARTZ, w);
    }
}
