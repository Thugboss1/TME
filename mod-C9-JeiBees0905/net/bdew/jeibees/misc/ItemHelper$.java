// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import scala.collection.Seq;
import net.bdew.jeibees.JEIBees$;
import scala.Function1;
import scala.runtime.ObjectRef;
import scala.Predef$;
import scala.collection.immutable.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class ItemHelper$
{
    public static final ItemHelper$ MODULE$;
    
    static {
        new ItemHelper$();
    }
    
    public boolean isSameItem(final ItemStack s1, final ItemStack s2) {
        if (s1.func_190926_b() || s2.func_190926_b()) {
            return false;
        }
        final Item func_77973_b = s1.func_77973_b();
        final Item func_77973_b2 = s2.func_77973_b();
        if (func_77973_b == null) {
            if (func_77973_b2 != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(func_77973_b2)) {
            return false;
        }
        if (s1.func_77952_i() != s2.func_77952_i()) {
            return false;
        }
        if (s1.func_77978_p() == null && s2.func_77978_p() == null) {
            return true;
        }
        if (s1.func_77978_p() == null || s2.func_77978_p() == null) {
            return false;
        }
        final NBTTagCompound func_77978_p = s1.func_77978_p();
        final NBTTagCompound func_77978_p2 = s2.func_77978_p();
        if (func_77978_p == null) {
            if (func_77978_p2 != null) {
                return false;
            }
        }
        else if (!func_77978_p.equals(func_77978_p2)) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    public Map<ItemStack, Object> mergeStacks(final Map<ItemStack, Object> stacks) {
        final ObjectRef merged = ObjectRef.create((Object)Predef$.MODULE$.Map().empty());
        stacks.withFilter((Function1)new ItemHelper$$anonfun$mergeStacks.ItemHelper$$anonfun$mergeStacks$1()).withFilter((Function1)new ItemHelper$$anonfun$mergeStacks.ItemHelper$$anonfun$mergeStacks$2()).foreach((Function1)new ItemHelper$$anonfun$mergeStacks.ItemHelper$$anonfun$mergeStacks$3(merged));
        return (Map<ItemStack, Object>)merged.elem;
    }
    
    public Map<ItemStack, Object> sanitizeDrops(final Map<ItemStack, Object> drops, final String origin) {
        Map empty;
        if (drops == null) {
            JEIBees$.MODULE$.logWarn("%s returned null", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { origin }));
            empty = Predef$.MODULE$.Map().empty();
        }
        else {
            empty = (Map)drops.filter((Function1)new ItemHelper$$anonfun$sanitizeDrops.ItemHelper$$anonfun$sanitizeDrops$1());
        }
        return (Map<ItemStack, Object>)empty;
    }
    
    private ItemHelper$() {
        MODULE$ = this;
    }
}
