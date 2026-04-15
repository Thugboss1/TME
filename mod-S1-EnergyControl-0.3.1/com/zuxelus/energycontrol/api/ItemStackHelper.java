// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public final class ItemStackHelper
{
    public static NBTTagCompound getTagCompound(final ItemStack stack) {
        NBTTagCompound tag = stack.func_77978_p();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.func_77982_d(tag);
        }
        return tag;
    }
    
    public static void setCoordinates(final ItemStack stack, final BlockPos pos) {
        final NBTTagCompound tag = getTagCompound(stack);
        tag.func_74768_a("x", pos.func_177958_n());
        tag.func_74768_a("y", pos.func_177956_o());
        tag.func_74768_a("z", pos.func_177952_p());
    }
    
    public static ItemStack getStackWithEnergy(final Item item, final String name, final double energy) {
        final ItemStack stack = new ItemStack(item);
        final NBTTagCompound tag = new NBTTagCompound();
        stack.func_77982_d(tag);
        tag.func_74780_a(name, energy);
        return stack;
    }
}
