// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import org.apache.logging.log4j.LogManager;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.chunk.storage.IChunkLoader;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Optional;
import org.spongepowered.common.bridge.world.chunk.ChunkProviderBridge;

@Optional.Interface(modid = "spongeforge", iface = "org.spongepowered.common.bridge.world.chunk.ChunkProviderBridge")
public class ChunkProviderFakeServer extends ChunkProviderFake implements ChunkProviderBridge
{
    private static final Logger LOGGER;
    
    public ChunkProviderFakeServer(final CreativeWorld worldObjIn, final IChunkLoader chunkLoaderIn, final IChunkGenerator chunkGeneratorIn) {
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
    
    public void bridge$setMaxChunkUnloads(final int maxUnloads) {
    }
    
    public Chunk bridge$getLoadedChunkWithoutMarkingActive(final int x, final int z) {
        return this.func_186026_b(x, z);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
}
