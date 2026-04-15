// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block;

import net.minecraft.world.LockCode;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import com.jaquadro.minecraft.chameleon.block.tiledata.LockableData;
import net.minecraft.world.ILockableContainer;

public abstract class ChamLockableTileEntity extends ChamInvTileEntity implements ILockableContainer
{
    private LockableData lockableData;
    
    @Override
    public void injectData(final TileDataShim shim) {
        super.injectData(shim);
        if (shim instanceof LockableData) {
            this.lockableData = (LockableData)shim;
        }
    }
    
    public boolean func_174893_q_() {
        return this.lockableData != null && this.lockableData.isLocked();
    }
    
    public void func_174892_a(final LockCode code) {
        if (this.lockableData != null) {
            this.lockableData.setLockCode(code);
        }
    }
    
    public LockCode func_174891_i() {
        if (this.lockableData != null) {
            return this.lockableData.getLockCode();
        }
        return null;
    }
}
