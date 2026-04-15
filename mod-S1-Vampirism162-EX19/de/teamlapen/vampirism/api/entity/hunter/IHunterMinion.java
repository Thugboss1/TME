// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.hunter;

import de.teamlapen.vampirism.api.entity.minions.ISaveableMinion;
import de.teamlapen.vampirism.api.entity.minions.IMinion;

public interface IHunterMinion extends IMinion, IHunterMob
{
    public interface Saveable extends IHunterMinion, ISaveableMinion
    {
    }
}
