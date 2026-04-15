// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network.misc;

import net.minecraft.util.IThreadListener;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import thaumcraft.api.golems.GolemHelper;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketLogisticsRequestToServer implements IMessage, IMessageHandler<PacketLogisticsRequestToServer, IMessage>
{
    private BlockPos pos;
    private ItemStack stack;
    private EnumFacing side;
    private int stacksize;
    
    public PacketLogisticsRequestToServer() {
    }
    
    public PacketLogisticsRequestToServer(final BlockPos pos, final EnumFacing side, final ItemStack stack, final int size) {
        this.pos = pos;
        this.stack = stack;
        this.side = side;
        this.stacksize = size;
    }
    
    public void toBytes(final ByteBuf buffer) {
        if (this.pos == null || this.side == null) {
            buffer.writeBoolean(false);
        }
        else {
            buffer.writeBoolean(true);
            buffer.writeLong(this.pos.func_177986_g());
            buffer.writeByte(this.side.func_176745_a());
        }
        Utils.writeItemStackToBuffer(buffer, this.stack);
        buffer.writeInt(this.stacksize);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        if (buffer.readBoolean()) {
            this.pos = BlockPos.func_177969_a(buffer.readLong());
            this.side = EnumFacing.values()[buffer.readByte()];
        }
        this.stack = Utils.readItemStackFromBuffer(buffer);
        this.stacksize = buffer.readInt();
    }
    
    public IMessage onMessage(final PacketLogisticsRequestToServer message, final MessageContext ctx) {
        final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.func_71121_q();
        mainThread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                final World world = (World)ctx.getServerHandler().field_147369_b.func_71121_q();
                final Entity player = (Entity)ctx.getServerHandler().field_147369_b;
                int ui = 0;
                while (message.stacksize > 0) {
                    final ItemStack s = message.stack.func_77946_l();
                    s.func_190920_e(Math.min(message.stacksize, s.func_77976_d()));
                    final PacketLogisticsRequestToServer val$message = message;
                    val$message.stacksize -= s.func_190916_E();
                    if (message.pos != null) {
                        GolemHelper.requestProvisioning(world, message.pos, message.side, s, ui);
                    }
                    else {
                        GolemHelper.requestProvisioning(world, (Entity)ctx.getServerHandler().field_147369_b, s, ui);
                    }
                    ++ui;
                }
            }
        });
        return null;
    }
}
