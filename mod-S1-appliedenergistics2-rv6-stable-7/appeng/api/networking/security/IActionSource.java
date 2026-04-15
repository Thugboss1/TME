// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.security;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Optional;

public interface IActionSource
{
    @Nonnull
    Optional<EntityPlayer> player();
    
    @Nonnull
    Optional<IActionHost> machine();
    
    @Nonnull
     <T> Optional<T> context(@Nonnull final Class<T> p0);
}
