// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.network;

import hellfirepvp.modularmachinery.common.selection.PlayerStructureSelectionHelper;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PktSyncSelection implements IMessage, IMessageHandler<PktSyncSelection, IMessage>
{
    private List<BlockPos> positions;
    
    public PktSyncSelection() {
        this.positions = new ArrayList<BlockPos>();
    }
    
    public PktSyncSelection(final List<BlockPos> positions) {
        this.positions = new ArrayList<BlockPos>();
        this.positions = positions;
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int length = buf.readInt();
        this.positions = new ArrayList<BlockPos>(length);
        for (int i = 0; i < length; ++i) {
            this.positions.add(new BlockPos(buf.readInt(), buf.readInt(), buf.readInt()));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.positions.size());
        for (final BlockPos pos : this.positions) {
            buf.writeInt(pos.func_177958_n());
            buf.writeInt(pos.func_177956_o());
            buf.writeInt(pos.func_177952_p());
        }
    }
    
    public IMessage onMessage(final PktSyncSelection message, final MessageContext ctx) {
        PlayerStructureSelectionHelper.clientSelection = new PlayerStructureSelectionHelper.StructureSelection(message.positions);
        return null;
    }
}
