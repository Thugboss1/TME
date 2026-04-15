// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

public abstract class PlayerData implements NBTDataStorage.Data
{
    public final ForgePlayer player;
    
    public PlayerData(final ForgePlayer p) {
        this.player = p;
    }
    
    @Override
    public final int hashCode() {
        return this.getId().hashCode() * 31 + this.player.hashCode();
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this || (o instanceof PlayerData && this.player.equalsPlayer(((PlayerData)o).player) && this.getId().equals(((PlayerData)o).getId()));
    }
    
    @Override
    public final String toString() {
        return this.player.getName() + ':' + this.getId();
    }
}
