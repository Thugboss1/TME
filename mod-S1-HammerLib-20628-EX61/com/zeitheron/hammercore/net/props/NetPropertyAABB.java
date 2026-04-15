// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;

public class NetPropertyAABB extends NetPropertyAbstract<AxisAlignedBB>
{
    public NetPropertyAABB(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyAABB(final IPropertyChangeHandler handler, final AxisAlignedBB initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74780_a("MinX", ((AxisAlignedBB)this.value).field_72340_a);
            nbt.func_74780_a("MinY", ((AxisAlignedBB)this.value).field_72338_b);
            nbt.func_74780_a("MinY", ((AxisAlignedBB)this.value).field_72339_c);
            nbt.func_74780_a("MaxX", ((AxisAlignedBB)this.value).field_72336_d);
            nbt.func_74780_a("MaxY", ((AxisAlignedBB)this.value).field_72337_e);
            nbt.func_74780_a("MaxZ", ((AxisAlignedBB)this.value).field_72334_f);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.value = (T)new AxisAlignedBB(nbt.func_74769_h("MinX"), nbt.func_74769_h("MinY"), nbt.func_74769_h("MinZ"), nbt.func_74769_h("MaxX"), nbt.func_74769_h("MaxY"), nbt.func_74769_h("MaxZ"));
    }
}
