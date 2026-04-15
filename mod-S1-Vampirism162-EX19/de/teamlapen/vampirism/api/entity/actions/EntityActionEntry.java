// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.actions;

import net.minecraft.util.WeightedRandom;

public class EntityActionEntry extends WeightedRandom.Item
{
    IEntityAction action;
    
    public EntityActionEntry(final int itemWeightIn, final IEntityAction actionIn) {
        super(itemWeightIn);
        this.action = actionIn;
    }
    
    public IEntityAction getAction() {
        return this.action;
    }
}
