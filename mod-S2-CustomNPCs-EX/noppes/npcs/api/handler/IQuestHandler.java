// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler;

import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.api.handler.data.IQuestCategory;
import java.util.List;

public interface IQuestHandler
{
    List<IQuestCategory> categories();
    
    IQuest get(final int p0);
}
