// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IMultiModeItem
{
    default int getMode(final ItemStack stack) {
        return stack.func_77942_o() ? stack.func_77978_p().func_74762_e("Mode") : 0;
    }
    
    default boolean setMode(final ItemStack stack, final int mode) {
        if (this.getNumModes(stack) <= 1) {
            return false;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        if (mode < this.getNumModes(stack)) {
            stack.func_77978_p().func_74768_a("Mode", mode);
            return true;
        }
        return false;
    }
    
    default boolean incrMode(final ItemStack stack) {
        if (this.getNumModes(stack) <= 1) {
            return false;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        int curMode = this.getMode(stack);
        if (++curMode >= this.getNumModes(stack)) {
            curMode = 0;
        }
        stack.func_77978_p().func_74768_a("Mode", curMode);
        return true;
    }
    
    default boolean decrMode(final ItemStack stack) {
        if (this.getNumModes(stack) <= 1) {
            return false;
        }
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        int curMode = this.getMode(stack);
        if (--curMode <= 0) {
            curMode = this.getNumModes(stack) - 1;
        }
        stack.func_77978_p().func_74768_a("Mode", curMode);
        return true;
    }
    
    default int getNumModes(final ItemStack stack) {
        return 2;
    }
    
    default void onModeChange(final EntityPlayer player, final ItemStack stack) {
    }
}
