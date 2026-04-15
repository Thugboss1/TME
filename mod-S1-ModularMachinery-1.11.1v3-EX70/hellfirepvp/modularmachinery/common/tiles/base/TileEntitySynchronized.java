// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles.base;

import net.minecraft.block.state.IBlockState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;

public class TileEntitySynchronized extends TileEntity
{
    protected static final Random rand;
    
    public final void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.readCustomNBT(compound);
    }
    
    public void readCustomNBT(final NBTTagCompound compound) {
    }
    
    public void readNetNBT(final NBTTagCompound compound) {
    }
    
    public final NBTTagCompound func_189515_b(NBTTagCompound compound) {
        compound = super.func_189515_b(compound);
        this.writeCustomNBT(compound);
        return compound;
    }
    
    public void writeCustomNBT(final NBTTagCompound compound) {
    }
    
    public void writeNetNBT(final NBTTagCompound compound) {
    }
    
    public final SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        super.func_189515_b(compound);
        this.writeCustomNBT(compound);
        this.writeNetNBT(compound);
        return new SPacketUpdateTileEntity(this.func_174877_v(), 255, compound);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = new NBTTagCompound();
        super.func_189515_b(compound);
        this.writeCustomNBT(compound);
        return compound;
    }
    
    public final void onDataPacket(final NetworkManager manager, final SPacketUpdateTileEntity packet) {
        super.onDataPacket(manager, packet);
        this.readCustomNBT(packet.func_148857_g());
        this.readNetNBT(packet.func_148857_g());
    }
    
    public void markForUpdate() {
        final IBlockState thisState = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, thisState, thisState, 3);
        this.func_70296_d();
    }
    
    static {
        rand = new Random();
    }
}
