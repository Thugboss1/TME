// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import net.minecraftforge.common.config.Property;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Optional;
import appeng.core.AppEng;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.config.ConfigCategory;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import net.minecraftforge.common.config.Configuration;

final class PlayerData implements IWorldPlayerData, IOnWorldStartable, IOnWorldStoppable
{
    private static final String LAST_PLAYER_CATEGORY = "Counters";
    private static final String LAST_PLAYER_KEY = "lastPlayer";
    private static final int LAST_PLAYER_DEFAULT = 0;
    private final Configuration config;
    private final IWorldPlayerMapping playerMapping;
    private int lastPlayerID;
    
    public PlayerData(@Nonnull final Configuration configFile) {
        Preconditions.checkNotNull((Object)configFile);
        this.config = configFile;
        final ConfigCategory playerList = this.config.getCategory("players");
        this.playerMapping = new PlayerMapping(playerList);
    }
    
    @Nullable
    @Override
    public EntityPlayer getPlayerFromID(final int playerID) {
        final Optional<UUID> maybe = this.playerMapping.get(playerID);
        if (maybe.isPresent()) {
            final UUID uuid = maybe.get();
            for (final EntityPlayer player : AppEng.proxy.getPlayers()) {
                if (player.func_110124_au().equals(uuid)) {
                    return player;
                }
            }
        }
        return null;
    }
    
    @Override
    public int getPlayerID(@Nonnull final GameProfile profile) {
        Preconditions.checkNotNull((Object)profile);
        Preconditions.checkNotNull((Object)this.config.getCategory("players"));
        Preconditions.checkState(profile.isComplete());
        final ConfigCategory players = this.config.getCategory("players");
        final String uuid = profile.getId().toString();
        final Property maybePlayerID = players.get(uuid);
        if (maybePlayerID != null && maybePlayerID.isIntValue()) {
            return maybePlayerID.getInt();
        }
        final int newPlayerID = this.nextPlayer();
        final Property newPlayer = new Property(uuid, String.valueOf(newPlayerID), Property.Type.INTEGER);
        players.put(uuid, newPlayer);
        this.playerMapping.put(newPlayerID, profile.getId());
        this.config.save();
        return newPlayerID;
    }
    
    private int nextPlayer() {
        final int r = this.lastPlayerID;
        ++this.lastPlayerID;
        this.config.get("Counters", "lastPlayer", this.lastPlayerID).set(this.lastPlayerID);
        return r;
    }
    
    @Override
    public void onWorldStart() {
        this.lastPlayerID = this.config.get("Counters", "lastPlayer", 0).getInt(0);
        this.config.save();
    }
    
    @Override
    public void onWorldStop() {
        this.config.save();
        this.lastPlayerID = 0;
    }
}
