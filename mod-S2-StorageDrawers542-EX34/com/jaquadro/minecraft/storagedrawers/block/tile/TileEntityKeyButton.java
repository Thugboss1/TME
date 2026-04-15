// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.chameleon.block.ChamTileEntity;

public class TileEntityKeyButton extends ChamTileEntity
{
    EnumFacing facing;
    boolean powered;
    
    public TileEntityKeyButton() {
        this.facing = EnumFacing.NORTH;
    }
    
    public EnumFacing getDirection() {
        return this.facing;
    }
    
    public void setDirection(final EnumFacing facing) {
        this.facing = facing;
        this.func_70296_d();
        this.markBlockForUpdate();
    }
    
    public boolean isPowered() {
        return this.powered;
    }
    
    public void setPowered(final boolean powered) {
        this.powered = powered;
        this.func_70296_d();
        this.markBlockForUpdate();
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    protected void readFromFixedNBT(final NBTTagCompound tag) {
        super.readFromFixedNBT(tag);
        this.setDirection(EnumFacing.NORTH);
        this.setPowered(false);
        if (tag.func_74764_b("dir")) {
            this.facing = EnumFacing.func_82600_a(tag.func_74762_e("dir"));
        }
        if (tag.func_74764_b("powered")) {
            this.powered = tag.func_74767_n("powered");
        }
    }
    
    protected NBTTagCompound writeToFixedNBT(NBTTagCompound tag) {
        tag = super.writeToFixedNBT(tag);
        if (this.facing != null) {
            tag.func_74768_a("dir", this.facing.func_176745_a());
        }
        if (this.powered) {
            tag.func_74757_a("powered", this.powered);
        }
        return tag;
    }
}
