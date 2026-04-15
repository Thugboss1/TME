// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.helpers;

import appeng.api.networking.security.IActionHost;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Optional;
import appeng.api.networking.security.IActionSource;

public class BaseActionSource implements IActionSource
{
    @Override
    public Optional<EntityPlayer> player() {
        return Optional.empty();
    }
    
    @Override
    public Optional<IActionHost> machine() {
        return Optional.empty();
    }
    
    @Override
    public <T> Optional<T> context(final Class<T> key) {
        return Optional.empty();
    }
}
