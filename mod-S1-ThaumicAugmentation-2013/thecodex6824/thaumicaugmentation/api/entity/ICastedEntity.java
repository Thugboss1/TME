// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import javax.annotation.Nullable;
import java.util.UUID;

public interface ICastedEntity
{
    @Nullable
    UUID getCasterID();
    
    void setCasterID(@Nullable final UUID p0);
}
