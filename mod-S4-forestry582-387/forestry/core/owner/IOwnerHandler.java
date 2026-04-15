// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.owner;

import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;

public interface IOwnerHandler
{
    @Nullable
    GameProfile getOwner();
    
    void setOwner(final GameProfile p0);
}
