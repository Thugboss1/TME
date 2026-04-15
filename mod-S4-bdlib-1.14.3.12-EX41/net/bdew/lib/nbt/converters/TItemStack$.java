// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.Type$;
import scala.Option;
import scala.Some;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.bdew.lib.nbt.ConvertedType;

public final class TItemStack$ extends ConvertedType<ItemStack, NBTTagCompound>
{
    public static final TItemStack$ MODULE$;
    
    static {
        new TItemStack$();
    }
    
    @Override
    public NBTTagCompound encode(final ItemStack v) {
        return v.func_77955_b(new NBTTagCompound());
    }
    
    public Some<ItemStack> decode(final NBTTagCompound v) {
        return (Some<ItemStack>)new Some((Object)new ItemStack(v));
    }
    
    private TItemStack$() {
        super(Type$.MODULE$.TCompound());
        MODULE$ = this;
    }
}
