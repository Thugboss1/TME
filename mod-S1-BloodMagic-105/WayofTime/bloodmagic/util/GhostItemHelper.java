// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.item.ItemStack;

public class GhostItemHelper
{
    public static void setItemGhostAmount(final ItemStack stack, final int amount) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74768_a("stackSize", amount);
    }
    
    public static int getItemGhostAmount(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74762_e("stackSize");
    }
    
    public static boolean hasGhostAmount(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return false;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74764_b("stackSize");
    }
    
    public static void incrementGhostAmout(final ItemStack stack, final int value) {
        int amount = getItemGhostAmount(stack);
        amount += value;
        setItemGhostAmount(stack, amount);
    }
    
    public static void decrementGhostAmount(final ItemStack stack, final int value) {
        int amount = getItemGhostAmount(stack);
        amount -= value;
        setItemGhostAmount(stack, amount);
    }
    
    public static ItemStack getStackFromGhost(final ItemStack ghostStack) {
        final ItemStack newStack = ghostStack.func_77946_l();
        NBTHelper.checkNBT(newStack);
        final NBTTagCompound tag = newStack.func_77978_p();
        final int amount = getItemGhostAmount(ghostStack);
        tag.func_82580_o("stackSize");
        if (tag.func_82582_d()) {
            newStack.func_77982_d((NBTTagCompound)null);
        }
        newStack.func_190920_e(amount);
        return newStack;
    }
}
