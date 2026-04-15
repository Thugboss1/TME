// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageSkyhookSync implements IMessage
{
    private int entityID;
    private ImmersiveNetHandler.Connection connection;
    private double linePos;
    private double speed;
    
    public MessageSkyhookSync(final EntitySkylineHook entity) {
        this.entityID = entity.func_145782_y();
        this.connection = entity.getConnection();
        this.linePos = entity.linePos;
        this.speed = entity.horizontalSpeed;
    }
    
    public MessageSkyhookSync() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityID = buf.readInt();
        final NBTTagCompound tag = ByteBufUtils.readTag(buf);
        this.connection = ImmersiveNetHandler.Connection.readFromNBT(tag);
        this.linePos = buf.readDouble();
        this.speed = buf.readDouble();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entityID);
        ByteBufUtils.writeTag(buf, this.connection.writeToNBT());
        buf.writeDouble(this.linePos);
        buf.writeDouble(this.speed);
    }
    
    public static class Handler implements IMessageHandler<MessageSkyhookSync, IMessage>
    {
        public IMessage onMessage(final MessageSkyhookSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final World world = ImmersiveEngineering.proxy.getClientWorld();
                if (world != null) {
                    final Entity ent = world.func_73045_a(message.entityID);
                    if (ent instanceof EntitySkylineHook) {
                        message.connection.getSubVertices(world);
                        ((EntitySkylineHook)ent).setConnectionAndPos(message.connection, message.linePos, message.speed);
                    }
                }
                return;
            });
            return null;
        }
    }
}
