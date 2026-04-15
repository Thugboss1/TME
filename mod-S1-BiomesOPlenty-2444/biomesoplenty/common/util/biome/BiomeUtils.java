// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.biome;

import javax.annotation.Nullable;
import net.minecraft.world.biome.BiomeProvider;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.google.common.collect.Sets;
import com.google.common.base.Optional;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.world.gen.ChunkGeneratorSettings;
import biomesoplenty.common.world.BOPWorldSettings;
import biomesoplenty.common.world.WorldTypeBOP;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Function;

public class BiomeUtils
{
    private static final Function<ResourceLocation, Pair<ResourceLocation, Biome>> MAPPING_FOR_LOCATION;
    
    public static int getBiomeSize(final World world) {
        final String generatorSettingsJson = world.func_72912_H().func_82571_y();
        if (world.func_175624_G() instanceof WorldTypeBOP) {
            return new BOPWorldSettings(generatorSettingsJson).biomeSize.getValue();
        }
        return ChunkGeneratorSettings.Factory.func_177865_a(generatorSettingsJson).func_177864_b().field_177780_G;
    }
    
    @Deprecated
    public static ResourceLocation getLocForBiome(final Biome biome) {
        return (ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome);
    }
    
    public static Biome getBiomeForLoc(final ResourceLocation location) {
        return (Biome)Biome.field_185377_q.func_82594_a((Object)location);
    }
    
    public static List<Biome> getRegisteredBiomes() {
        return Lists.newArrayList(Biome.field_185377_q.iterator());
    }
    
    public static BlockPos spiralOutwardsLookingForBiome(final World world, final Biome biomeToFind, final double startX, final double startZ) {
        final int sampleSpacing = 4 << getBiomeSize(world);
        final int maxDist = sampleSpacing * 100;
        return spiralOutwardsLookingForBiome(world, biomeToFind, startX, startZ, maxDist, sampleSpacing);
    }
    
    public static List<Biome> filterPresentBiomes(final Optional<Biome>... biomes) {
        return Lists.newArrayList(Optional.presentInstances((Iterable)Sets.newHashSet((Object[])biomes)));
    }
    
    public static BlockPos spiralOutwardsLookingForBiome(final World world, final Biome biomeToFind, final double startX, final double startZ, final int maxDist, final int sampleSpace) {
        if (maxDist <= 0 || sampleSpace <= 0) {
            throw new IllegalArgumentException("maxDist and sampleSpace must be positive");
        }
        final BiomeProvider chunkManager = world.func_72959_q();
        final double a = sampleSpace / Math.sqrt(3.141592653589793);
        final double b = 2.0 * Math.sqrt(3.141592653589793);
        double x = 0.0;
        double z = 0.0;
        double dist = 0.0;
        int n = 0;
        final String biomeName = (FMLCommonHandler.instance().getSide() == Side.CLIENT) ? biomeToFind.func_185359_l() : "biome";
        n = 0;
        while (dist < maxDist) {
            final double rootN = Math.sqrt(n);
            dist = a * rootN;
            x = startX + dist * Math.sin(b * rootN);
            z = startZ + dist * Math.cos(b * rootN);
            final Biome[] biomesAtSample = chunkManager.func_76931_a((Biome[])null, (int)x, (int)z, 1, 1, false);
            if (biomesAtSample[0] == biomeToFind) {
                BiomesOPlenty.logger.info("Found " + biomeName + " after " + n + " samples, spaced " + sampleSpace + " blocks apart at (" + (int)x + "," + (int)z + ") distance " + (int)dist);
                return new BlockPos((int)x, 0, (int)z);
            }
            ++n;
        }
        BiomesOPlenty.logger.info("Failed to find " + biomeName + " gave up after " + n + " samples, spaced " + sampleSpace + " blocks apart distance " + (int)dist);
        return null;
    }
    
    static {
        MAPPING_FOR_LOCATION = (Function)new Function<ResourceLocation, Pair<ResourceLocation, Biome>>() {
            @Nullable
            public Pair<ResourceLocation, Biome> apply(@Nullable final ResourceLocation input) {
                return (Pair<ResourceLocation, Biome>)Pair.of((Object)input, Biome.field_185377_q.func_82594_a((Object)input));
            }
        };
    }
}
