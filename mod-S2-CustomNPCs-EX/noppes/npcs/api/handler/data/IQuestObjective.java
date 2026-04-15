// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

public interface IQuestObjective
{
    int getProgress();
    
    void setProgress(final int p0);
    
    int getMaxProgress();
    
    boolean isCompleted();
    
    String getText();
}
