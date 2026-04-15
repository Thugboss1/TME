// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import java.util.Map;
import org.apache.commons.lang3.tuple.Pair;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.lang3.tuple.ImmutablePair;
import blusunrize.immersiveengineering.client.ClientEventHandler;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageObstructedConnection implements IMessage
{
    private Vec3d start;
    private Vec3d end;
    private BlockPos startB;
    private BlockPos endB;
    private BlockPos blocking;
    private WireType wireType;
    
    public MessageObstructedConnection(final ImmersiveNetHandler.Connection conn, final BlockPos blocking, final World w) {
        this.blocking = blocking;
        final Vec3d[] vertices = conn.getSubVertices(w);
        this.start = vertices[0];
        this.end = vertices[vertices.length - 1];
        this.startB = conn.start;
        this.endB = conn.end;
        this.wireType = conn.cableType;
    }
    
    public MessageObstructedConnection() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.start = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        this.end = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        this.startB = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.endB = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.blocking = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.wireType = WireType.getValue(ByteBufUtils.readUTF8String(buf));
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeDouble(this.start.field_72450_a).writeDouble(this.start.field_72448_b).writeDouble(this.start.field_72449_c);
        buf.writeDouble(this.end.field_72450_a).writeDouble(this.end.field_72448_b).writeDouble(this.end.field_72449_c);
        buf.writeInt(this.startB.func_177958_n()).writeInt(this.startB.func_177956_o()).writeInt(this.startB.func_177952_p());
        buf.writeInt(this.endB.func_177958_n()).writeInt(this.endB.func_177956_o()).writeInt(this.endB.func_177952_p());
        buf.writeInt(this.blocking.func_177958_n()).writeInt(this.blocking.func_177956_o()).writeInt(this.blocking.func_177952_p());
        ByteBufUtils.writeUTF8String(buf, this.wireType.getUniqueName());
    }
    
    public static class Handler implements IMessageHandler<MessageObstructedConnection, IMessage>
    {
        public IMessage onMessage(final MessageObstructedConnection message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final ImmersiveNetHandler.Connection conn = new ImmersiveNetHandler.Connection(message.startB, message.endB, message.wireType, (int)Math.sqrt(message.startB.func_177951_i((Vec3i)message.endB)));
                conn.getSubVertices(message.start, message.end);
                final Map<ImmersiveNetHandler.Connection, Pair<BlockPos, AtomicInteger>> failed_CONNECTIONS = ClientEventHandler.FAILED_CONNECTIONS;
                new ImmutablePair((Object)message.blocking, (Object)new AtomicInteger(200));
                final ImmutablePair immutablePair;
                final Object o;
                failed_CONNECTIONS.put((ImmersiveNetHandler.Connection)o, (Pair<BlockPos, AtomicInteger>)immutablePair);
                return;
            });
            return null;
        }
    }
}
