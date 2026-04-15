// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.Optional;
import net.minecraftforge.common.config.ConfigCategory;
import java.util.UUID;
import java.util.Map;

final class PlayerMapping implements IWorldPlayerMapping
{
    private final Map<Integer, UUID> mappings;
    
    public PlayerMapping(final ConfigCategory category) {
        final PlayerMappingsInitializer init = new PlayerMappingsInitializer(category);
        this.mappings = init.getPlayerMappings();
    }
    
    @Nonnull
    @Override
    public Optional<UUID> get(final int id) {
        final UUID maybe = this.mappings.get(id);
        return Optional.ofNullable(maybe);
    }
    
    @Override
    public void put(final int id, @Nonnull final UUID uuid) {
        Preconditions.checkNotNull((Object)uuid);
        this.mappings.put(id, uuid);
    }
}
