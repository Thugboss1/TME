// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.block;

import noppes.npcs.api.ITimers;
import noppes.npcs.api.item.IItemStack;

public interface IBlockScripted extends IBlock
{
    void setModel(final IItemStack p0);
    
    void setModel(final String p0);
    
    IItemStack getModel();
    
    ITimers getTimers();
    
    void setRedstonePower(final int p0);
    
    int getRedstonePower();
    
    void setIsLadder(final boolean p0);
    
    boolean getIsLadder();
    
    void setLight(final int p0);
    
    int getLight();
    
    void setScale(final float p0, final float p1, final float p2);
    
    float getScaleX();
    
    float getScaleY();
    
    float getScaleZ();
    
    void setRotation(final int p0, final int p1, final int p2);
    
    int getRotationX();
    
    int getRotationY();
    
    int getRotationZ();
    
    String executeCommand(final String p0);
    
    boolean getIsPassible();
    
    void setIsPassible(final boolean p0);
    
    float getHardness();
    
    void setHardness(final float p0);
    
    float getResistance();
    
    void setResistance(final float p0);
    
    ITextPlane getTextPlane();
    
    ITextPlane getTextPlane2();
    
    ITextPlane getTextPlane3();
    
    ITextPlane getTextPlane4();
    
    ITextPlane getTextPlane5();
    
    ITextPlane getTextPlane6();
}
