// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import javax.annotation.Nonnull;
import java.util.UUID;
import java.util.Optional;

public interface IWorldPlayerMapping
{
    @Nonnull
    Optional<UUID> get(final int p0);
    
    void put(final int p0, @Nonnull final UUID p1);
}
