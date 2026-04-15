// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import com.prototype.eventhelper.util.EventUtils;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTileEntity implements IMessage, IMessageHandler<PacketTileEntity, IMessage>
{
    private int x;
    private int y;
    private int z;
    private NBTTagCompound tag;
    
    public PacketTileEntity() {
    }
    
    public PacketTileEntity(final BlockPos pos, final NBTTagCompound tag) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
        this.tag = tag;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.x = buf.readInt();
        this.y = buf.readInt();
        this.z = buf.readInt();
        this.tag = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.y);
        buf.writeInt(this.z);
        ByteBufUtils.writeTag(buf, this.tag);
    }
    
    public IMessage onMessage(final PacketTileEntity message, final MessageContext ctx) {
        if (ctx.side == Side.SERVER) {
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                final BlockPos pos = new BlockPos(message.x, message.y, message.z);
                final TileEntity te = ctx.getServerHandler().field_147369_b.field_70170_p.func_175625_s(pos);
                if (!(te instanceof ITilePacketHandler)) {
                    return;
                }
                else {
                    if (EventUtils.hasAccess((EntityPlayer)ctx.getServerHandler().field_147369_b, ctx.getServerHandler().field_147369_b.field_70170_p, pos)) {
                        ((ITilePacketHandler)te).onServerMessageReceived(message.tag);
                    }
                    return;
                }
            });
        }
        if (ctx.side == Side.CLIENT) {
            FMLClientHandler.instance().getClient().func_152344_a(() -> {
                final TileEntity te2 = FMLClientHandler.instance().getClient().field_71441_e.func_175625_s(new BlockPos(message.x, message.y, message.z));
                if (!(te2 instanceof ITilePacketHandler)) {
                    return;
                }
                else {
                    ((ITilePacketHandler)te2).onClientMessageReceived(message.tag);
                    return;
                }
            });
        }
        return null;
    }
}
