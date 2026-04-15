// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import net.minecraftforge.fml.relauncher.Side;
import com.brandon3055.brandonscore.lib.ModContributorHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketContributor implements IMessage
{
    private String modid;
    private String contributor;
    private NBTTagCompound data;
    
    public PacketContributor() {
    }
    
    public PacketContributor(final String modid, final String contributor, final NBTTagCompound data) {
        this.modid = modid;
        this.contributor = contributor;
        this.data = data;
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.modid);
        ByteBufUtils.writeUTF8String(buf, this.contributor);
        ByteBufUtils.writeTag(buf, this.data);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.modid = ByteBufUtils.readUTF8String(buf);
        this.contributor = ByteBufUtils.readUTF8String(buf);
        this.data = ByteBufUtils.readTag(buf);
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketContributor, IMessage>
    {
        @Override
        public IMessage handleMessage(final PacketContributor message, final MessageContext ctx) {
            if (!ModContributorHandler.MOD_CONTRIBUTOR_HANDLERS.containsKey(message.modid)) {
                return null;
            }
            final ModContributorHandler handler = ModContributorHandler.MOD_CONTRIBUTOR_HANDLERS.get(message.modid);
            if (ctx.side == Side.CLIENT) {
                handler.configReceivedClient(message.data, message.contributor);
            }
            else {
                handler.configReceivedServer(message.data, message.contributor, ctx.getServerHandler().field_147369_b);
            }
            return null;
        }
    }
}
