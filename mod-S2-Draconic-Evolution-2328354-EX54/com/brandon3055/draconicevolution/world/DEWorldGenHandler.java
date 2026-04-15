// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.world;

import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.ChunkPos;
import java.util.ArrayDeque;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.event.world.ChunkDataEvent;
import com.google.common.base.Predicate;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.brandonscore.lib.PairXZ;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.DraconiumOre;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.brandon3055.draconicevolution.DEConfig;
import java.util.HashSet;
import net.minecraftforge.fml.common.IWorldGenerator;

public class DEWorldGenHandler implements IWorldGenerator
{
    public static DEWorldGenHandler instance;
    private static String DATA_TAG;
    private static HashSet<ChunkReference> retroGenerating;
    
    public static void initialize() {
        if (DEConfig.worldGenEnabled) {
            GameRegistry.registerWorldGenerator((IWorldGenerator)DEWorldGenHandler.instance, 0);
            MinecraftForge.EVENT_BUS.register((Object)DEWorldGenHandler.instance);
            if (DEConfig.enableRetroGen) {
                MinecraftForge.EVENT_BUS.register((Object)new WorldTickHandler());
            }
        }
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        this.addOreGen(random, chunkX, chunkZ, world);
    }
    
    public void addOreGen(final Random random, final int chunkX, final int chunkZ, final World world) {
        switch (world.field_73011_w.getDimension()) {
            case 0: {
                if (!DEConfig.disableOreSpawnOverworld) {
                    this.addOreSpawn(DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)DraconiumOre.EnumType.NORMAL), Blocks.field_150348_b.func_176223_P(), world, random, chunkX * 16, chunkZ * 16, 6, 10, 2, 2, 8);
                    break;
                }
                break;
            }
            case 1: {
                final int actualX = chunkX * 16;
                final int actualZ = chunkZ * 16;
                final int x1 = actualX + random.nextInt(16);
                final int y = 20 + random.nextInt(170);
                final int z1 = actualZ + random.nextInt(16);
                if (DEConfig.generateEnderComets && Math.sqrt(actualX * actualX + actualZ * actualZ) > 200.0 && random.nextInt(Math.max(1, DEConfig.cometRarity)) == 0) {
                    new WorldGenEnderComet().func_180709_b(world, random, new BlockPos(actualX + 8, y, actualZ + 8));
                }
                if (DEConfig.generateChaosIslands) {
                    ChaosWorldGenHandler.generateChunk(world, chunkX, chunkZ, null, random);
                }
                if (!DEConfig.disableOreSpawnEnd) {
                    this.addOreSpawn(DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)DraconiumOre.EnumType.END), Blocks.field_150377_bs.func_176223_P(), world, random, actualX, actualZ, 4, 5, 10, 1, 70);
                    break;
                }
                break;
            }
            case -1: {
                if (!DEConfig.disableOreSpawnNether) {
                    this.addOreSpawn(DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)DraconiumOre.EnumType.NETHER), Blocks.field_150424_aL.func_176223_P(), world, random, chunkX * 16, chunkZ * 16, 5, 7, 5, 1, 125);
                    break;
                }
                break;
            }
            default: {
                for (final Integer i : DEConfig.oreGenDimentionBlacklist) {
                    if (i == world.field_73011_w.getDimension()) {
                        return;
                    }
                }
                this.addOreSpawn(DEFeatures.draconiumOre.func_176223_P().func_177226_a((IProperty)DraconiumOre.ORE_TYPE, (Comparable)DraconiumOre.EnumType.NORMAL), Blocks.field_150348_b.func_176223_P(), world, random, chunkX * 16, chunkZ * 16, 3, 4, 2, 2, 8);
                break;
            }
        }
    }
    
    public void addOreSpawn(final IBlockState block, final IBlockState baseBlock, final World world, final Random random, final int chunkXPos, final int chunkZPos, final int minVainSize, final int maxVainSize, final int chancesToSpawn, final int minY, final int maxY) {
        for (int i = 0; i < chancesToSpawn; ++i) {
            final int posX = chunkXPos + random.nextInt(16);
            final int posY = minY + random.nextInt(maxY - minY);
            final int posZ = chunkZPos + random.nextInt(16);
            new WorldGenMinable(block, minVainSize + random.nextInt(maxVainSize - minVainSize), (Predicate)BlockMatcher.func_177642_a(baseBlock.func_177230_c())).func_180709_b(world, random, new BlockPos(posX, posY, posZ));
        }
    }
    
    @SubscribeEvent
    public void chunkLoadEvent(final ChunkDataEvent.Load event) {
        final int dim = event.getWorld().field_73011_w.getDimension();
        final NBTTagCompound tag = event.getData().func_74775_l(DEWorldGenHandler.DATA_TAG);
        if (tag.func_74767_n("Generated") || tag.func_74767_n("Loaded")) {
            return;
        }
        tag.func_74757_a("Loaded", true);
        event.getData().func_74782_a(DEWorldGenHandler.DATA_TAG, (NBTBase)tag);
        if (event.getChunk().func_76606_c(0, 128) && dim != 1) {
            return;
        }
        if (DEConfig.enableRetroGen) {
            ArrayDeque<ChunkPos> chunks = (ArrayDeque<ChunkPos>)WorldTickHandler.chunksToGen.get(dim);
            if (chunks == null) {
                WorldTickHandler.chunksToGen.put(dim, (Object)new ArrayDeque(128));
                chunks = (ArrayDeque)WorldTickHandler.chunksToGen.get(dim);
            }
            if (chunks != null) {
                chunks.addLast(new ChunkPos(event.getChunk().field_76635_g, event.getChunk().field_76647_h));
                DEWorldGenHandler.retroGenerating.add(new ChunkReference(dim, event.getChunk().field_76635_g, event.getChunk().field_76647_h));
                WorldTickHandler.chunksToGen.put(dim, (Object)chunks);
            }
        }
    }
    
    public void retroGenComplete(final int dim, final int chunkX, final int chunkZ) {
        DEWorldGenHandler.retroGenerating.remove(new ChunkReference(dim, chunkX, chunkZ));
    }
    
    @SubscribeEvent
    public void chunkSaveEvent(final ChunkDataEvent.Save event) {
        final NBTTagCompound genTag = event.getData().func_74775_l(DEWorldGenHandler.DATA_TAG);
        if (!DEWorldGenHandler.retroGenerating.contains(new ChunkReference(event.getWorld().field_73011_w.getDimension(), event.getChunk().field_76635_g, event.getChunk().field_76647_h))) {
            genTag.func_74757_a("Generated", true);
        }
        genTag.func_82580_o("Loaded");
        event.getData().func_74782_a(DEWorldGenHandler.DATA_TAG, (NBTBase)genTag);
    }
    
    static {
        DEWorldGenHandler.instance = new DEWorldGenHandler();
        DEWorldGenHandler.DATA_TAG = "DEWorldGen";
        DEWorldGenHandler.retroGenerating = new HashSet<ChunkReference>();
    }
    
    private static class ChunkReference
    {
        public final int dimension;
        public final int xPos;
        public final int zPos;
        
        public ChunkReference(final int dim, final int x, final int z) {
            this.dimension = dim;
            this.xPos = x;
            this.zPos = z;
        }
        
        @Override
        public int hashCode() {
            return this.xPos * 43 + this.zPos * 3 + this.dimension;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o != null && o.getClass() == this.getClass()) {
                final ChunkReference other = (ChunkReference)o;
                return other.dimension == this.dimension && other.xPos == this.xPos && other.zPos == this.zPos;
            }
            if (o instanceof Chunk) {
                final Chunk other2 = (Chunk)o;
                return this.xPos == other2.field_76635_g && this.zPos == other2.field_76647_h && this.dimension == other2.func_177412_p().field_73011_w.getDimension();
            }
            return false;
        }
    }
}
