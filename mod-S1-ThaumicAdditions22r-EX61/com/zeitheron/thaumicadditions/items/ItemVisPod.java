// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.util.text.translation.I18n;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import net.minecraft.item.Item;

public class ItemVisPod extends Item implements IEssentiaContainerItem
{
    public static final int ASPECT_COUNT = 5;
    
    public ItemVisPod() {
        this.func_77655_b("vis_pod");
    }
    
    public static int getColor(final ItemStack stack, final int layer) {
        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("Aspect", 8)) {
            final Aspect a = Aspect.getAspect(stack.func_77978_p().func_74779_i("Aspect"));
            if (a != null) {
                return a.getColor();
            }
        }
        return 16777215;
    }
    
    public static ItemStack create(final Aspect aspect, final int count) {
        final ItemStack stack = new ItemStack((Item)ItemsTAR.VIS_POD, count);
        stack.func_77982_d(new NBTTagCompound());
        stack.func_77978_p().func_74778_a("Aspect", aspect.getTag());
        return stack;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (final Aspect a : Aspect.aspects.values()) {
                items.add((Object)create(a, 1));
            }
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        String an = "Unknown";
        if (stack.func_77942_o() && stack.func_77978_p().func_150297_b("Aspect", 8)) {
            final Aspect a = Aspect.getAspect(stack.func_77978_p().func_74779_i("Aspect"));
            if (a != null) {
                an = a.getName();
            }
        }
        return I18n.func_74837_a(this.func_77657_g(stack) + ".name", new Object[] { an }).trim();
    }
    
    public AspectList getAspects(final ItemStack stack) {
        final AspectList al = new AspectList();
        if (stack.func_77942_o()) {
            final NBTTagCompound nbt = stack.func_77978_p();
            if (nbt.func_150297_b("Aspect", 8)) {
                al.add(Aspect.getAspect(nbt.func_74779_i("Aspect")), 5);
            }
        }
        return al;
    }
    
    public boolean ignoreContainedAspects() {
        return false;
    }
    
    public void setAspects(final ItemStack stack, final AspectList list) {
        if (list.getAspects().length > 0) {
            final Aspect a = list.getAspects()[0];
            final int ac = list.getAmount(a) / 5;
            stack.func_190920_e(ac);
            if (!stack.func_77942_o()) {
                stack.func_77982_d(new NBTTagCompound());
            }
            stack.func_77978_p().func_74778_a("Aspect", a.getTag());
        }
    }
}
