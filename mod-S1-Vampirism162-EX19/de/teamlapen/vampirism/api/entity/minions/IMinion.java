// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

import javax.annotation.Nullable;
import java.util.ArrayList;

public interface IMinion
{
    void activateMinionCommand(final IMinionCommand p0);
    
    ArrayList<IMinionCommand> getAvailableCommands(final IMinionLord p0);
    
    IMinionCommand getCommand(final int p0);
    
    @Nullable
    IMinionLord getLord();
    
    void setLord(final IMinionLord p0);
}
