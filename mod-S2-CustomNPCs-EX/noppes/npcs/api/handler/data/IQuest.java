// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import noppes.npcs.api.IContainer;
import noppes.npcs.api.entity.IPlayer;

public interface IQuest
{
    int getId();
    
    String getName();
    
    void setName(final String p0);
    
    int getType();
    
    void setType(final int p0);
    
    String getLogText();
    
    void setLogText(final String p0);
    
    String getCompleteText();
    
    void setCompleteText(final String p0);
    
    IQuest getNextQuest();
    
    void setNextQuest(final IQuest p0);
    
    IQuestObjective[] getObjectives(final IPlayer p0);
    
    IQuestCategory getCategory();
    
    IContainer getRewards();
    
    String getNpcName();
    
    void setNpcName(final String p0);
    
    void save();
    
    boolean getIsRepeatable();
}
