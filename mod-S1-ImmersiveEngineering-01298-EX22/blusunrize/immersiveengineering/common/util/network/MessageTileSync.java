// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.world.World;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageTileSync implements IMessage
{
    BlockPos pos;
    NBTTagCompound nbt;
    
    public MessageTileSync(final TileEntityIEBase tile, final NBTTagCompound nbt) {
        this.pos = tile.func_174877_v();
        this.nbt = nbt;
    }
    
    public MessageTileSync() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.pos.func_177958_n()).writeInt(this.pos.func_177956_o()).writeInt(this.pos.func_177952_p());
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    public static class HandlerServer implements IMessageHandler<MessageTileSync, IMessage>
    {
        public IMessage onMessage(final MessageTileSync message, final MessageContext ctx) {
            final WorldServer world = ctx.getServerHandler().field_147369_b.func_71121_q();
            world.func_152344_a(() -> {
                if (world.func_175667_e(message.pos)) {
                    final TileEntity tile = world.func_175625_s(message.pos);
                    if (tile instanceof TileEntityIEBase) {
                        ((TileEntityIEBase)tile).receiveMessageFromClient(message.nbt);
                    }
                }
                return;
            });
            return null;
        }
    }
    
    public static class HandlerClient implements IMessageHandler<MessageTileSync, IMessage>
    {
        public IMessage onMessage(final MessageTileSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final World world = ImmersiveEngineering.proxy.getClientWorld();
                if (world != null) {
                    final TileEntity tile = world.func_175625_s(message.pos);
                    if (tile instanceof TileEntityIEBase) {
                        ((TileEntityIEBase)tile).receiveMessageFromServer(message.nbt);
                    }
                }
                return;
            });
            return null;
        }
    }
}
