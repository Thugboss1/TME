// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.base;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileBase extends TileEntity
{
    public final void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.deserializeBase(compound);
        this.deserialize(compound);
    }
    
    public final NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        this.serializeBase(compound);
        return this.serialize(compound);
    }
    
    public void deserialize(final NBTTagCompound tagCompound) {
    }
    
    void deserializeBase(final NBTTagCompound tagCompound) {
    }
    
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        return tagCompound;
    }
    
    NBTTagCompound serializeBase(final NBTTagCompound tagCompound) {
        return tagCompound;
    }
    
    public void notifyUpdate() {
        final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
        this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public final SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), -999, this.func_189515_b(new NBTTagCompound()));
    }
    
    @SideOnly(Side.CLIENT)
    public final void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        this.func_145839_a(pkt.func_148857_g());
        this.onDataPacketClientReceived();
    }
    
    protected void onDataPacketClientReceived() {
    }
    
    public final NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    public final void handleUpdateTag(final NBTTagCompound tag) {
        this.func_145839_a(tag);
    }
}
