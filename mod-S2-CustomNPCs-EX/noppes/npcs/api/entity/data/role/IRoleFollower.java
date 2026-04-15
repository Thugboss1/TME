// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data.role;

import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.entity.data.INPCRole;

public interface IRoleFollower extends INPCRole
{
    int getDays();
    
    void addDays(final int p0);
    
    boolean getInfinite();
    
    void setInfinite(final boolean p0);
    
    boolean getGuiDisabled();
    
    void setGuiDisabled(final boolean p0);
    
    IPlayer getFollowing();
    
    void setFollowing(final IPlayer p0);
    
    boolean isFollowing();
    
    void reset();
    
    void setRefuseSoulstone(final boolean p0);
    
    boolean getRefuseSoulstone();
}
