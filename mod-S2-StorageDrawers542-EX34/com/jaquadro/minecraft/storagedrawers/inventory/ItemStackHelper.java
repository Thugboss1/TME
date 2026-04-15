// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.CapabilityDispatcher;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.lang.reflect.Field;

public class ItemStackHelper
{
    private static boolean initialized;
    private static Field itemField;
    private static Field itemDamageField;
    private static Field stackTagCompoundField;
    private static Field capabilitiesField;
    
    public static Item getTrueItem(@Nonnull final ItemStack stack) {
        if (!ItemStackHelper.initialized) {
            return stack.func_77973_b();
        }
        try {
            return (Item)ItemStackHelper.itemField.get(stack);
        }
        catch (final IllegalAccessException e) {
            return stack.func_77973_b();
        }
    }
    
    @Nonnull
    public static ItemStack getItemPrototype(@Nonnull final ItemStack stack) {
        if (!ItemStackHelper.initialized) {
            return stack.func_77946_l();
        }
        try {
            final CapabilityDispatcher capabilities = (CapabilityDispatcher)ItemStackHelper.capabilitiesField.get(stack);
            final Item item = (Item)ItemStackHelper.itemField.get(stack);
            final int itemDamage = ItemStackHelper.itemDamageField.getInt(stack);
            final NBTTagCompound stackTagCompound = (NBTTagCompound)ItemStackHelper.stackTagCompoundField.get(stack);
            final ItemStack proto = new ItemStack(item, 1, itemDamage, (capabilities != null) ? capabilities.serializeNBT() : null);
            if (stackTagCompound != null) {
                proto.func_77982_d(stackTagCompound);
            }
            return proto;
        }
        catch (final IllegalAccessException e) {
            return stack.func_77946_l();
        }
    }
    
    @Nonnull
    public static ItemStack encodeItemStack(@Nonnull final ItemStack stack) {
        if (!stack.func_190926_b()) {
            return stack;
        }
        final ItemStack proto = getItemPrototype(stack);
        if (proto.func_190926_b()) {
            return stack;
        }
        NBTTagCompound tag = proto.func_77978_p();
        if (tag == null) {
            tag = new NBTTagCompound();
            proto.func_77982_d(tag);
        }
        tag.func_74768_a("__storagedrawers_count", stack.func_190916_E());
        return proto;
    }
    
    public static ItemStack encodeItemStack(@Nonnull final ItemStack proto, final int count) {
        if (!proto.func_190926_b() && count > 0 && count < 128) {
            final ItemStack stack = proto.func_77946_l();
            stack.func_190920_e(count);
            return stack;
        }
        if (count == 0 || count >= 128) {
            final ItemStack stack = proto.func_77946_l();
            NBTTagCompound tag = stack.func_77978_p();
            if (tag == null) {
                tag = new NBTTagCompound();
                stack.func_77982_d(tag);
            }
            tag.func_74768_a("__storagedrawers_count", count);
            return stack;
        }
        return proto.func_77946_l();
    }
    
    public static ItemStack decodeItemStack(@Nonnull final ItemStack stack) {
        NBTTagCompound tag = stack.func_77978_p();
        if (tag == null) {
            return stack;
        }
        if (tag.func_74764_b("__storagedrawers_count")) {
            final ItemStack decode = stack.func_77946_l();
            decode.func_190920_e(tag.func_74762_e("__storagedrawers_count"));
            tag = decode.func_77978_p();
            if (tag != null) {
                decode.func_77978_p().func_82580_o("__storagedrawers_count");
                if (tag.func_186856_d() == 0) {
                    decode.func_77982_d((NBTTagCompound)null);
                }
            }
            return decode;
        }
        return stack;
    }
    
    public static boolean isStackEncoded(@Nonnull final ItemStack stack) {
        final NBTTagCompound tag = stack.func_77978_p();
        return tag != null && tag.func_74764_b("__storagedrawers_count");
    }
    
    static {
        try {
            ItemStackHelper.itemField = ReflectionHelper.findField((Class)ItemStack.class, new String[] { "item", "field_151002_e" });
            ItemStackHelper.itemDamageField = ReflectionHelper.findField((Class)ItemStack.class, new String[] { "itemDamage", "field_77991_e" });
            ItemStackHelper.stackTagCompoundField = ReflectionHelper.findField((Class)ItemStack.class, new String[] { "stackTagCompound", "field_77990_d" });
            ItemStackHelper.capabilitiesField = ReflectionHelper.findField((Class)ItemStack.class, new String[] { "capabilities" });
            ItemStackHelper.itemField.setAccessible(true);
            ItemStackHelper.itemDamageField.setAccessible(true);
            ItemStackHelper.stackTagCompoundField.setAccessible(true);
            ItemStackHelper.capabilitiesField.setAccessible(true);
            ItemStackHelper.initialized = true;
        }
        catch (final ReflectionHelper.UnableToFindFieldException e) {
            ItemStackHelper.initialized = false;
        }
    }
}
