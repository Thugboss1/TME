// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import java.util.Iterator;
import appeng.core.AELog;
import net.minecraftforge.common.config.Property;
import java.util.HashMap;
import appeng.util.UUIDMatcher;
import net.minecraftforge.common.config.ConfigCategory;
import java.util.UUID;
import java.util.Map;

class PlayerMappingsInitializer
{
    private final Map<Integer, UUID> playerMappings;
    
    PlayerMappingsInitializer(final ConfigCategory playerList) {
        final UUIDMatcher matcher = new UUIDMatcher();
        final int capacity = playerList.size();
        this.playerMappings = new HashMap<Integer, UUID>(capacity);
        for (final Map.Entry<String, Property> entry : playerList.getValues().entrySet()) {
            final String maybeUUID = entry.getKey();
            final int id = entry.getValue().getInt();
            if (matcher.isUUID(maybeUUID)) {
                final UUID uuidString = UUID.fromString(maybeUUID);
                this.playerMappings.put(id, uuidString);
            }
            else {
                AELog.warn("The configuration for players contained an outdated entry instead an expected UUID " + maybeUUID + " for the player " + id + ". Please clean this up.", new Object[0]);
            }
        }
    }
    
    public Map<Integer, UUID> getPlayerMappings() {
        return this.playerMappings;
    }
}
