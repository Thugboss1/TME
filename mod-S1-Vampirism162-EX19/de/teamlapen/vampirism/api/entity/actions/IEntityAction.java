// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface IEntityAction extends IForgeRegistryEntry<IEntityAction>
{
    int getCooldown(final int p0);
    
    int getPreActivationTime();
    
    EntityActionTier getTier();
    
    EntityClassType[] getClassTypes();
    
    IPlayableFaction getFaction();
}
