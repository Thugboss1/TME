// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ToolConfigHelper
{
    public static int getProfile(final ItemStack stack) {
        if (stack.func_77978_p() == null || !stack.func_77978_p().func_74764_b("ToolProfile")) {
            return 0;
        }
        return stack.func_77978_p().func_74771_c("ToolProfile");
    }
    
    public static String getProfileName(final ItemStack stack, final int profile) {
        if (stack.func_77978_p() == null || !stack.func_77978_p().func_74764_b("ToolProfileName" + profile)) {
            return "Profile " + (profile + 1);
        }
        return stack.func_77978_p().func_74779_i("ToolProfileName" + profile);
    }
    
    public static void setProfileName(final ItemStack stack, final int profile, final String name) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74778_a("ToolProfileName" + profile, name);
    }
    
    public static void incrementProfile(final ItemStack stack) {
        final IConfigurableItem item = getTool(stack);
        if (item == null || item.getProfileCount(stack) == 1) {
            return;
        }
        int profile = getProfile(stack);
        if (++profile >= item.getProfileCount(stack)) {
            profile = 0;
        }
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74774_a("ToolProfile", (byte)profile);
    }
    
    public static NBTTagCompound getFieldStorage(final ItemStack stack) {
        final String tag = "Profile_" + getProfile(stack);
        return stack.func_190925_c(tag);
    }
    
    public static boolean getBooleanField(final String fieldName, final ItemStack stack) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return false;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return false;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof BooleanConfigField) {
            field.readFromNBT(getFieldStorage(stack));
            return (int)field.getValue() == 1;
        }
        return false;
    }
    
    public static boolean setBooleanField(final String fieldName, final ItemStack stack, final boolean value) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return false;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return false;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof BooleanConfigField) {
            ((BooleanConfigField)field).value = (value ? 1 : 0);
            field.writeToNBT(getFieldStorage(stack));
            return true;
        }
        return false;
    }
    
    public static int getIntegerField(final String fieldName, final ItemStack stack) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return 0;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return 0;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof IntegerConfigField) {
            field.readFromNBT(getFieldStorage(stack));
            return (int)field.getValue();
        }
        return 0;
    }
    
    public static boolean setIntegerField(final String fieldName, final ItemStack stack, final int value) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return false;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return false;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof IntegerConfigField) {
            ((IntegerConfigField)field).value = value;
            field.writeToNBT(getFieldStorage(stack));
            return true;
        }
        return false;
    }
    
    public static double getDoubleField(final String fieldName, final ItemStack stack) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return 0.0;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return 0.0;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof DoubleConfigField) {
            field.readFromNBT(getFieldStorage(stack));
            return (double)field.getValue();
        }
        return 0.0;
    }
    
    public static boolean setDoubleField(final String fieldName, final ItemStack stack, final double value) {
        final IConfigurableItem item = getTool(stack);
        if (item == null) {
            return false;
        }
        final ItemConfigFieldRegistry fieldRegistry = item.getFields(stack, new ItemConfigFieldRegistry());
        if (fieldRegistry.getField(fieldName) == null) {
            return false;
        }
        final IItemConfigField field = fieldRegistry.getField(fieldName);
        if (field instanceof DoubleConfigField) {
            ((DoubleConfigField)field).value = value;
            field.writeToNBT(getFieldStorage(stack));
            return true;
        }
        return false;
    }
    
    private static IConfigurableItem getTool(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof IConfigurableItem)) {
            return null;
        }
        return (IConfigurableItem)stack.func_77973_b();
    }
}
