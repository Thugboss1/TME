// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import noppes.npcs.api.entity.IPlayer;

public interface IAvailability
{
    boolean isAvailable(final IPlayer p0);
    
    int getDaytime();
    
    void setDaytime(final int p0);
    
    int getMinPlayerLevel();
    
    void setMinPlayerLevel(final int p0);
    
    int getDialog(final int p0);
    
    void setDialog(final int p0, final int p1, final int p2);
    
    void removeDialog(final int p0);
    
    int getQuest(final int p0);
    
    void setQuest(final int p0, final int p1, final int p2);
    
    void removeQuest(final int p0);
    
    void setFaction(final int p0, final int p1, final int p2, final int p3);
    
    void removeFaction(final int p0);
    
    void setScoreboard(final int p0, final String p1, final int p2, final int p3);
}
