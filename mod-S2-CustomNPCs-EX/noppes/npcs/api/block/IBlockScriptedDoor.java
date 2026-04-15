// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.block;

import noppes.npcs.api.ITimers;

public interface IBlockScriptedDoor extends IBlock
{
    ITimers getTimers();
    
    boolean getOpen();
    
    void setOpen(final boolean p0);
    
    void setBlockModel(final String p0);
    
    String getBlockModel();
    
    float getHardness();
    
    void setHardness(final float p0);
    
    float getResistance();
    
    void setResistance(final float p0);
}
