// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.tile;

import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.Block;
import binnie.botany.modules.ModuleCeramic;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import binnie.botany.api.genetics.EnumFlowerColor;
import net.minecraft.tileentity.TileEntity;

public class TileCeramic extends TileEntity
{
    protected EnumFlowerColor color;
    
    public TileCeramic() {
        this.color = EnumFlowerColor.Black;
    }
    
    public EnumFlowerColor getColor() {
        return this.color;
    }
    
    public void setColor(final EnumFlowerColor color) {
        this.color = color;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a("Color", this.color.getFlowerColorAllele().getID());
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.color = EnumFlowerColor.VALUES[compound.func_74762_e("Color")];
    }
    
    public ItemStack getStack() {
        return this.getStack(1);
    }
    
    public ItemStack getStack(final int amount) {
        int ID = 0;
        if (this.color != null) {
            ID = this.color.getFlowerColorAllele().getID();
        }
        return new ItemStack((Block)ModuleCeramic.ceramic, amount, ID);
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.handleUpdateTag(pkt.func_148857_g());
    }
}
