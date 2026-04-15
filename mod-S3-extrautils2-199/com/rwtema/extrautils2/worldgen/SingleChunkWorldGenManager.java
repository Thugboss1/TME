// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.worldgen;

import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraftforge.event.world.ChunkDataEvent;
import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.common.MinecraftForge;
import java.util.ArrayList;
import java.util.List;
import com.rwtema.extrautils2.compatibility.IWorldGeneratorCompat;

public class SingleChunkWorldGenManager implements IWorldGeneratorCompat
{
    public static SingleChunkWorldGenManager INSTANCE;
    public static ThreadLocal<Boolean> isRetrogen;
    List<SingleChunkGen> chunkGens;
    
    private SingleChunkWorldGenManager() {
        this.chunkGens = new ArrayList<SingleChunkGen>();
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public static void register(final SingleChunkGen singleChunkGen) {
        SingleChunkWorldGenManager.INSTANCE.chunkGens.add(singleChunkGen);
    }
    
    @Override
    public void gen(final Random random, final int chunkX, final int chunkZ, final World world, final Object chunkGenerator, final IChunkProvider chunkProvider) {
        final Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        SingleChunkWorldGenManager.isRetrogen.set(false);
        for (final SingleChunkGen chunkGen : this.chunkGens) {
            chunkGen.genChunk(chunk, chunkGenerator, random);
        }
    }
    
    @SubscribeEvent
    public void saveChunk(final ChunkDataEvent.Save event) {
        if (!event.getChunk().func_177419_t()) {
            return;
        }
        final NBTTagCompound data = event.getData();
        final NBTTagCompound tag = NBTHelper.getOrInitTagCompound(data, "XU2Generation");
        for (final SingleChunkGen chunkGen : this.chunkGens) {
            tag.func_74768_a(chunkGen.name, chunkGen.version);
        }
    }
    
    @SubscribeEvent
    public void loadChunk(final ChunkDataEvent.Load event) {
        final World world = event.getWorld();
        if (world.field_72995_K) {
            return;
        }
        long chunkSeed = -1L;
        final Chunk chunk = event.getChunk();
        Random random = null;
        Object chunkProvider = null;
        final NBTTagCompound data = event.getData();
        final NBTTagCompound tag = NBTHelper.getOrInitTagCompound(data, "XU2Generation");
        for (final SingleChunkGen chunkGen : this.chunkGens) {
            if (chunkGen != null) {
                if (tag.func_150297_b(chunkGen.name, 3)) {
                    final int v;
                    if ((v = tag.func_74762_e(chunkGen.name)) == chunkGen.version) {
                        continue;
                    }
                    if (!chunkGen.shouldRegenOldVersion(v)) {
                        continue;
                    }
                }
                if (chunkSeed == -1L) {
                    final long worldSeed = world.func_72905_C();
                    random = new Random(worldSeed);
                    final long xSeed = random.nextLong() >> 3;
                    final long zSeed = random.nextLong() >> 3;
                    chunkSeed = (xSeed * chunk.field_76635_g + zSeed * chunk.field_76647_h ^ worldSeed);
                    chunkProvider = ((WorldServer)world).func_72863_F().field_186029_c;
                }
                SingleChunkWorldGenManager.isRetrogen.set(true);
                random.setSeed(chunkSeed);
                chunkGen.genChunk(chunk, chunkProvider, random);
            }
        }
    }
    
    static {
        SingleChunkWorldGenManager.INSTANCE = new SingleChunkWorldGenManager();
        SingleChunkWorldGenManager.isRetrogen = new ThreadLocalBoolean(false);
    }
}
