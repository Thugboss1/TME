// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

public abstract class TeamData implements NBTDataStorage.Data
{
    public final ForgeTeam team;
    
    public TeamData(final ForgeTeam t) {
        this.team = t;
    }
    
    @Override
    public final int hashCode() {
        return this.getId().hashCode() * 31 + this.team.hashCode();
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this || (o instanceof TeamData && this.team.equalsTeam(((TeamData)o).team) && this.getId().equals(((TeamData)o).getId()));
    }
    
    @Override
    public final String toString() {
        return this.team.getId() + ':' + this.getId();
    }
}
