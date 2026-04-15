// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.apache.logging.log4j.LogManager;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EnumCreatureType;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.world.MinecraftException;
import java.io.IOException;
import net.minecraft.world.World;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.util.math.ChunkPos;
import java.util.Collection;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import com.google.common.collect.Sets;
import java.lang.reflect.Field;
import net.minecraft.world.chunk.Chunk;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.gen.IChunkGenerator;
import java.util.Set;
import org.apache.logging.log4j.Logger;
import net.minecraft.world.chunk.IChunkProvider;

public class ChunkProviderFake implements IChunkProvider
{
    private static final Logger LOGGER;
    private final Set<Long> droppedChunksSet;
    public final IChunkGenerator chunkGenerator;
    public final IChunkLoader chunkLoader;
    public final Long2ObjectMap<Chunk> id2ChunkMap;
    public final CreativeWorld worldObj;
    private Set<Long> loadingChunks;
    private static Field loadedChunk;
    
    public ChunkProviderFake(final CreativeWorld worldObjIn, final IChunkLoader chunkLoaderIn, final IChunkGenerator chunkGeneratorIn) {
        this.droppedChunksSet = Sets.newHashSet();
        this.id2ChunkMap = (Long2ObjectMap<Chunk>)new Long2ObjectOpenHashMap(8192);
        this.loadingChunks = Sets.newHashSet();
        this.worldObj = worldObjIn;
        this.chunkLoader = chunkLoaderIn;
        this.chunkGenerator = chunkGeneratorIn;
    }
    
    public Collection<Chunk> getLoadedChunks() {
        return (Collection<Chunk>)this.id2ChunkMap.values();
    }
    
    public void unload(final Chunk chunkIn) {
        if (this.worldObj.field_73011_w.func_186056_c(chunkIn.field_76635_g, chunkIn.field_76647_h)) {
            this.droppedChunksSet.add(ChunkPos.func_77272_a(chunkIn.field_76635_g, chunkIn.field_76647_h));
            if (this.markLoaded()) {
                chunkIn.func_177417_c(false);
            }
        }
    }
    
    public boolean markLoaded() {
        return true;
    }
    
    public void unloadAllChunks() {
        for (final Chunk chunk : this.id2ChunkMap.values()) {
            this.unload(chunk);
        }
    }
    
    @Nullable
    public Chunk func_186026_b(final int x, final int z) {
        final long i = ChunkPos.func_77272_a(x, z);
        final Chunk chunk = (Chunk)this.id2ChunkMap.get(i);
        if (!this.worldObj.field_72995_K || chunk == null || this.markLoaded()) {}
        return chunk;
    }
    
    @Nullable
    public Chunk loadChunk(final int x, final int z) {
        return this.loadChunk(x, z, null);
    }
    
    @Nullable
    public Chunk loadChunk(final int x, final int z, final Runnable runnable) {
        Chunk chunk = this.func_186026_b(x, z);
        if (chunk == null) {
            final long pos = ChunkPos.func_77272_a(x, z);
            chunk = this.loadChunkFromFile(x, z);
            this.id2ChunkMap.put(ChunkPos.func_77272_a(x, z), (Object)chunk);
        }
        return chunk;
    }
    
    public Chunk func_186025_d(final int x, final int z) {
        Chunk chunk = this.loadChunk(x, z);
        if (chunk == null) {
            final long i = ChunkPos.func_77272_a(x, z);
            try {
                chunk = this.chunkGenerator.func_185932_a(x, z);
            }
            catch (final Throwable throwable) {
                final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Exception generating new chunk");
                final CrashReportCategory crashreportcategory = crashreport.func_85058_a("Chunk to be generated");
                crashreportcategory.func_71507_a("Location", (Object)String.format("%d,%d", x, z));
                crashreportcategory.func_71507_a("Position hash", (Object)i);
                crashreportcategory.func_71507_a("Generator", (Object)this.chunkGenerator);
                throw new ReportedException(crashreport);
            }
            this.id2ChunkMap.put(i, (Object)chunk);
            chunk.func_76631_c();
            chunk.func_186030_a((IChunkProvider)this, this.chunkGenerator);
        }
        return chunk;
    }
    
    @Nullable
    private Chunk loadChunkFromFile(final int x, final int z) {
        try {
            final Chunk chunk = this.chunkLoader.func_75815_a((World)this.worldObj, x, z);
            if (chunk != null) {
                chunk.func_177432_b(this.worldObj.func_82737_E());
            }
            ChunkProviderFake.loadedChunk.setBoolean(chunk, true);
            return chunk;
        }
        catch (final Exception exception) {
            ChunkProviderFake.LOGGER.error("Couldn't load chunk", (Throwable)exception);
            return null;
        }
    }
    
    private void saveChunkExtraData(final Chunk chunkIn) {
        try {
            this.chunkLoader.func_75819_b((World)this.worldObj, chunkIn);
        }
        catch (final Exception exception) {
            ChunkProviderFake.LOGGER.error("Couldn't save entities", (Throwable)exception);
        }
    }
    
    private void saveChunkData(final Chunk chunkIn) {
        try {
            chunkIn.func_177432_b(this.worldObj.func_82737_E());
            this.chunkLoader.func_75816_a((World)this.worldObj, chunkIn);
        }
        catch (final IOException ioexception) {
            ChunkProviderFake.LOGGER.error("Couldn't save chunk", (Throwable)ioexception);
        }
        catch (final MinecraftException minecraftexception) {
            ChunkProviderFake.LOGGER.error("Couldn't save chunk; already in use by another instance of Minecraft?", (Throwable)minecraftexception);
        }
    }
    
    public boolean saveChunks(final boolean p_186027_1_) {
        int i = 0;
        final List<Chunk> list = Lists.newArrayList((Iterable)this.id2ChunkMap.values());
        for (int j = 0; j < list.size(); ++j) {
            final Chunk chunk = list.get(j);
            if (p_186027_1_) {
                this.saveChunkExtraData(chunk);
            }
            if (chunk.func_76601_a(p_186027_1_)) {
                this.saveChunkData(chunk);
                chunk.func_177427_f(false);
                if (++i == 24 && !p_186027_1_) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean unloadQueuedChunks() {
        return false;
    }
    
    public boolean canSave() {
        return false;
    }
    
    public String func_73148_d() {
        return "ServerChunkCache: " + this.id2ChunkMap.size() + " Drop: " + this.droppedChunksSet.size();
    }
    
    public List<Biome.SpawnListEntry> getPossibleCreatures(final EnumCreatureType creatureType, final BlockPos pos) {
        return this.chunkGenerator.func_177458_a(creatureType, pos);
    }
    
    @Nullable
    public BlockPos getStrongholdGen(final World worldIn, final String structureName, final BlockPos position, final boolean p_180513_4_) {
        return this.chunkGenerator.func_180513_a(worldIn, structureName, position, p_180513_4_);
    }
    
    public int getLoadedChunkCount() {
        return this.id2ChunkMap.size();
    }
    
    public boolean chunkExists(final int x, final int z) {
        return this.id2ChunkMap.containsKey(ChunkPos.func_77272_a(x, z));
    }
    
    public boolean func_191062_e(final int p_191062_1_, final int p_191062_2_) {
        return this.id2ChunkMap.containsKey(ChunkPos.func_77272_a(p_191062_1_, p_191062_2_)) || this.chunkLoader.func_191063_a(p_191062_1_, p_191062_2_);
    }
    
    public boolean func_73156_b() {
        return false;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        ChunkProviderFake.loadedChunk = ReflectionHelper.findField((Class)Chunk.class, new String[] { "loaded", "field_76636_d" });
    }
}
