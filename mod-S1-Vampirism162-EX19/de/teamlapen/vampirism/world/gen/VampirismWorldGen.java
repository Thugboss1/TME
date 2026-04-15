// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen;

import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.fml.common.IWorldGenerator;

public class VampirismWorldGen implements IWorldGenerator
{
    public static boolean debug;
    private static VampirismWorldGen instance;
    public final WorldGenHunterCamp hunterCamp;
    public final WorldGenVampireDungeon vampireDungeon;
    
    public static VampirismWorldGen getInstance() {
        if (VampirismWorldGen.instance == null) {
            VampirismWorldGen.instance = new VampirismWorldGen();
        }
        return VampirismWorldGen.instance;
    }
    
    private VampirismWorldGen() {
        this.hunterCamp = new WorldGenHunterCamp();
        this.vampireDungeon = new WorldGenVampireDungeon();
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        if (!Configs.disable_all_worldgen) {
            final int dim = world.field_73011_w.getDimension();
            if (dim == 0 || (dim != -1 && dim != 1 && (this.contains(Configs.worldGenDimensions, dim) || VampirismAPI.isWorldGenEnabledFor(dim)))) {
                this.generateOverworld(random, chunkX, chunkZ, world, chunkGenerator, chunkProvider);
            }
        }
    }
    
    public void generateOverworld(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        final boolean mapFeatures = world.func_72912_H().func_76089_r();
        if (mapFeatures) {
            final Biome biome = world.func_180494_b(new BlockPos((chunkX << 4) + 8, 0, (chunkZ << 4) + 8));
            if (!Configs.disable_hunter_camps && this.hunterCamp.canCampSpawnAt(world, biome, chunkX, chunkZ)) {
                final BlockPos pos = new BlockPos(chunkX << 4, 1, chunkZ << 4);
                int tries = 5;
                final int max = random.nextInt(3) + 1;
                tries += Math.min(Math.max(biome.field_76760_I.field_76832_z, 0), 5);
                tries += (int)(10.0f * biome.func_185360_m());
                if (Biomes.field_150585_R.equals(biome)) {
                    tries += 4;
                }
                if (VampirismWorldGen.debug) {
                    VampirismMod.log.i("WorldGen", "Trying to generate camp at %s with %d tries", pos, tries);
                }
                for (int j = 0; j < max; ++j) {
                    for (int i = 0; i < tries && !this.hunterCamp.func_180709_b(world, random, pos); ++i) {}
                }
            }
            for (int j2 = 0; j2 < 10; ++j2) {
                final BlockPos pos2 = new BlockPos(chunkX << 4, 0, chunkZ << 4);
                final int i2 = random.nextInt(16) + 8;
                final int l3 = random.nextInt(256);
                final int l4 = random.nextInt(16) + 8;
                this.vampireDungeon.func_180709_b(world, random, pos2.func_177982_a(i2, l3, l4));
            }
        }
    }
    
    private boolean contains(final int[] array, final int value) {
        for (final int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }
    
    static {
        VampirismWorldGen.debug = false;
    }
}
