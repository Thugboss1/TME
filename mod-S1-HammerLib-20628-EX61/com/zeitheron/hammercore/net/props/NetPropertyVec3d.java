// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;

public class NetPropertyVec3d extends NetPropertyAbstract<Vec3d>
{
    public NetPropertyVec3d(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyVec3d(final IPropertyChangeHandler handler, final Vec3d initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74780_a("x", ((Vec3d)this.value).field_72450_a);
            nbt.func_74780_a("y", ((Vec3d)this.value).field_72448_b);
            nbt.func_74780_a("z", ((Vec3d)this.value).field_72449_c);
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("x")) {
            this.value = (T)new Vec3d(nbt.func_74769_h("x"), nbt.func_74769_h("y"), nbt.func_74769_h("z"));
        }
    }
}
