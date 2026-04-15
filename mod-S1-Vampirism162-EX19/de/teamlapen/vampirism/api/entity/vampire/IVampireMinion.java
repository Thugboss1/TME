// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.vampire;

import de.teamlapen.vampirism.api.entity.minions.ISaveableMinion;
import de.teamlapen.vampirism.api.entity.minions.IMinion;

public interface IVampireMinion extends IMinion, IVampireMob
{
    public interface Saveable extends IVampireMinion, ISaveableMinion
    {
    }
}
