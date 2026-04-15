// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import thaumcraft.common.tiles.TileThaumcraft;
import thaumcraft.Thaumcraft;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import thaumcraft.common.lib.utils.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTileToClient implements IMessage, IMessageHandler<PacketTileToClient, IMessage>
{
    private long pos;
    private NBTTagCompound nbt;
    
    public PacketTileToClient() {
    }
    
    public PacketTileToClient(final BlockPos pos, final NBTTagCompound nbt) {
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
    
    public IMessage onMessage(final PacketTileToClient message, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                final World world = Thaumcraft.proxy.getClientWorld();
                final BlockPos bp = BlockPos.func_177969_a(message.pos);
                if (world != null && bp != null) {
                    final TileEntity te = world.func_175625_s(bp);
                    if (te != null && te instanceof TileThaumcraft) {
                        ((TileThaumcraft)te).messageFromServer((message.nbt == null) ? new NBTTagCompound() : message.nbt);
                    }
                }
            }
        });
        return null;
    }
}
