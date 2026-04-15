// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public class TileMod extends TileEntity
{
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound par1nbtTagCompound) {
        final NBTTagCompound ret = super.func_189515_b(par1nbtTagCompound);
        this.writePacketNBT(ret);
        return ret;
    }
    
    @Nonnull
    public final NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public void func_145839_a(final NBTTagCompound par1nbtTagCompound) {
        super.func_145839_a(par1nbtTagCompound);
        this.readPacketNBT(par1nbtTagCompound);
    }
    
    public void writePacketNBT(final NBTTagCompound cmp) {
    }
    
    public void readPacketNBT(final NBTTagCompound cmp) {
    }
    
    public final SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.writePacketNBT(tag);
        return new SPacketUpdateTileEntity(this.field_174879_c, -999, tag);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity packet) {
        super.onDataPacket(net, packet);
        this.readPacketNBT(packet.func_148857_g());
    }
}
