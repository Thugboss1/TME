// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import java.util.Optional;
import com.google.common.base.Preconditions;
import appeng.api.networking.security.IActionHost;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.security.IActionSource;

public class PlayerSource implements IActionSource
{
    private final EntityPlayer player;
    private final IActionHost via;
    
    public PlayerSource(final EntityPlayer p, final IActionHost v) {
        Preconditions.checkNotNull((Object)p);
        this.player = p;
        this.via = v;
    }
    
    @Override
    public Optional<EntityPlayer> player() {
        return Optional.of(this.player);
    }
    
    @Override
    public Optional<IActionHost> machine() {
        return Optional.ofNullable(this.via);
    }
    
    @Override
    public <T> Optional<T> context(final Class<T> key) {
        return Optional.empty();
    }
}
