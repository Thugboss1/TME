// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

public interface IMinionLordWithSaveable<T extends ISaveableMinion> extends IMinionLord<T>
{
    ISaveableMinionHandler<T> getSaveableMinionHandler();
}
