// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.biome;

import java.util.Random;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.api.world.TABiomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import java.util.List;
import thecodex6824.thaumicaugmentation.common.world.biome.layer.GenLayerEmptiness;
import net.minecraft.world.World;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.biome.BiomeCache;
import net.minecraft.world.biome.BiomeProvider;

public class BiomeProviderEmptiness extends BiomeProvider
{
    protected BiomeCache cache;
    protected GenLayer biomeGen;
    protected GenLayer indexGen;
    
    public BiomeProviderEmptiness() {
        this.cache = new BiomeCache((BiomeProvider)this);
    }
    
    public BiomeProviderEmptiness(final World world) {
        this();
        final GenLayer[] layers = GenLayerEmptiness.createLayers(world.func_72905_C());
        this.biomeGen = layers[0];
        this.indexGen = layers[1];
    }
    
    public List<Biome> func_76932_a() {
        return BiomeProviderEmptiness.allowedBiomes;
    }
    
    public Biome func_180631_a(final BlockPos pos) {
        return this.func_180300_a(pos, null);
    }
    
    public Biome func_180300_a(final BlockPos pos, final Biome defaultBiome) {
        return this.cache.func_180284_a(pos.func_177958_n(), pos.func_177952_p(), defaultBiome);
    }
    
    public Biome[] func_76937_a(Biome[] biomes, final int x, final int z, final int width, final int height) {
        IntCache.func_76446_a();
        if (biomes == null || biomes.length < width * height) {
            biomes = new Biome[width * height];
        }
        final int[] ids = this.biomeGen.func_75904_a(x, z, width, height);
        for (int i = 0; i < width * height; ++i) {
            if (ids[i] >= 0 && ids[i] <= Biome.field_185377_q.func_148742_b().size()) {
                biomes[i] = Biome.func_150568_d(ids[i]);
            }
            else {
                biomes[i] = TABiomes.EMPTINESS;
            }
        }
        return biomes;
    }
    
    public Biome[] func_76933_b(@Nullable final Biome[] oldBiomeList, final int x, final int z, final int width, final int depth) {
        return this.func_76931_a(oldBiomeList, x, z, width, depth, true);
    }
    
    public Biome[] func_76931_a(@Nullable Biome[] biomes, final int x, final int z, final int width, final int height, final boolean cacheFlag) {
        IntCache.func_76446_a();
        if (biomes == null || biomes.length < width * height) {
            biomes = new Biome[width * height];
        }
        if (cacheFlag && width == 16 && height == 16 && (x & 0xF) == 0x0 && (z & 0xF) == 0x0) {
            final Biome[] cached = this.cache.func_76839_e(x, z);
            System.arraycopy(cached, 0, biomes, 0, width * height);
            return biomes;
        }
        final int[] ids = this.indexGen.func_75904_a(x, z, width, height);
        for (int i = 0; i < width * height; ++i) {
            if (ids[i] >= 0 && ids[i] <= Biome.field_185377_q.func_148742_b().size()) {
                biomes[i] = Biome.func_150568_d(ids[i]);
            }
            else {
                biomes[i] = TABiomes.EMPTINESS;
            }
        }
        return biomes;
    }
    
    public boolean func_76940_a(final int x, final int z, final int radius, final List<Biome> allowed) {
        IntCache.func_76446_a();
        final int xMin = x - radius >> 2;
        final int zMin = z - radius >> 2;
        final int xMax = x + radius >> 2;
        final int zMax = z + radius >> 2;
        final int width = xMax - xMin + 1;
        final int height = zMax - zMin + 1;
        final int[] ids = this.biomeGen.func_75904_a(xMin, zMin, width, height);
        for (int i = 0; i < width * height; ++i) {
            final Biome biome = Biome.func_150568_d(ids[i]);
            if (!allowed.contains(biome)) {
                return false;
            }
        }
        return true;
    }
    
    public BlockPos func_180630_a(final int x, final int z, final int radius, final List<Biome> biomes, final Random random) {
        IntCache.func_76446_a();
        final int xMin = x - radius >> 2;
        final int zMin = z - radius >> 2;
        final int xMax = x + radius >> 2;
        final int zMax = z + radius >> 2;
        final int width = xMax - xMin + 1;
        final int height = zMax - zMin + 1;
        final int[] ids = this.biomeGen.func_75904_a(xMin, zMin, width, height);
        BlockPos ret = null;
        int counter = 0;
        for (int i = 0; i < width * height; ++i) {
            final int bX = xMin + i % width << 2;
            final int bZ = zMin + i / height << 2;
            final Biome biome = Biome.func_150568_d(ids[i]);
            if (biomes.contains(biome) && (ret == null || random.nextInt(counter + 1) == 0)) {
                ret = new BlockPos(bX, 0, bZ);
                ++counter;
            }
        }
        return ret;
    }
    
    public void func_76938_b() {
        this.cache.func_76838_a();
    }
    
    static {
        BiomeProviderEmptiness.allowedBiomes.clear();
        BiomeProviderEmptiness.allowedBiomes.add(TABiomes.EMPTINESS);
        BiomeProviderEmptiness.allowedBiomes.add(TABiomes.TAINTED_LANDS);
        BiomeProviderEmptiness.allowedBiomes.add(TABiomes.EMPTINESS_HIGHLANDS);
    }
}
