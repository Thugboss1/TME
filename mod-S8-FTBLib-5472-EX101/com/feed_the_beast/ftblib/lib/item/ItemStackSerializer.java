// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.item;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.item.ItemStack;

public class ItemStackSerializer
{
    public static ItemStack parseItemThrowingException(String input) throws Exception {
        input = input.trim();
        if (input.isEmpty() || input.equals("-") || input.equals("minecraft:air")) {
            return ItemStack.field_190927_a;
        }
        if (input.startsWith("{")) {
            final NBTTagCompound nbt = JsonToNBT.func_180713_a(input);
            if (nbt.func_74771_c("Count") <= 0) {
                nbt.func_74774_a("Count", (byte)1);
            }
            return new ItemStack(nbt);
        }
        final String[] s1 = input.split(" ", 4);
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(s1[0]));
        if (item == null) {
            throw new NullPointerException("Unknown item: " + s1[0]);
        }
        if (item == Items.field_190931_a) {
            return ItemStack.field_190927_a;
        }
        int stackSize = 1;
        int meta = 0;
        if (s1.length >= 2) {
            stackSize = MathHelper.func_82715_a(s1[1], 1);
        }
        if (s1.length >= 3) {
            meta = ((s1[2].charAt(0) == '*') ? 32767 : MathHelper.func_82715_a(s1[2], 0));
        }
        final ItemStack itemstack = new ItemStack(item, stackSize, meta);
        if (s1.length >= 4) {
            itemstack.func_77982_d(JsonToNBT.func_180713_a(s1[3]));
        }
        return itemstack.func_190926_b() ? ItemStack.field_190927_a : itemstack;
    }
    
    public static ItemStack parseItem(final String input) {
        try {
            return parseItemThrowingException(input);
        }
        catch (final Exception ex) {
            return ItemStack.field_190927_a;
        }
    }
    
    public static String toString(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return "minecraft:air";
        }
        final NBTTagCompound nbt = stack.serializeNBT();
        if (nbt.func_74764_b("ForgeCaps")) {
            return nbt.toString();
        }
        final StringBuilder builder = new StringBuilder(String.valueOf(Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())));
        final int count = stack.func_190916_E();
        final int meta = stack.func_77960_j();
        final NBTTagCompound tag = stack.func_77978_p();
        if (count > 1 || meta != 0 || tag != null) {
            builder.append(' ');
            builder.append(count);
        }
        if (meta != 0 || tag != null) {
            builder.append(' ');
            builder.append(meta);
        }
        if (tag != null) {
            builder.append(' ');
            builder.append(tag);
        }
        return builder.toString();
    }
    
    public static NBTBase write(final ItemStack stack, final boolean forceCompound) {
        if (stack.func_190926_b()) {
            return (NBTBase)(forceCompound ? new NBTTagCompound() : new NBTTagString(""));
        }
        final NBTTagCompound nbt = stack.serializeNBT();
        if (nbt.func_74764_b("ForgeCaps") || nbt.func_74764_b("tag")) {
            if (nbt.func_74771_c("Count") == 1) {
                nbt.func_82580_o("Count");
            }
            if (nbt.func_74765_d("Damage") == 0) {
                nbt.func_82580_o("Damage");
            }
            return (NBTBase)nbt;
        }
        if (!forceCompound) {
            return (NBTBase)new NBTTagString(toString(stack));
        }
        final NBTTagCompound nbt2 = new NBTTagCompound();
        nbt2.func_74778_a("item", toString(stack));
        return (NBTBase)nbt2;
    }
    
    public static ItemStack read(@Nullable final NBTBase nbtBase) {
        if (nbtBase == null || nbtBase.func_82582_d()) {
            return ItemStack.field_190927_a;
        }
        if (nbtBase instanceof NBTTagString) {
            return parseItem(((NBTTagString)nbtBase).func_150285_a_());
        }
        if (!(nbtBase instanceof NBTTagCompound)) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound nbt = (NBTTagCompound)nbtBase;
        if (nbt.func_150297_b("item", 8)) {
            return parseItem(nbt.func_74779_i("item"));
        }
        if (!nbt.func_74764_b("Count")) {
            nbt.func_74774_a("Count", (byte)1);
        }
        final ItemStack stack = new ItemStack(nbt);
        return stack.func_190926_b() ? ItemStack.field_190927_a : stack;
    }
}
