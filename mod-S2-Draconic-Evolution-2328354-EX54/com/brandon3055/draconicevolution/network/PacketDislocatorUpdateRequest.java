// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.entity.player.EntityPlayerMP;
import com.brandon3055.brandonscore.BrandonsCore;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import com.brandon3055.draconicevolution.handlers.DislocatorLinkHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketDislocatorUpdateRequest implements IMessage
{
    private String linkID;
    private DislocatorLinkHandler.LinkData data;
    private boolean isRequest;
    
    public PacketDislocatorUpdateRequest() {
    }
    
    public PacketDislocatorUpdateRequest(final String linkID) {
        this.linkID = linkID;
        this.isRequest = true;
    }
    
    public PacketDislocatorUpdateRequest(final String linkID, final DislocatorLinkHandler.LinkData data) {
        this.linkID = linkID;
        this.data = data;
        this.isRequest = false;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.isRequest = buf.readBoolean();
        this.linkID = ByteBufUtils.readUTF8String(buf);
        if (!this.isRequest) {
            final NBTTagCompound compound = ByteBufUtils.readTag(buf);
            if (compound == null || compound.func_82582_d()) {
                this.data = null;
            }
            else {
                this.data = new DislocatorLinkHandler.LinkData(null).fromNBT(compound);
            }
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.isRequest);
        ByteBufUtils.writeUTF8String(buf, this.linkID);
        if (!this.isRequest) {
            ByteBufUtils.writeTag(buf, (this.data == null) ? new NBTTagCompound() : this.data.toNBT(new NBTTagCompound()));
        }
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketDislocatorUpdateRequest, IMessage>
    {
        public IMessage handleMessage(final PacketDislocatorUpdateRequest message, final MessageContext ctx) {
            if (ctx.side == Side.SERVER) {
                final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
                final DislocatorLinkHandler data = DislocatorLinkHandler.getDataInstance(player.field_70170_p);
                DislocatorLinkHandler.LinkData reply = null;
                if (data != null && DislocatorLinkHandler.getLinkPos(player.field_70170_p, message.linkID) != null) {
                    reply = data.linkDataMap.get(message.linkID);
                    LogHelper.dev((Object)("Reply: " + reply.isPlayer));
                }
                DraconicEvolution.network.sendTo((IMessage)new PacketDislocatorUpdateRequest(message.linkID, reply), player);
            }
            else {
                final DislocatorLinkHandler data2 = DislocatorLinkHandler.getDataInstance(BrandonsCore.proxy.getClientWorld());
                if (data2 != null) {
                    if (message.data == null) {
                        data2.linkDataMap.remove(message.linkID);
                    }
                    else {
                        data2.linkDataMap.put(message.linkID, message.data);
                    }
                }
            }
            return null;
        }
    }
}
