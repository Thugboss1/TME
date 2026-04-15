// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import de.teamlapen.vampirism.api.entity.EntityClassType;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.entity.EntityCreature;

public abstract class DefaultEntityAction<T extends EntityCreature & IEntityActionUser> extends IForgeRegistryEntry.Impl<IEntityAction> implements IEntityAction
{
    protected EntityClassType[] entityClassTypes;
    protected EntityActionTier entityActionTier;
    
    public DefaultEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        this.entityActionTier = tier;
        this.entityClassTypes = param;
    }
    
    public int getPreActivationTime() {
        return 10;
    }
    
    public EntityActionTier getTier() {
        return this.entityActionTier;
    }
    
    public EntityClassType[] getClassTypes() {
        return this.entityClassTypes;
    }
    
    public int getWeight(final T entity) {
        return 1;
    }
}
