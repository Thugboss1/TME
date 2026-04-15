// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import java.util.List;

public interface IDialog
{
    int getId();
    
    String getName();
    
    void setName(final String p0);
    
    String getText();
    
    void setText(final String p0);
    
    IQuest getQuest();
    
    void setQuest(final IQuest p0);
    
    String getCommand();
    
    void setCommand(final String p0);
    
    List<IDialogOption> getOptions();
    
    IDialogOption getOption(final int p0);
    
    IAvailability getAvailability();
    
    IDialogCategory getCategory();
    
    void save();
}
