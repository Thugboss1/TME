// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Pos3D;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketEntityMove implements IMessageHandler<EntityMoveMessage, IMessage>
{
    public IMessage onMessage(final EntityMoveMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final Entity entity = player.field_70170_p.func_73045_a(message.entityId);
            if (entity != null) {
                entity.func_70012_b(message.pos.field_72450_a, message.pos.field_72448_b, message.pos.field_72449_c, entity.field_70177_z, entity.field_70125_A);
            }
            return;
        }, player);
        return null;
    }
    
    public static class EntityMoveMessage implements IMessage
    {
        public int entityId;
        public Pos3D pos;
        
        public EntityMoveMessage() {
        }
        
        public EntityMoveMessage(final Entity e) {
            this.entityId = e.func_145782_y();
            this.pos = new Pos3D(e);
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.entityId);
            dataStream.writeFloat((float)this.pos.field_72450_a);
            dataStream.writeFloat((float)this.pos.field_72448_b);
            dataStream.writeFloat((float)this.pos.field_72449_c);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.entityId = dataStream.readInt();
            this.pos = new Pos3D(dataStream.readFloat(), dataStream.readFloat(), dataStream.readFloat());
        }
    }
}
