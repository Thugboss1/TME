// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import net.minecraft.entity.EntityCreature;

public interface ILastingAction<T extends EntityCreature & IEntityActionUser> extends IEntityAction
{
    int getDuration(final int p0);
    
    void deactivate(final T p0);
    
    void onUpdate(final T p0, final int p1);
    
    void activate(final T p0);
    
    void updatePreAction(final T p0, final int p1);
}
