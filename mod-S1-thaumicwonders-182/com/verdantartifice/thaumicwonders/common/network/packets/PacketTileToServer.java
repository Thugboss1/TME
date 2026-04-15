// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTileToServer implements IMessage
{
    private long pos;
    private NBTTagCompound nbt;
    
    public PacketTileToServer() {
    }
    
    public PacketTileToServer(final BlockPos pos, final NBTTagCompound nbt) {
        this.pos = pos.func_177986_g();
        this.nbt = nbt;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = buf.readLong();
        this.nbt = Utils.readNBTTagCompoundFromBuffer(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.pos);
        Utils.writeNBTTagCompoundToBuffer(buf, this.nbt);
    }
    
    public static class Handler implements IMessageHandler<PacketTileToServer, IMessage>
    {
        public IMessage onMessage(final PacketTileToServer message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        private void handle(final PacketTileToServer message, final MessageContext ctx) {
            final World world = (World)ctx.getServerHandler().field_147369_b.func_71121_q();
            final BlockPos bp = BlockPos.func_177969_a(message.pos);
            if (world != null && bp != null) {
                final TileEntity tile = world.func_175625_s(bp);
                if (tile != null && tile instanceof TileTW) {
                    ((TileTW)tile).messageFromClient((message.nbt == null) ? new NBTTagCompound() : message.nbt, ctx.getServerHandler().field_147369_b);
                }
            }
        }
    }
}
