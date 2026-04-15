// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.List;

public interface IEntityActionManager
{
    List<IEntityAction> getAllEntityActions();
    
    IForgeRegistry<IEntityAction> getRegistry();
    
    List<IEntityAction> getAllEntityActionsByTierAndClassType(final IFaction p0, final EntityActionTier p1, final EntityClassType p2);
}
