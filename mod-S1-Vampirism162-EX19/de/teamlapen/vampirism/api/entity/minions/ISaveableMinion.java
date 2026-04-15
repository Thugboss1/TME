// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

import java.util.List;

public interface ISaveableMinion extends IMinion
{
    List<IMinionCommand> getAvailableRemoteCommands(final IMinionLord p0);
}
