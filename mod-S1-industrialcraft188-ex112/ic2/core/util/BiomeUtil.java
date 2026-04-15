// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class BiomeUtil
{
    public static Biome getOriginalBiome(final World world, final BlockPos pos) {
        return world.func_72959_q().func_180300_a(pos, Biomes.field_76772_c);
    }
    
    public static Biome getBiome(final World world, final BlockPos pos) {
        return world.func_180494_b(pos);
    }
    
    public static void setBiome(final World world, final BlockPos pos, final Biome biome) {
        final byte[] biomeArray = world.func_175726_f(pos).func_76605_m();
        final int index = (pos.func_177952_p() & 0xF) << 4 | (pos.func_177958_n() & 0xF);
        biomeArray[index] = (byte)Biome.func_185362_a(biome);
    }
    
    public static int getBiomeTemperature(final World world, final BlockPos pos) {
        final Biome biome = getBiome(world, pos);
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.HOT)) {
            return 45;
        }
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.COLD)) {
            return 0;
        }
        return 25;
    }
}
