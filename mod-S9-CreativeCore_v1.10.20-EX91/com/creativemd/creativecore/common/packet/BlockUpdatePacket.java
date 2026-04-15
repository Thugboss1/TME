// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import com.creativemd.creativecore.common.tileentity.TileEntityCreative;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

public class BlockUpdatePacket extends CreativeCorePacket
{
    public BlockPos pos;
    public NBTTagCompound nbt;
    
    public BlockUpdatePacket() {
    }
    
    public BlockUpdatePacket(final TileEntity te, final NBTTagCompound nbt) {
        this(te.func_174877_v(), nbt);
    }
    
    public BlockUpdatePacket(final BlockPos pos, final NBTTagCompound nbt) {
        this.pos = pos;
        this.nbt = nbt;
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writePos(buf, this.pos);
        CreativeCorePacket.writeNBT(buf, this.nbt);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        this.pos = CreativeCorePacket.readPos(buf);
        this.nbt = CreativeCorePacket.readNBT(buf);
    }
    
    @Override
    public void executeClient(final EntityPlayer player) {
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        final TileEntity te = player.field_70170_p.func_175625_s(this.pos);
        if (te instanceof TileEntityCreative) {
            ((TileEntityCreative)te).receiveUpdatePacket(this.nbt);
        }
    }
}
