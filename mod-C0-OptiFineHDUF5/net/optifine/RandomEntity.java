// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.UUID;

public class RandomEntity implements IRandomEntity
{
    private vg entity;
    
    @Override
    public int getId() {
        final UUID uuid = this.entity.bm();
        final long uuidLow = uuid.getLeastSignificantBits();
        final int id = (int)(uuidLow & 0x7FFFFFFFL);
        return id;
    }
    
    @Override
    public et getSpawnPosition() {
        return this.entity.V().spawnPosition;
    }
    
    @Override
    public anh getSpawnBiome() {
        return this.entity.V().spawnBiome;
    }
    
    @Override
    public String getName() {
        if (this.entity.n_()) {
            return this.entity.bq();
        }
        return null;
    }
    
    @Override
    public int getHealth() {
        if (!(this.entity instanceof vq)) {
            return 0;
        }
        final vq el = (vq)this.entity;
        return (int)el.cd();
    }
    
    @Override
    public int getMaxHealth() {
        if (!(this.entity instanceof vq)) {
            return 0;
        }
        final vq el = (vq)this.entity;
        return (int)el.cj();
    }
    
    public vg getEntity() {
        return this.entity;
    }
    
    public void setEntity(final vg entity) {
        this.entity = entity;
    }
}
