// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import java.lang.reflect.Constructor;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.NPEUtils;
import javax.annotation.Nonnull;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;

public class NetPropertyNBTSerializable<T extends NBTBase, N extends INBTSerializable<T>> extends NetPropertyAbstract<N>
{
    public NetPropertyNBTSerializable(final IPropertyChangeHandler handler, @Nonnull final N initialValue) {
        super(handler, initialValue);
        NPEUtils.checkNotNull(initialValue, "initialValue");
        try {
            initialValue.getClass().getConstructor((Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new NullPointerException("initialValue doesn't have an empty constructor!");
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        try {
            final Constructor<N> nc = (Constructor<N>)Class.forName(nbt.func_74779_i("Class")).getConstructor((Class<?>[])new Class[0]);
            nc.setAccessible(true);
            this.value = (T)nc.newInstance(new Object[0]);
        }
        catch (final Throwable t) {}
        ((INBTSerializable)this.value).deserializeNBT(nbt.func_74781_a("Tag"));
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("Class", this.value.getClass().getName());
        nbt.func_74782_a("Tag", ((INBTSerializable)this.value).serializeNBT());
        return nbt;
    }
}
