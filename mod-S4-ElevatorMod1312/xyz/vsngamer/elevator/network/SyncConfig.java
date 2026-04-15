// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class SyncConfig implements IMessage
{
    private boolean sameColor;
    private int range;
    
    public SyncConfig() {
    }
    
    public SyncConfig(final boolean sameColor, final int range) {
        this.sameColor = sameColor;
        this.range = range;
    }
    
    boolean getSameColor() {
        return this.sameColor;
    }
    
    int getRange() {
        return this.range;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.sameColor = buf.readBoolean();
        this.range = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.sameColor);
        buf.writeInt(this.range);
    }
}
