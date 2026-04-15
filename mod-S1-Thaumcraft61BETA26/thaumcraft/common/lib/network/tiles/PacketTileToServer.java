// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network.tiles;

import net.minecraft.util.IThreadListener;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import thaumcraft.common.tiles.TileThaumcraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTileToServer implements IMessage, IMessageHandler<PacketTileToServer, IMessage>
{
    private long pos;
    private NBTTagCompound nbt;
    
    public PacketTileToServer() {
    }
    
    public PacketTileToServer(final BlockPos pos, final NBTTagCompound nbt) {
        this.pos = pos.func_177986_g();
        this.nbt = nbt;
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeLong(this.pos);
        Utils.writeNBTTagCompoundToBuffer(buffer, this.nbt);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.pos = buffer.readLong();
        this.nbt = Utils.readNBTTagCompoundFromBuffer(buffer);
    }
    
    public IMessage onMessage(final PacketTileToServer message, final MessageContext ctx) {
        final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.func_71121_q();
        mainThread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                final World world = (World)ctx.getServerHandler().field_147369_b.func_71121_q();
                final BlockPos bp = BlockPos.func_177969_a(message.pos);
                if (world != null && bp != null) {
                    final TileEntity te = world.func_175625_s(bp);
                    if (te != null && te instanceof TileThaumcraft) {
                        ((TileThaumcraft)te).messageFromClient((message.nbt == null) ? new NBTTagCompound() : message.nbt, ctx.getServerHandler().field_147369_b);
                    }
                }
            }
        });
        return null;
    }
}
