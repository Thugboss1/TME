// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PlayerFallDistancePacketProcessor implements IMessage, IMessageHandler<PlayerFallDistancePacketProcessor, IMessage>
{
    private float fallDistance;
    
    public PlayerFallDistancePacketProcessor() {
    }
    
    public PlayerFallDistancePacketProcessor(final float fallDistance) {
        this.fallDistance = fallDistance;
    }
    
    public void fromBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        this.fallDistance = buff.readFloat();
    }
    
    public void toBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        buff.writeFloat(this.fallDistance);
    }
    
    public IMessage onMessage(final PlayerFallDistancePacketProcessor message, final MessageContext ctx) {
        if (ctx.side == Side.SERVER) {
            message.onMessageFromClient((EntityPlayer)ctx.getServerHandler().field_147369_b);
        }
        return null;
    }
    
    public void onMessageFromClient(final EntityPlayer player) {
        player.field_70143_R = this.fallDistance;
    }
}
