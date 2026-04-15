// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks.tiles;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class TileCopy extends TileEntity
{
    public short length;
    public short width;
    public short height;
    public String name;
    
    public TileCopy() {
        this.length = 10;
        this.width = 10;
        this.height = 10;
        this.name = "";
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.length = compound.func_74765_d("Length");
        this.width = compound.func_74765_d("Width");
        this.height = compound.func_74765_d("Height");
        this.name = compound.func_74779_i("Name");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74777_a("Length", this.length);
        compound.func_74777_a("Width", this.width);
        compound.func_74777_a("Height", this.height);
        compound.func_74778_a("Name", this.name);
        return super.func_189515_b(compound);
    }
    
    public void handleUpdateTag(final NBTTagCompound compound) {
        this.length = compound.func_74765_d("Length");
        this.width = compound.func_74765_d("Width");
        this.height = compound.func_74765_d("Height");
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.handleUpdateTag(pkt.func_148857_g());
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("x", this.field_174879_c.func_177958_n());
        compound.func_74768_a("y", this.field_174879_c.func_177956_o());
        compound.func_74768_a("z", this.field_174879_c.func_177952_p());
        compound.func_74777_a("Length", this.length);
        compound.func_74777_a("Width", this.width);
        compound.func_74777_a("Height", this.height);
        return compound;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + this.width + 1), (double)(this.field_174879_c.func_177956_o() + this.height + 1), (double)(this.field_174879_c.func_177952_p() + this.length + 1));
    }
}
