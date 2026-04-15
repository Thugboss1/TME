// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.IChunkGenerator;
import com.rwtema.extrautils2.dimensions.workhousedim.WorldProviderSpecialDim;
import javax.annotation.Nonnull;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.gen.ChunkGeneratorHell;
import net.minecraft.world.gen.ChunkGeneratorEnd;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.datastructures.FieldSetter;

public class SpecialDimCompat
{
    public static final FieldSetter<World, WorldProvider> providerFieldSetter;
    public static final FieldSetter<ChunkGeneratorEnd, World> endWorldFieldSetter;
    public static final FieldSetter<ChunkGeneratorHell, World> hellWorldFieldSetter;
    public static ChunkGeneratorEnd tempEnd;
    public static ChunkGeneratorHell tempHell;
    public static WorldProviderHell providerHell;
    public static WorldProviderEnd providerEnd;
    
    @Nonnull
    public static Object getEndGenerator(final Biome targetBiome, final WorldServer world) {
        ChunkGeneratorEnd generator = SpecialDimCompat.tempEnd;
        if (generator == null) {
            generator = (SpecialDimCompat.tempEnd = CompatHelper.getChunkProviderEnd(world));
        }
        else {
            SpecialDimCompat.endWorldFieldSetter.apply(generator, (World)world);
        }
        SpecialDimCompat.providerEnd.func_76558_a((World)world);
        SpecialDimCompat.providerEnd.setDimension(1);
        SpecialDimCompat.providerFieldSetter.apply((World)world, (WorldProvider)SpecialDimCompat.providerEnd);
        return generator;
    }
    
    public static void clearEndData(final WorldServer world, final WorldProvider provider) {
        WorldProviderSpecialDim.isEnd = false;
        SpecialDimCompat.endWorldFieldSetter.apply(SpecialDimCompat.tempEnd, null);
        SpecialDimCompat.providerFieldSetter.apply((World)world, provider);
    }
    
    @Nonnull
    public static IChunkGenerator getNetherGen(final Biome targetBiome, final WorldServer world) {
        ChunkGeneratorHell generator = SpecialDimCompat.tempHell;
        if (generator == null) {
            final int seaLevel = world.func_181545_F();
            generator = new ChunkGeneratorHell(world, true, world.func_72905_C()) {
                @Nonnull
                public Chunk func_185932_a(final int x, final int z) {
                    final Chunk chunk = super.func_185932_a(x, z);
                    for (final ExtendedBlockStorage extendedBlockStorage : chunk.func_76587_i()) {
                        if (extendedBlockStorage != null && extendedBlockStorage.func_76661_k() == null) {
                            extendedBlockStorage.func_76659_c(new NibbleArray());
                        }
                    }
                    return chunk;
                }
            };
            world.func_181544_b(seaLevel);
            SpecialDimCompat.tempHell = generator;
        }
        else {
            SpecialDimCompat.hellWorldFieldSetter.apply(generator, (World)world);
        }
        SpecialDimCompat.providerHell.func_76558_a((World)world);
        SpecialDimCompat.providerHell.setDimension(-1);
        SpecialDimCompat.providerFieldSetter.apply((World)world, (WorldProvider)SpecialDimCompat.providerHell);
        return (IChunkGenerator)generator;
    }
    
    public static void clearNetherData(final WorldServer world, final WorldProvider provider) {
        WorldProviderSpecialDim.isNether = false;
        SpecialDimCompat.hellWorldFieldSetter.apply(SpecialDimCompat.tempHell, null);
        SpecialDimCompat.providerFieldSetter.apply((World)world, provider);
    }
    
    public static void populate(final Chunk chunk, final Object generator) {
        ((IChunkGenerator)generator).func_185931_b(chunk.field_76635_g, chunk.field_76647_h);
        GameRegistry.generateWorld(chunk.field_76635_g, chunk.field_76647_h, chunk.func_177412_p(), (IChunkGenerator)generator, chunk.func_177412_p().func_72863_F());
    }
    
    static {
        providerFieldSetter = new FieldSetter<World, WorldProvider>(World.class, new String[] { "field_73011_w", "provider" });
        endWorldFieldSetter = new FieldSetter<ChunkGeneratorEnd, World>(ChunkGeneratorEnd.class, new String[] { "field_73230_p", "world", "worldObj" });
        hellWorldFieldSetter = new FieldSetter<ChunkGeneratorHell, World>(ChunkGeneratorHell.class, new String[] { "field_185952_n", "world", "worldObj" });
        SpecialDimCompat.tempEnd = null;
        SpecialDimCompat.tempHell = null;
        SpecialDimCompat.providerHell = (WorldProviderHell)DimensionManager.createProviderFor(-1);
        SpecialDimCompat.providerEnd = (WorldProviderEnd)DimensionManager.createProviderFor(1);
    }
}
