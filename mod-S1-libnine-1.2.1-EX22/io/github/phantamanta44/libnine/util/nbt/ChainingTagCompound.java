// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.nbt;

import java.util.function.Consumer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import scala.actors.threadpool.Arrays;
import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;

public class ChainingTagCompound extends NBTTagCompound
{
    public ChainingTagCompound() {
    }
    
    public ChainingTagCompound(final NBTTagCompound base) {
        for (final String key : base.func_150296_c()) {
            this.func_74782_a(key, base.func_74781_a(key));
        }
    }
    
    public ChainingTagCompound withTag(final String key, final NBTTagCompound tag) {
        super.func_74782_a(key, (NBTBase)tag);
        return this;
    }
    
    public ChainingTagCompound withInt(final String key, final int value) {
        super.func_74768_a(key, value);
        return this;
    }
    
    public ChainingTagCompound withByte(final String key, final int value) {
        super.func_74774_a(key, (byte)value);
        return this;
    }
    
    public ChainingTagCompound withFloat(final String key, final float value) {
        super.func_74776_a(key, value);
        return this;
    }
    
    public ChainingTagCompound withDouble(final String key, final double value) {
        super.func_74780_a(key, value);
        return this;
    }
    
    public ChainingTagCompound withBool(final String key, final boolean value) {
        super.func_74757_a(key, value);
        return this;
    }
    
    public ChainingTagCompound withStr(final String key, final String value) {
        super.func_74778_a(key, value);
        return this;
    }
    
    public <T extends NBTBase> ChainingTagCompound withList(final String key, final T... tags) {
        return this.withList(key, (List<NBTBase>)Arrays.asList((Object[])tags));
    }
    
    public <T extends NBTBase> ChainingTagCompound withList(final String key, final List<T> tags) {
        final NBTTagList list = new NBTTagList();
        for (final T tag : tags) {
            list.func_74742_a((NBTBase)tag);
        }
        return this.withList(key, list);
    }
    
    public ChainingTagCompound withList(final String key, final NBTTagList list) {
        this.func_74782_a(key, (NBTBase)list);
        return this;
    }
    
    public ChainingTagCompound withItemStack(final String key, final ItemStack value) {
        return this.withSerializable(key, value::func_77955_b);
    }
    
    public ChainingTagCompound withFluidStack(final String key, final FluidStack value) {
        return this.withSerializable(key, value::writeToNBT);
    }
    
    public ChainingTagCompound withSerializable(final String key, final Consumer<NBTTagCompound> writer) {
        super.func_74782_a(key, (NBTBase)new NBTTagCompound());
        writer.accept(super.func_74775_l(key));
        return this;
    }
}
