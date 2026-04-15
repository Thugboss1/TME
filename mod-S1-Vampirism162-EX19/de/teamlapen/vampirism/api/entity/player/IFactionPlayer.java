// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.function.Predicate;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillPlayer;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public interface IFactionPlayer<T extends IFactionPlayer> extends IFactionEntity, ISkillPlayer<T>
{
    boolean canLeaveFaction();
    
    @Nullable
    IFaction getDisguisedAs();
    
    IPlayableFaction<T> getFaction();
    
    int getLevel();
    
    int getMaxLevel();
    
    Predicate<Entity> getNonFriendlySelector(final boolean p0, final boolean p1);
    
    EntityPlayer getRepresentingPlayer();
    
    boolean isDisguised();
    
    boolean isRemote();
    
    void onLevelChanged(final int p0, final int p1);
}
