// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.utils;

import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandlerModifiable;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.items.IItemHandler;

public class InventoryUtils
{
    public static NBTTagList invToNBT(final IItemHandler itemHandler, final int amount) {
        final NBTTagList nbtTagList = new NBTTagList();
        final List<ItemStack> compressed = compressInventory(itemHandler);
        for (int i = 0; i < compressed.size() && i <= amount; ++i) {
            final ItemStack stack = compressed.get(i);
            if (!stack.func_190926_b()) {
                final NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.func_74768_a("Slot", i);
                writeStack(stack, itemTag);
                nbtTagList.func_74742_a((NBTBase)itemTag);
            }
        }
        return nbtTagList;
    }
    
    public static void populateInv(final IItemHandlerModifiable itemHandler, final NBTTagList tagList) {
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound itemTags = tagList.func_150305_b(i);
            final int slot = itemTags.func_74762_e("Slot");
            if (slot >= 0 && slot < itemHandler.getSlots()) {
                itemHandler.setStackInSlot(slot, readStack(itemTags));
            }
        }
    }
    
    public static void writeStack(final ItemStack stack, final NBTTagCompound tagCompound) {
        stack.func_77955_b(tagCompound);
        tagCompound.func_74768_a("CountI", stack.func_190916_E());
    }
    
    public static ItemStack readStack(final NBTTagCompound tagCompound) {
        final ItemStack stack = new ItemStack(tagCompound);
        stack.func_190920_e(tagCompound.func_74762_e("CountI"));
        return stack;
    }
    
    public static List<ItemStack> compressInventory(final IItemHandler itemHandler) {
        final List<ItemStack> compressed = new ArrayList<ItemStack>();
        for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
            final ItemStack stack = itemHandler.getStackInSlot(slot);
            if (!stack.func_190926_b()) {
                addStack(compressed, stack);
            }
        }
        return compressed;
    }
    
    public static void addStack(final List<ItemStack> stacks, final ItemStack stack) {
        for (final ItemStack invStack : stacks) {
            if (ItemHandlerHelper.canItemStacksStack(invStack, stack)) {
                invStack.func_190917_f(stack.func_190916_E());
                return;
            }
        }
        stacks.add(stack.func_77946_l());
    }
}
