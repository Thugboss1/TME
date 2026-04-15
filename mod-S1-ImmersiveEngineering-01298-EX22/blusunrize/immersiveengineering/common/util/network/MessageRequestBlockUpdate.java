// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.world.WorldServer;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.ImmutablePair;
import blusunrize.immersiveengineering.common.EventHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageRequestBlockUpdate implements IMessage
{
    BlockPos pos;
    
    public MessageRequestBlockUpdate(final BlockPos pos) {
        this.pos = pos;
    }
    
    public MessageRequestBlockUpdate() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.pos.func_177958_n()).writeInt(this.pos.func_177956_o()).writeInt(this.pos.func_177952_p());
    }
    
    public static class Handler implements IMessageHandler<MessageRequestBlockUpdate, IMessage>
    {
        public IMessage onMessage(final MessageRequestBlockUpdate message, final MessageContext ctx) {
            final WorldServer world = ctx.getServerHandler().field_147369_b.func_71121_q();
            world.func_152344_a(() -> {
                if (world.func_175667_e(message.pos)) {
                    final int dim = world.field_73011_w.getDimension();
                    EventHandler.requestedBlockUpdates.offer((Pair<Integer, BlockPos>)new ImmutablePair((Object)dim, (Object)message.pos));
                }
                return;
            });
            return null;
        }
    }
}
