// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.core;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayer;

public interface ISecurable
{
    boolean canPlayerAccess(final EntityPlayer p0);
    
    boolean setAccess(final AccessMode p0);
    
    boolean setOwnerName(final String p0);
    
    boolean setOwner(final GameProfile p0);
    
    AccessMode getAccess();
    
    String getOwnerName();
    
    GameProfile getOwner();
    
    public enum AccessMode
    {
        PUBLIC, 
        FRIENDS, 
        TEAM, 
        PRIVATE;
        
        public boolean isPublic() {
            return this == AccessMode.PUBLIC;
        }
        
        public boolean isPrivate() {
            return this == AccessMode.PRIVATE;
        }
        
        public boolean isTeamOnly() {
            return this == AccessMode.TEAM;
        }
        
        public boolean isFriendsOnly() {
            return this == AccessMode.FRIENDS;
        }
        
        public static AccessMode stepForward(final AccessMode curAccess) {
            return (curAccess == AccessMode.PUBLIC) ? AccessMode.TEAM : ((curAccess == AccessMode.TEAM) ? AccessMode.FRIENDS : ((curAccess == AccessMode.FRIENDS) ? AccessMode.PRIVATE : AccessMode.PUBLIC));
        }
        
        public static AccessMode stepBackward(final AccessMode curAccess) {
            return (curAccess == AccessMode.PUBLIC) ? AccessMode.PRIVATE : ((curAccess == AccessMode.PRIVATE) ? AccessMode.FRIENDS : ((curAccess == AccessMode.FRIENDS) ? AccessMode.TEAM : AccessMode.PUBLIC));
        }
    }
}
