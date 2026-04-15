// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.world;

import net.minecraft.util.math.BlockPos;
import com.google.common.base.Predicate;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenMinable;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.world.ChunkDataEvent;
import java.util.Iterator;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.ChunkPos;
import com.google.common.collect.ArrayListMultimap;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraftforge.fml.common.IWorldGenerator;

public class IEWorldGen implements IWorldGenerator
{
    public static ArrayList<OreGen> orespawnList;
    public static ArrayList<Integer> oreDimBlacklist;
    public static HashMap<String, Boolean> retrogenMap;
    public static ArrayListMultimap<Integer, ChunkPos> retrogenChunks;
    
    public static OreGen addOreGen(final String name, final IBlockState state, final int maxVeinSize, final int minY, final int maxY, final int chunkOccurence, final int weight) {
        final OreGen gen = new OreGen(name, state, maxVeinSize, Blocks.field_150348_b, minY, maxY, chunkOccurence, weight);
        IEWorldGen.orespawnList.add(gen);
        return gen;
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        this.generateOres(random, chunkX, chunkZ, world, true);
    }
    
    public void generateOres(final Random random, final int chunkX, final int chunkZ, final World world, final boolean newGeneration) {
        if (!IEWorldGen.oreDimBlacklist.contains(world.field_73011_w.getDimension())) {
            for (final OreGen gen : IEWorldGen.orespawnList) {
                if (newGeneration || IEWorldGen.retrogenMap.get("retrogen_" + gen.name)) {
                    gen.generate(world, random, chunkX * 16, chunkZ * 16);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void chunkSave(final ChunkDataEvent.Save event) {
        final NBTTagCompound nbt = new NBTTagCompound();
        event.getData().func_74782_a("ImmersiveEngineering", (NBTBase)nbt);
        nbt.func_74757_a(Config.IEConfig.Ores.retrogen_key, true);
    }
    
    @SubscribeEvent
    public void chunkLoad(final ChunkDataEvent.Load event) {
        final int dimension = event.getWorld().field_73011_w.getDimension();
        if (!event.getData().func_74775_l("ImmersiveEngineering").func_74764_b(Config.IEConfig.Ores.retrogen_key) && (Config.IEConfig.Ores.retrogen_copper || Config.IEConfig.Ores.retrogen_bauxite || Config.IEConfig.Ores.retrogen_lead || Config.IEConfig.Ores.retrogen_silver || Config.IEConfig.Ores.retrogen_nickel || Config.IEConfig.Ores.retrogen_uranium)) {
            if (Config.IEConfig.Ores.retrogen_log_flagChunk) {
                IELogger.info((Object)("Chunk " + event.getChunk().func_76632_l() + " has been flagged for Ore RetroGeneration by IE."));
            }
            IEWorldGen.retrogenChunks.put((Object)dimension, (Object)event.getChunk().func_76632_l());
        }
    }
    
    @SubscribeEvent
    public void serverWorldTick(final TickEvent.WorldTickEvent event) {
        if (event.side == Side.CLIENT || event.phase == TickEvent.Phase.START) {
            return;
        }
        final int dimension = event.world.field_73011_w.getDimension();
        int counter = 0;
        List<ChunkPos> chunks = IEWorldGen.retrogenChunks.get((Object)dimension);
        if (chunks != null && chunks.size() > 0) {
            for (int i = 0; i < 2; ++i) {
                chunks = IEWorldGen.retrogenChunks.get((Object)dimension);
                if (chunks == null) {
                    break;
                }
                if (chunks.size() <= 0) {
                    break;
                }
                ++counter;
                final ChunkPos loc = chunks.get(0);
                final long worldSeed = event.world.func_72905_C();
                final Random fmlRandom = new Random(worldSeed);
                final long xSeed = fmlRandom.nextLong() >> 3;
                final long zSeed = fmlRandom.nextLong() >> 3;
                fmlRandom.setSeed(xSeed * loc.field_77276_a + zSeed * loc.field_77275_b ^ worldSeed);
                this.generateOres(fmlRandom, loc.field_77276_a, loc.field_77275_b, event.world, false);
                chunks.remove(0);
            }
        }
        if (counter > 0 && Config.IEConfig.Ores.retrogen_log_remaining) {
            IELogger.info((Object)("Retrogen was performed on " + counter + " Chunks, " + Math.max(0, chunks.size()) + " chunks remaining"));
        }
    }
    
    static {
        IEWorldGen.orespawnList = new ArrayList<OreGen>();
        IEWorldGen.oreDimBlacklist = new ArrayList<Integer>();
        IEWorldGen.retrogenMap = new HashMap<String, Boolean>();
        IEWorldGen.retrogenChunks = (ArrayListMultimap<Integer, ChunkPos>)ArrayListMultimap.create();
    }
    
    public static class OreGen
    {
        String name;
        WorldGenMinable mineableGen;
        int minY;
        int maxY;
        int chunkOccurence;
        int weight;
        
        public OreGen(final String name, final IBlockState state, final int maxVeinSize, final Block replaceTarget, final int minY, final int maxY, final int chunkOccurence, final int weight) {
            this.name = name;
            this.mineableGen = new WorldGenMinable(state, maxVeinSize, (Predicate)BlockMatcher.func_177642_a(replaceTarget));
            this.minY = minY;
            this.maxY = maxY;
            this.chunkOccurence = chunkOccurence;
            this.weight = weight;
        }
        
        public void generate(final World world, final Random rand, final int x, final int z) {
            for (int i = 0; i < this.chunkOccurence; ++i) {
                if (rand.nextInt(100) < this.weight) {
                    final BlockPos pos = new BlockPos(x + rand.nextInt(16), this.minY + rand.nextInt(this.maxY - this.minY), z + rand.nextInt(16));
                    this.mineableGen.func_180709_b(world, rand, pos);
                }
            }
        }
    }
}
