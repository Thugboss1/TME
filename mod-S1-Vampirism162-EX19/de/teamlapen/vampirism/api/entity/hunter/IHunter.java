// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.hunter;

import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public interface IHunter extends IFactionEntity
{
    default IFaction getFaction() {
        return VReference.HUNTER_FACTION;
    }
}
