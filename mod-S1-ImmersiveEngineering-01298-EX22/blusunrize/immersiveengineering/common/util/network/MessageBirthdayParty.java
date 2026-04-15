// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageBirthdayParty implements IMessage
{
    int entityId;
    
    public MessageBirthdayParty(final EntityLivingBase entity) {
        this.entityId = entity.func_145782_y();
    }
    
    public MessageBirthdayParty() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityId = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entityId);
    }
    
    public static class HandlerClient implements IMessageHandler<MessageBirthdayParty, IMessage>
    {
        public IMessage onMessage(final MessageBirthdayParty message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final World world = ImmersiveEngineering.proxy.getClientWorld();
                if (world != null) {
                    final Entity entity = world.func_73045_a(message.entityId);
                    if (entity != null && entity instanceof EntityLivingBase) {
                        world.func_92088_a(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 0.0, 0.0, 0.0, Utils.getRandomFireworkExplosion(Utils.RAND, 4));
                        entity.getEntityData().func_74757_a("headshot", true);
                    }
                }
                return;
            });
            return null;
        }
    }
}
