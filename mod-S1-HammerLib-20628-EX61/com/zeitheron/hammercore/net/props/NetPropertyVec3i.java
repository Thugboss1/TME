// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;

public class NetPropertyVec3i<T extends Vec3i> extends NetPropertyAbstract<T>
{
    public NetPropertyVec3i(final IPropertyChangeHandler handler) {
        super(handler);
    }
    
    public NetPropertyVec3i(final IPropertyChangeHandler handler, final T initialValue) {
        super(handler, initialValue);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.value != null) {
            nbt.func_74768_a("x", this.value.func_177958_n());
            nbt.func_74768_a("y", this.value.func_177956_o());
            nbt.func_74768_a("z", this.value.func_177952_p());
        }
        return nbt;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("x")) {
            try {
                this.value = (T)new Vec3i(nbt.func_74762_e("x"), nbt.func_74762_e("y"), nbt.func_74762_e("z"));
            }
            catch (final Throwable err) {
                try {
                    this.value = (T)new BlockPos(nbt.func_74762_e("x"), nbt.func_74762_e("y"), nbt.func_74762_e("z"));
                }
                catch (final Throwable err2) {
                    HammerCore.LOG.warn("Unable to read Vec3i subclass!");
                }
            }
        }
    }
}
