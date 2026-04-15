// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import cpw.mods.ironchest.IronChest;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageCrystalShulkerSync implements IMessage
{
    int dimension;
    BlockPos pos;
    private NonNullList<ItemStack> topStacks;
    
    public MessageCrystalShulkerSync(final TileEntityIronShulkerBox tile, final NonNullList<ItemStack> stack) {
        this.dimension = tile.func_145831_w().field_73011_w.getDimension();
        this.pos = tile.func_174877_v();
        this.topStacks = stack;
    }
    
    public MessageCrystalShulkerSync() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.dimension = buf.readInt();
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        final int size = buf.readInt();
        this.topStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < size; ++i) {
            final ItemStack itemstack = ByteBufUtils.readItemStack(buf);
            this.topStacks.set(i, (Object)itemstack);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.dimension);
        buf.writeInt(this.pos.func_177958_n());
        buf.writeInt(this.pos.func_177956_o());
        buf.writeInt(this.pos.func_177952_p());
        buf.writeInt(this.topStacks.size());
        for (final ItemStack stack : this.topStacks) {
            ByteBufUtils.writeItemStack(buf, stack);
        }
    }
    
    public static class Handler implements IMessageHandler<MessageCrystalShulkerSync, IMessage>
    {
        public IMessage onMessage(final MessageCrystalShulkerSync message, final MessageContext ctx) {
            final World world = IronChest.proxy.getClientWorld();
            if (world != null) {
                final TileEntity tile = world.func_175625_s(message.pos);
                if (tile instanceof TileEntityIronShulkerBox) {
                    ((TileEntityIronShulkerBox)tile).receiveMessageFromServer(message.topStacks);
                }
            }
            return null;
        }
    }
}
