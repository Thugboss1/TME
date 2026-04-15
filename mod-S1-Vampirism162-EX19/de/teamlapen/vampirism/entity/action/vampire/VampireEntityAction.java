// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import de.teamlapen.vampirism.api.entity.actions.DefaultEntityAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public abstract class VampireEntityAction<T extends EntityCreature & IEntityActionUser> extends DefaultEntityAction<T> implements IEntityAction
{
    public VampireEntityAction(final EntityActionTier tier, final EntityClassType[] param) {
        super(tier, param);
    }
    
    @Override
    public IPlayableFaction getFaction() {
        return VReference.VAMPIRE_FACTION;
    }
}
