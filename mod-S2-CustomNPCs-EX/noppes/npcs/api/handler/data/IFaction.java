// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import noppes.npcs.api.entity.ICustomNpc;
import noppes.npcs.api.entity.IPlayer;

public interface IFaction
{
    int getId();
    
    String getName();
    
    int getDefaultPoints();
    
    void setDefaultPoints(final int p0);
    
    int getColor();
    
    int playerStatus(final IPlayer p0);
    
    boolean hostileToNpc(final ICustomNpc p0);
    
    boolean hostileToFaction(final int p0);
    
    int[] getHostileList();
    
    void addHostile(final int p0);
    
    void removeHostile(final int p0);
    
    boolean hasHostile(final int p0);
    
    boolean getIsHidden();
    
    void setIsHidden(final boolean p0);
    
    boolean getAttackedByMobs();
    
    void setAttackedByMobs(final boolean p0);
    
    void save();
}
