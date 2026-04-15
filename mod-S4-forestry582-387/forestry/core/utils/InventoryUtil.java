// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import forestry.core.circuits.ISocketable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.common.Optional;
import forestry.modules.ModuleHelper;
import net.minecraft.util.EnumFacing;
import forestry.core.tiles.AdjacentTileCache;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import forestry.core.inventory.StandardStackFilters;
import forestry.core.inventory.ItemHandlerInventoryManipulator;
import net.minecraftforge.items.IItemHandler;

public abstract class InventoryUtil
{
    public static boolean moveItemStack(final IItemHandler source, final IItemHandler dest) {
        final ItemHandlerInventoryManipulator manipulator = new ItemHandlerInventoryManipulator(source);
        return manipulator.transferOneStack(dest, StandardStackFilters.ALL);
    }
    
    public static boolean moveItemStack(final IItemHandler source, final Iterable<IItemHandler> destinations) {
        for (final IItemHandler dest : destinations) {
            if (moveItemStack(source, dest)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean moveOneItemToPipe(final IItemHandler source, final AdjacentTileCache tileCache) {
        return moveOneItemToPipe(source, tileCache, EnumFacing.values());
    }
    
    public static boolean moveOneItemToPipe(final IItemHandler source, final AdjacentTileCache tileCache, final EnumFacing[] directions) {
        return ModuleHelper.isModuleEnabled("forestry_compat", "buildcraft.transport") && internal_moveOneItemToPipe(source, tileCache, directions);
    }
    
    @Optional.Method(modid = "buildcraftapi_transport")
    private static boolean internal_moveOneItemToPipe(final IItemHandler source, final AdjacentTileCache tileCache, final EnumFacing[] directions) {
        return false;
    }
    
    public static boolean removeSets(final IInventory inventory, final int count, final NonNullList<ItemStack> set, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean oreDictionary, final boolean craftingTools, final boolean doRemove) {
        final NonNullList<ItemStack> stock = getStacks(inventory);
        if (doRemove) {
            final NonNullList<ItemStack> removed = removeSets(inventory, count, set, player, stowContainer, oreDictionary, craftingTools);
            return removed != null && removed.size() >= count;
        }
        return ItemStackUtil.containsSets(set, stock, oreDictionary, craftingTools) >= count;
    }
    
    public static boolean removeSets(final IInventory inventory, final int count, final NonNullList<ItemStack> set, final NonNullList<String> oreDicts, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean craftingTools, final boolean doRemove) {
        final NonNullList<ItemStack> stock = getStacks(inventory);
        if (doRemove) {
            final NonNullList<ItemStack> removed = removeSets(inventory, count, set, oreDicts, player, stowContainer, craftingTools);
            return removed != null && removed.size() >= count;
        }
        return ItemStackUtil.containsSets(set, stock, oreDicts, craftingTools) >= count;
    }
    
    public static boolean deleteExactSet(final IInventory inventory, final NonNullList<ItemStack> required) {
        final NonNullList<ItemStack> offered = getStacks(inventory);
        final NonNullList<ItemStack> condensedRequired = ItemStackUtil.condenseStacks(required);
        final NonNullList<ItemStack> condensedOffered = ItemStackUtil.condenseStacks(offered);
        for (final ItemStack req : condensedRequired) {
            if (!containsExactStack(req, condensedOffered)) {
                return false;
            }
        }
        for (final ItemStack itemStack : condensedRequired) {
            deleteExactStack(inventory, itemStack);
        }
        return true;
    }
    
    private static boolean containsExactStack(final ItemStack req, final NonNullList<ItemStack> condensedOffered) {
        for (final ItemStack offer : condensedOffered) {
            if (offer.func_190916_E() >= req.func_190916_E() && ItemStackUtil.areItemStacksEqualIgnoreCount(req, offer)) {
                return true;
            }
        }
        return false;
    }
    
    private static void deleteExactStack(final IInventory inventory, final ItemStack itemStack) {
        int count = itemStack.func_190916_E();
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            final ItemStack stackInSlot = inventory.func_70301_a(j);
            if (!stackInSlot.func_190926_b() && ItemStackUtil.areItemStacksEqualIgnoreCount(itemStack, stackInSlot)) {
                final ItemStack removed = inventory.func_70298_a(j, count);
                count -= removed.func_190916_E();
                if (count == 0) {
                    return;
                }
            }
        }
    }
    
    @Nullable
    public static NonNullList<ItemStack> removeSets(final IInventory inventory, final int count, final NonNullList<ItemStack> set, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean oreDictionary, final boolean craftingTools) {
        final NonNullList<ItemStack> removed = (NonNullList<ItemStack>)NonNullList.func_191197_a(set.size(), (Object)ItemStack.field_190927_a);
        final NonNullList<ItemStack> stock = getStacks(inventory);
        if (ItemStackUtil.containsSets(set, stock, oreDictionary, craftingTools) < count) {
            return null;
        }
        for (int i = 0; i < set.size(); ++i) {
            final ItemStack itemStack = (ItemStack)set.get(i);
            if (!itemStack.func_190926_b()) {
                final ItemStack stackToRemove = itemStack.func_77946_l();
                stackToRemove.func_190920_e(stackToRemove.func_190916_E() * count);
                ItemStack removedStack = removeStack(inventory, stackToRemove, player, stowContainer, false, false);
                if (removedStack.func_190926_b()) {
                    removedStack = removeStack(inventory, stackToRemove, player, stowContainer, oreDictionary, craftingTools);
                }
                removed.set(i, (Object)removedStack);
            }
        }
        return removed;
    }
    
    @Nullable
    public static NonNullList<ItemStack> removeSets(final IInventory inventory, final int count, final NonNullList<ItemStack> set, final NonNullList<String> oreDicts, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean craftingTools) {
        final NonNullList<ItemStack> removed = (NonNullList<ItemStack>)NonNullList.func_191197_a(set.size(), (Object)ItemStack.field_190927_a);
        final NonNullList<ItemStack> stock = getStacks(inventory);
        if (ItemStackUtil.containsSets(set, stock, oreDicts, craftingTools) < count) {
            return null;
        }
        for (int i = 0; i < set.size(); ++i) {
            final ItemStack itemStack = (ItemStack)set.get(i);
            if (!itemStack.func_190926_b()) {
                final ItemStack stackToRemove = itemStack.func_77946_l();
                stackToRemove.func_190920_e(stackToRemove.func_190916_E() * count);
                ItemStack removedStack = removeStack(inventory, stackToRemove, null, player, stowContainer, false);
                if (removedStack.func_190926_b()) {
                    removedStack = removeStack(inventory, stackToRemove, (String)oreDicts.get(i), player, stowContainer, craftingTools);
                }
                removed.set(i, (Object)removedStack);
            }
        }
        return removed;
    }
    
    private static ItemStack removeStack(final IInventory inventory, final ItemStack stackToRemove, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean oreDictionary, final boolean craftingTools) {
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            final ItemStack stackInSlot = inventory.func_70301_a(j);
            if (!stackInSlot.func_190926_b() && ItemStackUtil.isCraftingEquivalent(stackToRemove, stackInSlot, oreDictionary, craftingTools)) {
                final ItemStack removed = inventory.func_70298_a(j, stackToRemove.func_190916_E());
                stackToRemove.func_190918_g(removed.func_190916_E());
                if (stowContainer && stackToRemove.func_77973_b().hasContainerItem(stackToRemove)) {
                    stowContainerItem(removed, inventory, j, player);
                }
                if (stackToRemove.func_190926_b()) {
                    return removed;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private static ItemStack removeStack(final IInventory inventory, final ItemStack stackToRemove, @Nullable final String oreDictOfStack, @Nullable final EntityPlayer player, final boolean stowContainer, final boolean craftingTools) {
        for (int j = 0; j < inventory.func_70302_i_(); ++j) {
            final ItemStack stackInSlot = inventory.func_70301_a(j);
            if (!stackInSlot.func_190926_b() && ItemStackUtil.isCraftingEquivalent(stackToRemove, stackInSlot, oreDictOfStack, craftingTools)) {
                final ItemStack removed = inventory.func_70298_a(j, stackToRemove.func_190916_E());
                stackToRemove.func_190918_g(removed.func_190916_E());
                if (stowContainer && stackToRemove.func_77973_b().hasContainerItem(stackToRemove)) {
                    stowContainerItem(removed, inventory, j, player);
                }
                if (stackToRemove.func_190926_b()) {
                    return removed;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean contains(final IInventory inventory, final NonNullList<ItemStack> query) {
        return contains(inventory, query, 0, inventory.func_70302_i_());
    }
    
    public static boolean contains(final IInventory inventory, final NonNullList<ItemStack> query, final int startSlot, final int slots) {
        final NonNullList<ItemStack> stock = getStacks(inventory, startSlot, slots);
        return ItemStackUtil.containsSets(query, stock) > 0;
    }
    
    public static boolean containsPercent(final IInventory inventory, final float percent) {
        return containsPercent(inventory, percent, 0, inventory.func_70302_i_());
    }
    
    public static boolean containsPercent(final IInventory inventory, final float percent, final int slot1, final int length) {
        int amount = 0;
        int stackMax = 0;
        for (final ItemStack itemStack : getStacks(inventory, slot1, length)) {
            if (itemStack == null) {
                stackMax += 64;
            }
            else {
                amount += itemStack.func_190916_E();
                stackMax += itemStack.func_77976_d();
            }
        }
        return stackMax != 0 && amount / (float)stackMax >= percent;
    }
    
    public static boolean isEmpty(final IInventory inventory, final int slotStart, final int slotCount) {
        for (int i = slotStart; i < slotStart + slotCount; ++i) {
            if (!inventory.func_70301_a(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public static NonNullList<ItemStack> getStacks(final IInventory inventory) {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(inventory.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            stacks.set(i, (Object)inventory.func_70301_a(i));
        }
        return stacks;
    }
    
    public static NonNullList<ItemStack> getStacks(final IInventory inventory, final int slot1, final int length) {
        final NonNullList<ItemStack> result = (NonNullList<ItemStack>)NonNullList.func_191197_a(length, (Object)ItemStack.field_190927_a);
        for (int i = slot1; i < slot1 + length; ++i) {
            result.set(i - slot1, (Object)inventory.func_70301_a(i));
        }
        return result;
    }
    
    public static NonNullList<String> getOreDictAsList(final String[][] oreDicts) {
        final NonNullList<String> result = (NonNullList<String>)NonNullList.func_191197_a(9, (Object)"");
        if (oreDicts == null || oreDicts.length == 0) {
            return result;
        }
        for (int i = 0; i < oreDicts.length; ++i) {
            for (int d = 0; d < oreDicts[i].length; ++d) {
                result.set(i * 3 + d, (Object)oreDicts[d][i]);
            }
        }
        return result;
    }
    
    public static boolean tryAddStacksCopy(final IInventory inventory, final NonNullList<ItemStack> stacks, final int startSlot, final int slots, final boolean all) {
        for (final ItemStack stack : stacks) {
            if (stack != null) {
                if (stack.func_190926_b()) {
                    continue;
                }
                if (!tryAddStack(inventory, stack.func_77946_l(), startSlot, slots, all)) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    public static boolean tryAddStack(final IInventory inventory, final ItemStack stack, final boolean all) {
        return tryAddStack(inventory, stack, 0, inventory.func_70302_i_(), all, true);
    }
    
    public static boolean tryAddStack(final IInventory inventory, final ItemStack stack, final boolean all, final boolean doAdd) {
        return tryAddStack(inventory, stack, 0, inventory.func_70302_i_(), all, doAdd);
    }
    
    public static boolean tryAddStack(final IInventory inventory, final ItemStack stack, final int startSlot, final int slots, final boolean all) {
        return tryAddStack(inventory, stack, startSlot, slots, all, true);
    }
    
    public static boolean tryAddStack(final IInventory inventory, final ItemStack stack, final int startSlot, final int slots, final boolean all, final boolean doAdd) {
        final int added = addStack(inventory, stack, startSlot, slots, false);
        final boolean success = all ? (added == stack.func_190916_E()) : (added > 0);
        if (success && doAdd) {
            addStack(inventory, stack, startSlot, slots, true);
        }
        return success;
    }
    
    public static int addStack(final IInventory inventory, final ItemStack stack, final boolean doAdd) {
        return addStack(inventory, stack, 0, inventory.func_70302_i_(), doAdd);
    }
    
    public static int addStack(final IInventory inventory, final ItemStack stack, final int startSlot, final int slots, final boolean doAdd) {
        if (stack.func_190926_b()) {
            return 0;
        }
        int added = 0;
        for (int i = startSlot; i < startSlot + slots; ++i) {
            final ItemStack inventoryStack = inventory.func_70301_a(i);
            if (!inventoryStack.func_190926_b()) {
                if (inventoryStack.func_77985_e()) {
                    if (inventoryStack.func_77969_a(stack)) {
                        if (ItemStack.func_77970_a(inventoryStack, stack)) {
                            final int remain = stack.func_190916_E() - added;
                            final int space = inventoryStack.func_77976_d() - inventoryStack.func_190916_E();
                            if (space > 0) {
                                if (space >= remain) {
                                    if (doAdd) {
                                        inventoryStack.func_190917_f(remain);
                                    }
                                    return stack.func_190916_E();
                                }
                                if (doAdd) {
                                    inventoryStack.func_190920_e(inventoryStack.func_77976_d());
                                }
                                added += space;
                            }
                        }
                    }
                }
            }
        }
        if (added >= stack.func_190916_E()) {
            return added;
        }
        for (int i = startSlot; i < startSlot + slots; ++i) {
            if (inventory.func_70301_a(i).func_190926_b()) {
                if (doAdd) {
                    inventory.func_70299_a(i, stack.func_77946_l());
                    inventory.func_70301_a(i).func_190920_e(stack.func_190916_E() - added);
                }
                return stack.func_190916_E();
            }
        }
        return added;
    }
    
    public static boolean stowInInventory(final ItemStack itemstack, final IInventory inventory, final boolean doAdd) {
        return stowInInventory(itemstack, inventory, doAdd, 0, inventory.func_70302_i_());
    }
    
    public static boolean stowInInventory(final ItemStack itemstack, final IInventory inventory, final boolean doAdd, final int slot1, final int count) {
        boolean added = false;
        for (int i = slot1; i < slot1 + count; ++i) {
            final ItemStack inventoryStack = inventory.func_70301_a(i);
            if (inventoryStack.func_190926_b()) {
                if (doAdd) {
                    inventory.func_70299_a(i, itemstack.func_77946_l());
                    itemstack.func_190920_e(0);
                }
                return true;
            }
            if (inventoryStack.func_190916_E() < inventoryStack.func_77976_d()) {
                if (inventoryStack.func_77969_a(itemstack)) {
                    if (ItemStack.func_77970_a(inventoryStack, itemstack)) {
                        final int space = inventoryStack.func_77976_d() - inventoryStack.func_190916_E();
                        if (space > itemstack.func_190916_E()) {
                            if (doAdd) {
                                inventoryStack.func_190917_f(itemstack.func_190916_E());
                                itemstack.func_190920_e(0);
                            }
                            return true;
                        }
                        if (doAdd) {
                            inventoryStack.func_190920_e(inventoryStack.func_77976_d());
                            itemstack.func_190918_g(space);
                        }
                        added = true;
                    }
                }
            }
        }
        return added;
    }
    
    public static void stowContainerItem(final ItemStack itemstack, final IInventory stowing, final int slotIndex, @Nullable final EntityPlayer player) {
        if (!itemstack.func_77973_b().hasContainerItem(itemstack)) {
            return;
        }
        final ItemStack container = ForgeHooks.getContainerItem(itemstack);
        if (!container.func_190926_b() && !tryAddStack(stowing, container, slotIndex, 1, true) && !tryAddStack(stowing, container, true) && player != null) {
            player.func_71019_a(container, true);
        }
    }
    
    public static void deepCopyInventoryContents(final IInventory source, final IInventory destination) {
        if (source.func_70302_i_() != destination.func_70302_i_()) {
            throw new IllegalArgumentException("Inventory sizes do not match. Source: " + source + ", Destination: " + destination);
        }
        for (int i = 0; i < source.func_70302_i_(); ++i) {
            ItemStack stack = source.func_70301_a(i);
            if (!stack.func_190926_b()) {
                stack = stack.func_77946_l();
            }
            destination.func_70299_a(i, stack);
        }
    }
    
    public static void dropInventory(final IInventory inventory, final World world, final double x, final double y, final double z) {
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            final ItemStack itemstack = inventory.func_70301_a(slot);
            dropItemStackFromInventory(itemstack, world, x, y, z);
            inventory.func_70299_a(slot, ItemStack.field_190927_a);
        }
    }
    
    public static void dropInventory(final IInventory inventory, final World world, final BlockPos pos) {
        dropInventory(inventory, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static void dropSockets(final ISocketable socketable, final World world, final double x, final double y, final double z) {
        for (int slot = 0; slot < socketable.getSocketCount(); ++slot) {
            final ItemStack itemstack = socketable.getSocket(slot);
            dropItemStackFromInventory(itemstack, world, x, y, z);
            socketable.setSocket(slot, ItemStack.field_190927_a);
        }
    }
    
    public static void dropSockets(final ISocketable socketable, final World world, final BlockPos pos) {
        dropSockets(socketable, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static void dropItemStackFromInventory(final ItemStack itemStack, final World world, final double x, final double y, final double z) {
        if (itemStack.func_190926_b()) {
            return;
        }
        final float f = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
        final float f2 = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
        final float f3 = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
        while (!itemStack.func_190926_b()) {
            int stackPartial = world.field_73012_v.nextInt(21) + 10;
            if (stackPartial > itemStack.func_190916_E()) {
                stackPartial = itemStack.func_190916_E();
            }
            final ItemStack drop = itemStack.func_77979_a(stackPartial);
            final EntityItem entityitem = new EntityItem(world, x + f, y + f2, z + f3, drop);
            final float accel = 0.05f;
            entityitem.field_70159_w = (float)world.field_73012_v.nextGaussian() * accel;
            entityitem.field_70181_x = (float)world.field_73012_v.nextGaussian() * accel + 0.2f;
            entityitem.field_70179_y = (float)world.field_73012_v.nextGaussian() * accel;
            world.func_72838_d((Entity)entityitem);
        }
    }
    
    public static void readFromNBT(final IInventory inventory, final NBTTagCompound nbttagcompound) {
        if (!nbttagcompound.func_74764_b(inventory.func_70005_c_())) {
            return;
        }
        final NBTTagList nbttaglist = nbttagcompound.func_150295_c(inventory.func_70005_c_(), 10);
        for (int j = 0; j < nbttaglist.func_74745_c(); ++j) {
            final NBTTagCompound nbttagcompound2 = nbttaglist.func_150305_b(j);
            int index;
            if (nbttagcompound2.func_150297_b("Slot", 1)) {
                index = nbttagcompound2.func_74771_c("Slot");
            }
            else {
                index = nbttagcompound2.func_74762_e("Slot");
            }
            inventory.func_70299_a(index, new ItemStack(nbttagcompound2));
        }
    }
    
    public static void writeToNBT(final IInventory inventory, final NBTTagCompound nbttagcompound) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (!inventory.func_70301_a(i).func_190926_b()) {
                final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                nbttagcompound2.func_74768_a("Slot", i);
                inventory.func_70301_a(i).func_77955_b(nbttagcompound2);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
            }
        }
        nbttagcompound.func_74782_a(inventory.func_70005_c_(), (NBTBase)nbttaglist);
    }
}
