// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketInteractGUI implements IMessage
{
    private int id;
    private int selection;
    
    public PacketInteractGUI() {
    }
    
    public PacketInteractGUI(final int buttonID, final int selectionID) {
        this.id = buttonID;
        this.selection = selectionID;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.selection = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeInt(this.selection);
    }
    
    public int getComponentID() {
        return this.id;
    }
    
    public int getSelectionValue() {
        return this.selection;
    }
}
