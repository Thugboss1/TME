// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.base;

import net.minecraft.util.EnumFacing;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTileToServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketTileToClient;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileTW extends TileEntity
{
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.readFromTileNBT(compound);
    }
    
    protected void readFromTileNBT(final NBTTagCompound compound) {
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        return super.func_189515_b(this.writeToTileNBT(compound));
    }
    
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        return compound;
    }
    
    public void syncTile(final boolean rerender) {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, rerender ? 6 : 2);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readFromTileNBT(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public void sendMessageToClient(final NBTTagCompound nbt, @Nullable final EntityPlayerMP player) {
        if (player == null) {
            if (this.func_145831_w() != null) {
                PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketTileToClient(this.func_174877_v(), nbt), new NetworkRegistry.TargetPoint(this.func_145831_w().field_73011_w.getDimension(), this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, 128.0));
            }
        }
        else {
            PacketHandler.INSTANCE.sendTo((IMessage)new PacketTileToClient(this.func_174877_v(), nbt), player);
        }
    }
    
    public void sendMessageToServer(final NBTTagCompound nbt) {
        PacketHandler.INSTANCE.sendToServer((IMessage)new PacketTileToServer(this.func_174877_v(), nbt));
    }
    
    public void messageFromServer(final NBTTagCompound nbt) {
    }
    
    public void messageFromClient(final NBTTagCompound nbt, final EntityPlayerMP player) {
    }
    
    public EnumFacing getFacing() {
        try {
            return EnumFacing.func_82600_a(this.func_145832_p() & 0x7);
        }
        catch (final Exception ex) {
            return EnumFacing.UP;
        }
    }
}
