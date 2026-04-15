// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.packet;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.supermartijn642.trashcans.TrashCanTile;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class TrashCanPacket<T extends TrashCanPacket> implements IMessage, IMessageHandler<T, IMessage>
{
    protected BlockPos pos;
    
    public TrashCanPacket(final BlockPos pos) {
        this.pos = pos;
    }
    
    public TrashCanPacket() {
    }
    
    public void encode(final ByteBuf buffer) {
        buffer.writeInt(this.pos.func_177958_n());
        buffer.writeInt(this.pos.func_177956_o());
        buffer.writeInt(this.pos.func_177952_p());
    }
    
    protected void decodeBuffer(final ByteBuf buffer) {
        this.pos = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
    }
    
    protected abstract void handle(final T p0, final EntityPlayer p1, final World p2, final TrashCanTile p3);
    
    public void fromBytes(final ByteBuf buffer) {
        this.decodeBuffer(buffer);
    }
    
    public void toBytes(final ByteBuf buffer) {
        this.encode(buffer);
    }
    
    public IMessage onMessage(final T message, final MessageContext ctx) {
        final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
        if (player == null || player.func_180425_c().func_177951_i((Vec3i)message.pos) > 1024.0) {
            return null;
        }
        final WorldServer world = player.func_71121_q();
        if (world == null) {
            return null;
        }
        final TileEntity tile = world.func_175625_s(message.pos);
        if (tile instanceof TrashCanTile) {
            world.func_152344_a(() -> message.handle(message, (EntityPlayer)player, (World)world, (TrashCanTile)tile));
        }
        return null;
    }
}
