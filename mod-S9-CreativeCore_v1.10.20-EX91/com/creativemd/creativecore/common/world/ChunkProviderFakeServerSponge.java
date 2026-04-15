// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import org.apache.logging.log4j.LogManager;
import java.util.concurrent.CompletableFuture;
import com.flowpowered.math.vector.Vector3i;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.storage.IChunkLoader;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Optional;
import org.spongepowered.common.interfaces.world.gen.IMixinChunkProviderServer;

@Optional.Interface(modid = "spongeforge", iface = "org.spongepowered.common.interfaces.world.gen.IMixinChunkProviderServer")
public class ChunkProviderFakeServerSponge extends ChunkProviderFake implements IMixinChunkProviderServer
{
    private static final Logger LOGGER;
    
    public ChunkProviderFakeServerSponge(final CreativeWorld worldObjIn, final IChunkLoader chunkLoaderIn, final IChunkGenerator chunkGeneratorIn) {
        super(worldObjIn, chunkLoaderIn, chunkGeneratorIn);
    }
    
    @Override
    public boolean func_73156_b() {
        return false;
    }
    
    @Override
    public boolean canSave() {
        return false;
    }
    
    public boolean getForceChunkRequests() {
        return false;
    }
    
    public void setMaxChunkUnloads(final int maxUnloads) {
    }
    
    public void setDenyChunkRequests(final boolean flag) {
    }
    
    public void setForceChunkRequests(final boolean flag) {
    }
    
    public Chunk getLoadedChunkWithoutMarkingActive(final int x, final int z) {
        return this.func_186026_b(x, z);
    }
    
    public long getChunkUnloadDelay() {
        return 0L;
    }
    
    public WorldServer getWorld() {
        return null;
    }
    
    public CompletableFuture<Boolean> doesChunkExistSync(final Vector3i chunkCoords) {
        return null;
    }
    
    public void unloadChunkAndSave(final Chunk chunk) {
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
