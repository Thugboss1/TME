// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.gen;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Iterator;
import com.zeitheron.hammercore.world.data.IChunkData;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import java.util.Random;
import com.zeitheron.hammercore.world.data.PerChunkDataManager;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import net.minecraftforge.fml.common.Loader;
import java.util.Set;
import net.minecraftforge.fml.common.IWorldGenerator;
import java.util.Map;
import java.util.List;
import com.zeitheron.hammercore.annotations.MCFBus;

@MCFBus
public class WorldRetroGen
{
    private static final List<String> mods;
    private static final Map<String, List<IWorldGenerator>> generators;
    private static final List<IWorldGenFeature> features;
    private static final Set<String> populating;
    
    public static void addWorldGenerator(final IWorldGenerator gen) {
        final String mod = Loader.instance().activeModContainer().getModId();
        if (!WorldRetroGen.mods.contains(mod)) {
            WorldRetroGen.mods.add(mod);
        }
        List<IWorldGenerator> gens = WorldRetroGen.generators.get(mod);
        if (gens == null) {
            WorldRetroGen.generators.put(mod, gens = new ArrayList<IWorldGenerator>());
        }
        gens.add(gen);
    }
    
    public static void addWorldFeature(final IWorldGenFeature gen) {
        final String mod = Loader.instance().activeModContainer().getModId();
        if (!WorldRetroGen.mods.contains(mod)) {
            WorldRetroGen.mods.add(mod);
        }
        if (gen.getRegistryName() == null) {
            gen.setRegistryName(new ResourceLocation(mod, gen.getClass().getName()));
        }
        WorldRetroGen.features.add(gen);
    }
    
    public static void generateChunk(final Chunk c) {
        final String key = PerChunkDataManager.build(c);
        if (WorldRetroGen.populating.contains(key)) {
            return;
        }
        WorldRetroGen.populating.add(key);
        final Random random = new Random(c.func_177412_p().func_72905_C());
        final long xSeed = random.nextLong() >> 3;
        final long zSeed = random.nextLong() >> 3;
        final long chunkSeed = xSeed * c.field_76635_g + zSeed * c.field_76647_h ^ c.func_177412_p().func_72905_C();
        IChunkGenerator cgen = null;
        final IChunkData retrogen = PerChunkDataManager.getData(c);
        for (final String mod : WorldRetroGen.mods) {
            final List<IWorldGenerator> gens = WorldRetroGen.generators.get(mod);
            if (!retrogen.getRetrogenList1().contains(mod)) {
                retrogen.getRetrogenList1().add(mod);
                random.setSeed(chunkSeed);
                if (gens == null) {
                    continue;
                }
                for (final IWorldGenerator igen : gens) {
                    if (cgen == null) {
                        cgen = c.func_177412_p().field_73011_w.func_186060_c();
                    }
                    igen.generate(random, c.field_76635_g, c.field_76647_h, c.func_177412_p(), cgen, c.func_177412_p().func_72863_F());
                }
            }
        }
        random.setSeed(chunkSeed);
        for (final IWorldGenFeature feat : WorldRetroGen.features) {
            if (!retrogen.getRetrogenList2().contains(feat.getRegistryName().toString())) {
                retrogen.getRetrogenList2().add(feat.getRegistryName().toString());
                final ChunkPos cp = new ChunkPos(c.field_76635_g, c.field_76647_h);
                for (int i = 0; i < random.nextInt(feat.getMaxChances(c.func_177412_p(), cp, random)); ++i) {
                    final int genX = random.nextInt(16) + c.field_76635_g * 16;
                    final int genZ = random.nextInt(16) + c.field_76647_h * 16;
                    BlockPos pos = new BlockPos(genX, 0, genZ);
                    final int minY = feat.getMinY(c.func_177412_p(), pos, random);
                    final int yDelta = feat.getMaxY(c.func_177412_p(), pos, random) - minY;
                    pos = new BlockPos(genX, random.nextInt(yDelta) + minY, genZ);
                    feat.generate(c.func_177412_p(), pos, random);
                }
            }
        }
        WorldRetroGen.populating.remove(key);
    }
    
    static {
        mods = new ArrayList<String>();
        generators = new HashMap<String, List<IWorldGenerator>>();
        features = new LinkedList<IWorldGenFeature>();
        populating = new HashSet<String>();
    }
}
