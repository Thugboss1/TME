// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan.net;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageScanSlot implements IMessage
{
    private int slotNumber;
    
    public MessageScanSlot() {
    }
    
    public MessageScanSlot(final int slotNumber) {
        this.slotNumber = slotNumber;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.slotNumber = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.slotNumber);
    }
    
    public int getSlotNumber() {
        return this.slotNumber;
    }
}
