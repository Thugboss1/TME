// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.tileentities;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityFacing extends TileEntity
{
    protected EnumFacing facing;
    protected EnumFacing rotation;
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final int meta) {
        this.facing = EnumFacing.func_82600_a(meta);
    }
    
    public void setFacing(final EnumFacing meta) {
        this.facing = meta;
    }
    
    protected boolean hasRotation() {
        return false;
    }
    
    public EnumFacing getRotation() {
        return this.rotation;
    }
    
    public void setRotation(final int meta) {
        this.rotation = EnumFacing.func_82600_a(meta);
    }
    
    public void setRotation(final EnumFacing meta) {
        this.rotation = meta;
    }
    
    protected void readProperties(final NBTTagCompound tag) {
        if (tag.func_74764_b("facing")) {
            this.facing = EnumFacing.func_82600_a(tag.func_74762_e("facing"));
        }
        else {
            this.facing = EnumFacing.NORTH;
        }
        if (this.hasRotation()) {
            if (tag.func_74764_b("rotation")) {
                this.rotation = EnumFacing.func_82600_a(tag.func_74762_e("rotation"));
            }
            else {
                this.rotation = EnumFacing.NORTH;
            }
        }
    }
    
    protected NBTTagCompound writeProperties(final NBTTagCompound tag) {
        tag.func_74768_a("facing", this.facing.func_176745_a());
        if (this.hasRotation() && this.rotation != null) {
            tag.func_74768_a("rotation", this.rotation.func_176745_a());
        }
        return tag;
    }
    
    protected void notifyBlockUpdate() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 2);
    }
}
