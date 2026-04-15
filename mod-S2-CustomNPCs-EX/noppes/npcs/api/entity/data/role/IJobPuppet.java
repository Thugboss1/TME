// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data.role;

import noppes.npcs.api.entity.data.INPCJob;

public interface IJobPuppet extends INPCJob
{
    boolean getIsAnimated();
    
    void setIsAnimated(final boolean p0);
    
    int getAnimationSpeed();
    
    void setAnimationSpeed(final int p0);
    
    IJobPuppetPart getPart(final int p0);
    
    public interface IJobPuppetPart
    {
        int getRotationX();
        
        int getRotationY();
        
        int getRotationZ();
        
        void setRotation(final int p0, final int p1, final int p2);
    }
}
