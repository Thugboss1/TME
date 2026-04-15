// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;

public interface IEntityActionUser extends IAdjustableLevel, IFactionEntity
{
    List<IEntityAction> getAvailableActions();
}
