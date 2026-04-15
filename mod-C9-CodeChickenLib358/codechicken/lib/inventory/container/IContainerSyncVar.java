// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import codechicken.lib.packet.PacketCustom;

public interface IContainerSyncVar
{
    boolean changed();
    
    void reset();
    
    void writeChange(final PacketCustom p0);
    
    void readChange(final PacketCustom p0);
}
