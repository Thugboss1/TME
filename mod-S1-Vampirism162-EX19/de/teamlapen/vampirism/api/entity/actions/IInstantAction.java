// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import net.minecraft.entity.EntityCreature;

public interface IInstantAction<T extends EntityCreature & IEntityActionUser> extends IEntityAction
{
    boolean activate(final T p0);
    
    void updatePreAction(final T p0, final int p1);
}
