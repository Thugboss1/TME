// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import codechicken.lib.packet.PacketCustom;

public abstract class IntegerSync implements IContainerSyncVar
{
    public int c_value;
    
    @Override
    public boolean changed() {
        return this.getValue() != this.c_value;
    }
    
    @Override
    public void reset() {
        this.c_value = this.getValue();
    }
    
    @Override
    public void writeChange(final PacketCustom packet) {
        packet.writeInt(this.getValue());
    }
    
    @Override
    public void readChange(final PacketCustom packet) {
        this.c_value = packet.readInt();
    }
    
    public abstract int getValue();
}
