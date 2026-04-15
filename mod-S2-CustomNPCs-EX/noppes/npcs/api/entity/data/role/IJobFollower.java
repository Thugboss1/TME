// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data.role;

import noppes.npcs.api.entity.ICustomNpc;
import noppes.npcs.api.entity.data.INPCJob;

public interface IJobFollower extends INPCJob
{
    String getFollowing();
    
    void setFollowing(final String p0);
    
    boolean isFollowing();
    
    ICustomNpc getFollowingNpc();
}
