// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public interface IFactionLevelItem<T extends IFactionPlayer>
{
    int getMinLevel(@Nonnull final ItemStack p0);
    
    @Nullable
    ISkill getRequiredSkill(@Nonnull final ItemStack p0);
    
    @Nullable
    IPlayableFaction<T> getUsingFaction(@Nonnull final ItemStack p0);
}
