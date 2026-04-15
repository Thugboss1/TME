// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.workhousedim;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.chunk.Chunk;
import javax.annotation.Nonnull;
import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.world.gen.FlatLayerInfo;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.World;
import com.rwtema.extrautils2.compatibility.ChunkProviderFlatCompat;

public class ChunkProviderSpecialDim extends ChunkProviderFlatCompat
{
    public ChunkProviderSpecialDim(final World worldIn) {
        super(worldIn, 0L, true, getDefaultInfo());
    }
    
    public static String getDefaultInfo() {
        final FlatGeneratorInfo flatgeneratorinfo = getDefaultFlatInfo();
        return flatgeneratorinfo.toString();
    }
    
    @Nonnull
    public static FlatGeneratorInfo getDefaultFlatInfo() {
        final FlatGeneratorInfo flatgeneratorinfo = new FlatGeneratorInfo();
        flatgeneratorinfo.func_82647_a(Biome.func_185362_a(Biomes.field_150580_W));
        flatgeneratorinfo.func_82650_c().add(new FlatLayerInfo(1, Blocks.field_150357_h));
        flatgeneratorinfo.func_82650_c().add(new FlatLayerInfo(60, Blocks.field_150348_b));
        flatgeneratorinfo.func_82650_c().add(new FlatLayerInfo(3, Blocks.field_150346_d));
        flatgeneratorinfo.func_82650_c().add(new FlatLayerInfo(1, (Block)Blocks.field_150349_c));
        flatgeneratorinfo.func_82644_b().put("dungeon", Maps.newHashMap());
        flatgeneratorinfo.func_82644_b().put("decoration", Maps.newHashMap());
        flatgeneratorinfo.func_82645_d();
        return flatgeneratorinfo;
    }
    
    @Nonnull
    public Chunk func_185932_a(final int x, final int z) {
        final Chunk chunk = super.func_185932_a(x, z);
        chunk.func_177446_d(true);
        return chunk;
    }
    
    @Nonnull
    public List<Biome.SpawnListEntry> func_177458_a(@Nonnull final EnumCreatureType creatureType, @Nonnull final BlockPos pos) {
        return (List<Biome.SpawnListEntry>)ImmutableList.of();
    }
}
