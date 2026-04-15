// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public abstract class BaseTileEntity extends TileEntity
{
    boolean destroyedByCreativePlayer;
    private boolean dataChanged;
    
    public BaseTileEntity() {
        this.destroyedByCreativePlayer = false;
        this.dataChanged = false;
    }
    
    public void dataChanged() {
        this.dataChanged = true;
        this.func_70296_d();
        this.field_145850_b.func_184138_a(this.field_174879_c, this.getBlockState(), this.getBlockState(), 6);
    }
    
    protected abstract NBTTagCompound writeData();
    
    protected NBTTagCompound writeClientData() {
        return this.writeData();
    }
    
    protected NBTTagCompound writeItemStackData() {
        return this.writeData();
    }
    
    protected abstract void readData(final NBTTagCompound p0);
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        final NBTTagCompound data = this.writeData();
        if (data != null && !data.func_82582_d()) {
            compound.func_74782_a("data", (NBTBase)data);
        }
        return compound;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readData(nbt.func_74775_l("data"));
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189515_b(new NBTTagCompound());
        final NBTTagCompound data = this.writeClientData();
        if (data != null && !data.func_82582_d()) {
            tag.func_74782_a("data", (NBTBase)data);
        }
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readData(tag.func_74775_l("data"));
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        if (this.dataChanged) {
            this.dataChanged = false;
            return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.writeClientData());
        }
        return null;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readData(pkt.func_148857_g());
    }
    
    public IBlockState getBlockState() {
        return this.field_145850_b.func_180495_p(this.field_174879_c);
    }
}
