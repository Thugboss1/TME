// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block.tile;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import vazkii.arl.util.VanillaPacketDispatcher;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public abstract class TileMod extends TileEntity
{
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound par1nbtTagCompound) {
        final NBTTagCompound nbt = super.func_189515_b(par1nbtTagCompound);
        this.writeSharedNBT(par1nbtTagCompound);
        return nbt;
    }
    
    public void func_145839_a(final NBTTagCompound par1nbtTagCompound) {
        super.func_145839_a(par1nbtTagCompound);
        this.readSharedNBT(par1nbtTagCompound);
    }
    
    public void writeSharedNBT(final NBTTagCompound cmp) {
    }
    
    public void readSharedNBT(final NBTTagCompound cmp) {
    }
    
    public void sync() {
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
    }
    
    @Nonnull
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound cmp = new NBTTagCompound();
        this.writeSharedNBT(cmp);
        return new SPacketUpdateTileEntity(this.func_174877_v(), this.func_145832_p(), cmp);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        super.onDataPacket(net, packet);
        this.readSharedNBT(packet.func_148857_g());
    }
}
