// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.override;

import net.optifine.reflect.Reflector;
import java.util.Arrays;
import net.optifine.DynamicLights;
import net.optifine.util.ArrayCache;

public class ChunkCacheOF implements amy
{
    private final and chunkCache;
    private final int posX;
    private final int posY;
    private final int posZ;
    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;
    private final int sizeXY;
    private int[] combinedLights;
    private awt[] blockStates;
    private final int arraySize;
    private final boolean dynamicLights;
    private static final ArrayCache cacheCombinedLights;
    private static final ArrayCache cacheBlockStates;
    
    public ChunkCacheOF(final and chunkCache, final et posFromIn, final et posToIn, final int subIn) {
        this.dynamicLights = Config.isDynamicLights();
        this.chunkCache = chunkCache;
        final int minChunkX = posFromIn.p() - subIn >> 4;
        final int minChunkY = posFromIn.q() - subIn >> 4;
        final int minChunkZ = posFromIn.r() - subIn >> 4;
        final int maxChunkX = posToIn.p() + subIn >> 4;
        final int maxChunkY = posToIn.q() + subIn >> 4;
        final int maxChunkZ = posToIn.r() + subIn >> 4;
        this.sizeX = maxChunkX - minChunkX + 1 << 4;
        this.sizeY = maxChunkY - minChunkY + 1 << 4;
        this.sizeZ = maxChunkZ - minChunkZ + 1 << 4;
        this.sizeXY = this.sizeX * this.sizeY;
        this.arraySize = this.sizeX * this.sizeY * this.sizeZ;
        this.posX = minChunkX << 4;
        this.posY = minChunkY << 4;
        this.posZ = minChunkZ << 4;
    }
    
    private int getPositionIndex(final et pos) {
        final int dx = pos.p() - this.posX;
        if (dx < 0 || dx >= this.sizeX) {
            return -1;
        }
        final int dy = pos.q() - this.posY;
        if (dy < 0 || dy >= this.sizeY) {
            return -1;
        }
        final int dz = pos.r() - this.posZ;
        if (dz < 0 || dz >= this.sizeZ) {
            return -1;
        }
        return dz * this.sizeXY + dy * this.sizeX + dx;
    }
    
    public int b(final et pos, final int lightValue) {
        final int index = this.getPositionIndex(pos);
        if (index < 0 || index >= this.arraySize || this.combinedLights == null) {
            return this.getCombinedLightRaw(pos, lightValue);
        }
        int light = this.combinedLights[index];
        if (light == -1) {
            light = this.getCombinedLightRaw(pos, lightValue);
            this.combinedLights[index] = light;
        }
        return light;
    }
    
    private int getCombinedLightRaw(final et pos, final int lightValue) {
        int light = this.chunkCache.b(pos, lightValue);
        if (this.dynamicLights && !this.o(pos).p()) {
            light = DynamicLights.getCombinedLight(pos, light);
        }
        return light;
    }
    
    public awt o(final et pos) {
        final int index = this.getPositionIndex(pos);
        if (index < 0 || index >= this.arraySize || this.blockStates == null) {
            return this.chunkCache.o(pos);
        }
        awt iblockstate = this.blockStates[index];
        if (iblockstate == null) {
            iblockstate = this.chunkCache.o(pos);
            this.blockStates[index] = iblockstate;
        }
        return iblockstate;
    }
    
    public void renderStart() {
        if (this.combinedLights == null) {
            this.combinedLights = (int[])ChunkCacheOF.cacheCombinedLights.allocate(this.arraySize);
        }
        Arrays.fill(this.combinedLights, -1);
        if (this.blockStates == null) {
            this.blockStates = (awt[])ChunkCacheOF.cacheBlockStates.allocate(this.arraySize);
        }
        Arrays.fill(this.blockStates, null);
    }
    
    public void renderFinish() {
        ChunkCacheOF.cacheCombinedLights.free(this.combinedLights);
        this.combinedLights = null;
        ChunkCacheOF.cacheBlockStates.free(this.blockStates);
        this.blockStates = null;
    }
    
    public boolean isEmpty() {
        return this.chunkCache.ac();
    }
    
    public anh b(final et pos) {
        return this.chunkCache.b(pos);
    }
    
    public int a(final et pos, final fa direction) {
        return this.chunkCache.a(pos, direction);
    }
    
    public avj r(final et pos) {
        return this.chunkCache.a(pos, axw.a.c);
    }
    
    public avj getTileEntity(final et pos, final axw.a type) {
        return this.chunkCache.a(pos, type);
    }
    
    public amz N() {
        return this.chunkCache.N();
    }
    
    public boolean d(final et pos) {
        return this.chunkCache.d(pos);
    }
    
    public boolean isSideSolid(final et pos, final fa side, final boolean _default) {
        return Reflector.callBoolean(this.chunkCache, Reflector.ForgeChunkCache_isSideSolid, pos, side, _default);
    }
    
    static {
        cacheCombinedLights = new ArrayCache(Integer.TYPE, 16);
        cacheBlockStates = new ArrayCache(awt.class, 16);
    }
}
