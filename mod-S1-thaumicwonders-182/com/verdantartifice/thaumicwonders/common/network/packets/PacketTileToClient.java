// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTileToClient implements IMessage
{
    private long pos;
    private NBTTagCompound nbt;
    
    public PacketTileToClient() {
    }
    
    public PacketTileToClient(final BlockPos pos, final NBTTagCompound compound) {
        this.pos = pos.func_177986_g();
        this.nbt = compound;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = buf.readLong();
        this.nbt = Utils.readNBTTagCompoundFromBuffer(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.pos);
        Utils.writeNBTTagCompoundToBuffer(buf, this.nbt);
    }
    
    public static class Handler implements IMessageHandler<PacketTileToClient, IMessage>
    {
        public IMessage onMessage(final PacketTileToClient message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketTileToClient message, final MessageContext ctx) {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            final BlockPos bp = BlockPos.func_177969_a(message.pos);
            if (world != null && bp != null) {
                final TileEntity tile = world.func_175625_s(bp);
                if (tile != null && tile instanceof TileTW) {
                    ((TileTW)tile).messageFromServer((message.nbt == null) ? new NBTTagCompound() : message.nbt);
                }
            }
        }
    }
}
