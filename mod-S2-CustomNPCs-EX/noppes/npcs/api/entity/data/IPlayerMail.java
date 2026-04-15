// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

import noppes.npcs.api.IContainer;
import noppes.npcs.api.handler.data.IQuest;

public interface IPlayerMail
{
    String getSender();
    
    void setSender(final String p0);
    
    String getSubject();
    
    void setSubject(final String p0);
    
    String[] getText();
    
    void setText(final String[] p0);
    
    IQuest getQuest();
    
    void setQuest(final int p0);
    
    IContainer getContainer();
}
