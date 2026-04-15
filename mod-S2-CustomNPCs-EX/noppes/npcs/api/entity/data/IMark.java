// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

import noppes.npcs.api.handler.data.IAvailability;

public interface IMark
{
    IAvailability getAvailability();
    
    int getColor();
    
    void setColor(final int p0);
    
    int getType();
    
    void setType(final int p0);
    
    void update();
}
