// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;

public class DynamicLight
{
    private vg entity;
    private double offsetY;
    private double lastPosX;
    private double lastPosY;
    private double lastPosZ;
    private int lastLightLevel;
    private boolean underwater;
    private long timeCheckMs;
    private Set<et> setLitChunkPos;
    private et.a blockPosMutable;
    
    public DynamicLight(final vg entity) {
        this.entity = null;
        this.offsetY = 0.0;
        this.lastPosX = -2.147483648E9;
        this.lastPosY = -2.147483648E9;
        this.lastPosZ = -2.147483648E9;
        this.lastLightLevel = 0;
        this.underwater = false;
        this.timeCheckMs = 0L;
        this.setLitChunkPos = new HashSet<et>();
        this.blockPosMutable = new et.a();
        this.entity = entity;
        this.offsetY = entity.by();
    }
    
    public void update(final buy renderGlobal) {
        if (Config.isDynamicLightsFast()) {
            final long timeNowMs = System.currentTimeMillis();
            if (timeNowMs < this.timeCheckMs + 500L) {
                return;
            }
            this.timeCheckMs = timeNowMs;
        }
        final double posX = this.entity.p - 0.5;
        final double posY = this.entity.q - 0.5 + this.offsetY;
        final double posZ = this.entity.r - 0.5;
        final int lightLevel = DynamicLights.getLightLevel(this.entity);
        final double dx = posX - this.lastPosX;
        final double dy = posY - this.lastPosY;
        final double dz = posZ - this.lastPosZ;
        final double delta = 0.1;
        if (Math.abs(dx) <= delta && Math.abs(dy) <= delta && Math.abs(dz) <= delta && this.lastLightLevel == lightLevel) {
            return;
        }
        this.lastPosX = posX;
        this.lastPosY = posY;
        this.lastPosZ = posZ;
        this.lastLightLevel = lightLevel;
        this.underwater = false;
        final amu world = (amu)renderGlobal.getWorld();
        if (world != null) {
            this.blockPosMutable.c(rk.c(posX), rk.c(posY), rk.c(posZ));
            final awt state = world.o((et)this.blockPosMutable);
            final aow block = state.u();
            this.underwater = (block == aox.j);
        }
        final Set<et> setNewPos = new HashSet<et>();
        if (lightLevel > 0) {
            final fa dirX = ((rk.c(posX) & 0xF) >= 8) ? fa.f : fa.e;
            final fa dirY = ((rk.c(posY) & 0xF) >= 8) ? fa.b : fa.a;
            final fa dirZ = ((rk.c(posZ) & 0xF) >= 8) ? fa.d : fa.c;
            final et chunkPos = new et(posX, posY, posZ);
            final bxr chunk = renderGlobal.getRenderChunk(chunkPos);
            final et chunkPosX = this.getChunkPos(chunk, chunkPos, dirX);
            final bxr chunkX = renderGlobal.getRenderChunk(chunkPosX);
            final et chunkPosZ = this.getChunkPos(chunk, chunkPos, dirZ);
            final bxr chunkZ = renderGlobal.getRenderChunk(chunkPosZ);
            final et chunkPosXZ = this.getChunkPos(chunkX, chunkPosX, dirZ);
            final bxr chunkXZ = renderGlobal.getRenderChunk(chunkPosXZ);
            final et chunkPosY = this.getChunkPos(chunk, chunkPos, dirY);
            final bxr chunkY = renderGlobal.getRenderChunk(chunkPosY);
            final et chunkPosYX = this.getChunkPos(chunkY, chunkPosY, dirX);
            final bxr chunkYX = renderGlobal.getRenderChunk(chunkPosYX);
            final et chunkPosYZ = this.getChunkPos(chunkY, chunkPosY, dirZ);
            final bxr chunkYZ = renderGlobal.getRenderChunk(chunkPosYZ);
            final et chunkPosYXZ = this.getChunkPos(chunkYX, chunkPosYX, dirZ);
            final bxr chunkYXZ = renderGlobal.getRenderChunk(chunkPosYXZ);
            this.updateChunkLight(chunk, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkX, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkZ, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkXZ, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkY, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkYX, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkYZ, this.setLitChunkPos, setNewPos);
            this.updateChunkLight(chunkYXZ, this.setLitChunkPos, setNewPos);
        }
        this.updateLitChunks(renderGlobal);
        this.setLitChunkPos = setNewPos;
    }
    
    private et getChunkPos(final bxr renderChunk, final et pos, final fa facing) {
        if (renderChunk != null) {
            return renderChunk.a(facing);
        }
        return pos.a(facing, 16);
    }
    
    private void updateChunkLight(final bxr renderChunk, final Set<et> setPrevPos, final Set<et> setNewPos) {
        if (renderChunk == null) {
            return;
        }
        final bxo compiledChunk = renderChunk.h();
        if (compiledChunk != null && !compiledChunk.a()) {
            renderChunk.a(false);
        }
        final et pos = renderChunk.k().h();
        if (setPrevPos != null) {
            setPrevPos.remove(pos);
        }
        if (setNewPos != null) {
            setNewPos.add(pos);
        }
    }
    
    public void updateLitChunks(final buy renderGlobal) {
        for (final et posOld : this.setLitChunkPos) {
            final bxr chunkOld = renderGlobal.getRenderChunk(posOld);
            this.updateChunkLight(chunkOld, null, null);
        }
    }
    
    public vg getEntity() {
        return this.entity;
    }
    
    public double getLastPosX() {
        return this.lastPosX;
    }
    
    public double getLastPosY() {
        return this.lastPosY;
    }
    
    public double getLastPosZ() {
        return this.lastPosZ;
    }
    
    public int getLastLightLevel() {
        return this.lastLightLevel;
    }
    
    public boolean isUnderwater() {
        return this.underwater;
    }
    
    public double getOffsetY() {
        return this.offsetY;
    }
    
    @Override
    public String toString() {
        return "Entity: " + this.entity + ", offsetY: " + this.offsetY;
    }
}
