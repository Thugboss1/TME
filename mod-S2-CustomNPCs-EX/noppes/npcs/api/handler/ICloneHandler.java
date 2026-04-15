// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler;

import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.IWorld;

public interface ICloneHandler
{
    IEntity spawn(final double p0, final double p1, final double p2, final int p3, final String p4, final IWorld p5);
    
    IEntity get(final int p0, final String p1, final IWorld p2);
    
    void set(final int p0, final String p1, final IEntity p2);
    
    void remove(final int p0, final String p1);
}
