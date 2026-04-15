// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketUpdateMount implements IMessage
{
    public int entityID;
    
    public PacketUpdateMount() {
    }
    
    public PacketUpdateMount(final int id) {
        this.entityID = id;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entityID);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityID = buf.readInt();
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketUpdateMount, IMessage>
    {
        @Override
        public IMessage handleMessage(final PacketUpdateMount message, final MessageContext ctx) {
            if (!ctx.side.equals((Object)Side.SERVER)) {
                BCClientEventHandler.tryRepositionPlayerOnMount(message.entityID);
                return null;
            }
            if (message.entityID == -1) {
                ctx.getServerHandler().field_147369_b.func_184210_p();
                return null;
            }
            if (ctx.getServerHandler().field_147369_b.func_184187_bx() != null) {
                BrandonsCore.network.sendTo((IMessage)new PacketUpdateMount(ctx.getServerHandler().field_147369_b.func_184187_bx().func_145782_y()), ctx.getServerHandler().field_147369_b);
                return null;
            }
            return null;
        }
    }
}
