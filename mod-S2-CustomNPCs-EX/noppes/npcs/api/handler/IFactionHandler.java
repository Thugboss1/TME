// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler;

import noppes.npcs.api.handler.data.IFaction;
import java.util.List;

public interface IFactionHandler
{
    List<IFaction> list();
    
    IFaction delete(final int p0);
    
    IFaction create(final String p0, final int p1);
    
    IFaction get(final int p0);
}
