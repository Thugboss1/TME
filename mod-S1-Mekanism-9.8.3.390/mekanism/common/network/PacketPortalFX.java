// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Coord4D;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketPortalFX implements IMessageHandler<PortalFXMessage, IMessage>
{
    public IMessage onMessage(final PortalFXMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final Random random = new Random();
            for (int i = 0; i < 50; ++i) {
                player.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, (double)(message.coord4D.x + random.nextFloat()), (double)(message.coord4D.y + random.nextFloat()), (double)(message.coord4D.z + random.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                player.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, (double)(message.coord4D.x + random.nextFloat()), (double)(message.coord4D.y + 1 + random.nextFloat()), (double)(message.coord4D.z + random.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
            }
            return;
        }, player);
        return null;
    }
    
    public static class PortalFXMessage implements IMessage
    {
        public Coord4D coord4D;
        
        public PortalFXMessage() {
        }
        
        public PortalFXMessage(final Coord4D coord) {
            this.coord4D = coord;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
        }
    }
}
