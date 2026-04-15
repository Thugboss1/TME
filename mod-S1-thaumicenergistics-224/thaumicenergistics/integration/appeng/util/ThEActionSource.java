// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.util;

import javax.annotation.Nonnull;
import java.util.Optional;
import appeng.api.networking.security.IActionHost;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.security.IActionSource;

public class ThEActionSource implements IActionSource
{
    private EntityPlayer player;
    private IActionHost host;
    
    public ThEActionSource(final EntityPlayer player) {
        this.player = player;
    }
    
    public ThEActionSource(final IActionHost host) {
        this.host = host;
    }
    
    @Nonnull
    public Optional<EntityPlayer> player() {
        if (this.player != null) {
            return Optional.of(this.player);
        }
        return Optional.empty();
    }
    
    @Nonnull
    public Optional<IActionHost> machine() {
        if (this.host != null) {
            return Optional.of(this.host);
        }
        return Optional.empty();
    }
    
    @Nonnull
    public <T> Optional<T> context(@Nonnull final Class<T> key) {
        return Optional.empty();
    }
}
