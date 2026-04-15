// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketItemAge implements IMessage
{
    private int entityId;
    private int age;
    
    public PacketItemAge() {
    }
    
    public PacketItemAge(final int entityId, final int age) {
        this.entityId = entityId;
        this.age = age;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityId = ByteBufUtils.readVarInt(buf, 5);
        this.age = ByteBufUtils.readVarInt(buf, 5);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeVarInt(buf, this.entityId, 5);
        ByteBufUtils.writeVarInt(buf, this.age, 5);
    }
    
    public static class Handler implements IMessageHandler<PacketItemAge, IMessage>
    {
        public IMessage onMessage(final PacketItemAge message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(message.entityId);
                if (e instanceof EntityItem) {
                    ((EntityItem)e).field_70292_b = message.age;
                }
                return;
            });
            return null;
        }
    }
}
