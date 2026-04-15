// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.world;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.Chunk;
import java.util.HashMap;
import net.minecraft.world.World;

public abstract class WorldExtension
{
    public final World world;
    public HashMap<Chunk, ChunkExtension> chunkMap;
    
    public WorldExtension(final World world) {
        this.chunkMap = new HashMap<Chunk, ChunkExtension>();
        this.world = world;
    }
    
    public void load() {
    }
    
    public void unload() {
    }
    
    public void save() {
    }
    
    public void preTick() {
    }
    
    public void postTick() {
    }
    
    protected final void addChunk(final ChunkExtension extension) {
        this.chunkMap.put(extension.chunk, extension);
    }
    
    protected final void loadChunk(final Chunk chunk) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.load();
        }
    }
    
    protected final void unloadChunk(final Chunk chunk) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.unload();
        }
    }
    
    protected final void loadChunkData(final Chunk chunk, final NBTTagCompound tag) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.loadData(tag);
        }
    }
    
    protected final void saveChunkData(final Chunk chunk, final NBTTagCompound tag) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.saveData(tag);
        }
    }
    
    protected final void remChunk(final Chunk chunk) {
        this.chunkMap.remove(chunk);
    }
    
    protected final void watchChunk(final Chunk chunk, final EntityPlayerMP player) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.watchPlayer(player);
        }
    }
    
    protected final void unwatchChunk(final Chunk chunk, final EntityPlayerMP player) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.unwatchPlayer(player);
        }
    }
    
    protected final void sendChunkUpdates(final Chunk chunk) {
        final ChunkExtension extension = this.chunkMap.get(chunk);
        if (extension != null) {
            extension.sendUpdatePackets();
        }
    }
    
    public boolean containsChunk(final Chunk chunk) {
        return this.chunkMap.containsKey(chunk);
    }
    
    public ChunkExtension getChunkExtension(final int chunkXPos, final int chunkZPos) {
        if (!this.world.func_175667_e(new BlockPos(chunkXPos << 4, 128, chunkZPos << 4))) {
            return null;
        }
        return this.chunkMap.get(this.world.func_72964_e(chunkXPos, chunkZPos));
    }
}
