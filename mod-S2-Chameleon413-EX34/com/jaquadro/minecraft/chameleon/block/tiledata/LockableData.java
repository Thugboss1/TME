// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block.tiledata;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.LockCode;

public class LockableData extends TileDataShim
{
    private LockCode code;
    
    public LockableData() {
        this.code = LockCode.field_180162_a;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.code = LockCode.func_180158_b(tag);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        if (this.code != null) {
            this.code.func_180157_a(tag);
        }
        return tag;
    }
    
    public boolean isLocked() {
        return this.code != null && !this.code.func_180160_a();
    }
    
    public LockCode getLockCode() {
        return this.code;
    }
    
    public void setLockCode(final LockCode code) {
        this.code = code;
    }
}
