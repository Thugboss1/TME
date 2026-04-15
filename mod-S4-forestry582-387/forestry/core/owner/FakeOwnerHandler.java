// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.owner;

import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;

public class FakeOwnerHandler implements IOwnerHandler
{
    @Nullable
    private static FakeOwnerHandler instance;
    
    public static FakeOwnerHandler getInstance() {
        if (FakeOwnerHandler.instance == null) {
            FakeOwnerHandler.instance = new FakeOwnerHandler();
        }
        return FakeOwnerHandler.instance;
    }
    
    private FakeOwnerHandler() {
    }
    
    @Override
    public GameProfile getOwner() {
        return null;
    }
    
    @Override
    public void setOwner(final GameProfile owner) {
    }
}
