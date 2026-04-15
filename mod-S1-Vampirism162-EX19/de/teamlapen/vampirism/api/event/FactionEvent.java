// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.event;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraftforge.fml.common.eventhandler.Event;

public class FactionEvent extends Event
{
    @Nullable
    private final IPlayableFaction currentFaction;
    @Nonnull
    private final IFactionPlayerHandler player;
    
    private FactionEvent(@Nonnull final IFactionPlayerHandler player, @Nullable final IPlayableFaction currentFaction) {
        this.currentFaction = currentFaction;
        this.player = player;
    }
    
    @Nullable
    public IPlayableFaction getCurrentFaction() {
        return this.currentFaction;
    }
    
    @Nonnull
    public IFactionPlayerHandler getPlayer() {
        return this.player;
    }
    
    @Cancelable
    public static class ChangeLevelOrFaction extends FactionEvent
    {
        private final int currentLevel;
        private final int newLevel;
        @Nullable
        private final IPlayableFaction newFaction;
        
        public ChangeLevelOrFaction(@Nonnull final IFactionPlayerHandler player, @Nullable final IPlayableFaction currentFaction, final int currentLevel, @Nullable final IPlayableFaction newFaction, final int newLevel) {
            super(player, currentFaction, null);
            this.currentLevel = currentLevel;
            this.newLevel = newLevel;
            this.newFaction = newFaction;
        }
        
        public int getCurrentLevel() {
            return this.currentLevel;
        }
        
        @Nullable
        public IPlayableFaction getNewFaction() {
            return this.newFaction;
        }
        
        public int getNewLevel() {
            return this.newLevel;
        }
    }
    
    @Event.HasResult
    public static class CanJoinFaction extends FactionEvent
    {
        private final IPlayableFaction toJoin;
        
        public CanJoinFaction(@Nonnull final IFactionPlayerHandler player, @Nullable final IPlayableFaction currentFaction, final IPlayableFaction toJoin) {
            super(player, currentFaction, null);
            this.toJoin = toJoin;
        }
        
        public IPlayableFaction getFactionToJoin() {
            return this.toJoin;
        }
    }
}
