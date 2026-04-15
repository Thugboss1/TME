// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import de.teamlapen.vampirism.api.entity.factions.IFaction;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IFactionSlayerItem
{
    float getDamageMultiplierForFaction(@Nonnull final ItemStack p0);
    
    IFaction getSlayedFaction();
}
