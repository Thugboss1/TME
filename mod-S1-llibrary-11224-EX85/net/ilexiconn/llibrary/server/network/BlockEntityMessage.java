// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.ilexiconn.llibrary.server.entity.block.BlockEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

public class BlockEntityMessage extends AbstractMessage<BlockEntityMessage>
{
    private BlockPos pos;
    private NBTTagCompound compound;
    
    public BlockEntityMessage() {
    }
    
    public BlockEntityMessage(final BlockEntity entity) {
        this.pos = entity.func_174877_v();
        entity.saveTrackingSensitiveData(this.compound = new NBTTagCompound());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onClientReceived(final Minecraft client, final BlockEntityMessage message, final EntityPlayer player, final MessageContext messageContext) {
        final BlockPos pos = message.pos;
        if (player.field_70170_p.func_175667_e(pos)) {
            final BlockEntity blockEntity = (BlockEntity)player.field_70170_p.func_175625_s(pos);
            blockEntity.loadTrackingSensitiveData(message.compound);
        }
    }
    
    @Override
    public void onServerReceived(final MinecraftServer server, final BlockEntityMessage message, final EntityPlayer player, final MessageContext messageContext) {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.compound = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.pos.func_177958_n());
        buf.writeInt(this.pos.func_177956_o());
        buf.writeInt(this.pos.func_177952_p());
        ByteBufUtils.writeTag(buf, this.compound);
    }
    
    @Override
    public boolean registerOnSide(final Side side) {
        return side.isClient();
    }
}
