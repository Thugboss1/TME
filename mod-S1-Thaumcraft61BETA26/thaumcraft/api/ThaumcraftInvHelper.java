// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api;

import thaumcraft.common.lib.utils.InventoryUtils;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.tileentity.TileEntity;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.VanillaInventoryCodeHooks;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ThaumcraftInvHelper
{
    public static IItemHandler getItemHandlerAt(final World world, final BlockPos pos, final EnumFacing side) {
        final Pair<IItemHandler, Object> dest = (Pair<IItemHandler, Object>)VanillaInventoryCodeHooks.getItemHandler(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), side);
        if (dest != null && dest.getLeft() != null) {
            return (IItemHandler)dest.getLeft();
        }
        final TileEntity tileentity = world.func_175625_s(pos);
        if (tileentity != null && tileentity instanceof IInventory) {
            return wrapInventory((IInventory)tileentity, side);
        }
        return null;
    }
    
    public static IItemHandler wrapInventory(final IInventory inventory, final EnumFacing side) {
        return (IItemHandler)((inventory instanceof ISidedInventory) ? new SidedInvWrapper((ISidedInventory)inventory, side) : new InvWrapper(inventory));
    }
    
    public static boolean areItemStackTagsEqualRelaxed(final ItemStack prime, final ItemStack other) {
        return (prime.func_190926_b() && other.func_190926_b()) || (!prime.func_190926_b() && !other.func_190926_b() && (prime.func_77978_p() == null || compareTagsRelaxed(prime.func_77978_p(), other.func_77978_p())));
    }
    
    public static boolean compareTagsRelaxed(final NBTTagCompound prime, final NBTTagCompound other) {
        for (final String key : prime.func_150296_c()) {
            if (!other.func_74764_b(key) || !prime.func_74781_a(key).equals((Object)other.func_74781_a(key))) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean areItemStacksEqualForCrafting(final ItemStack stack0, final Object in) {
        if (stack0 == null && in != null) {
            return false;
        }
        if (stack0 != null && in == null) {
            return false;
        }
        if (stack0 == null && in == null) {
            return true;
        }
        if (in instanceof Object[]) {
            return true;
        }
        if (in instanceof String) {
            final List<ItemStack> l = (List<ItemStack>)OreDictionary.getOres((String)in, false);
            return containsMatch(false, new ItemStack[] { stack0 }, l);
        }
        if (in instanceof ItemStack) {
            final boolean t1 = !stack0.func_77942_o() || areItemStackTagsEqualForCrafting(stack0, (ItemStack)in);
            return t1 && OreDictionary.itemMatches((ItemStack)in, stack0, false);
        }
        return false;
    }
    
    public static boolean containsMatch(final boolean strict, final ItemStack[] inputs, final List<ItemStack> targets) {
        for (final ItemStack input : inputs) {
            for (final ItemStack target : targets) {
                if (OreDictionary.itemMatches(target, input, strict) && ItemStack.func_77970_a(target, input)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean areItemsEqual(final ItemStack s1, final ItemStack s2) {
        if (s1.func_77984_f() && s2.func_77984_f()) {
            return s1.func_77973_b() == s2.func_77973_b();
        }
        return s1.func_77973_b() == s2.func_77973_b() && s1.func_77952_i() == s2.func_77952_i();
    }
    
    public static boolean areItemStackTagsEqualForCrafting(final ItemStack slotItem, final ItemStack recipeItem) {
        if (recipeItem == null || slotItem == null) {
            return false;
        }
        if (recipeItem.func_77978_p() != null && slotItem.func_77978_p() == null) {
            return false;
        }
        if (recipeItem.func_77978_p() == null) {
            return true;
        }
        for (final String s : recipeItem.func_77978_p().func_150296_c()) {
            if (!slotItem.func_77978_p().func_74764_b(s)) {
                return false;
            }
            if (!slotItem.func_77978_p().func_74781_a(s).toString().equals(recipeItem.func_77978_p().func_74781_a(s).toString())) {
                return false;
            }
        }
        return true;
    }
    
    public static ItemStack insertStackAt(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack, final boolean simulate) {
        final IItemHandler inventory = getItemHandlerAt(world, pos, side);
        if (inventory != null) {
            return ItemHandlerHelper.insertItemStacked(inventory, stack, simulate);
        }
        return stack;
    }
    
    public static ItemStack hasRoomFor(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
        final ItemStack testStack = insertStackAt(world, pos, side, stack.func_77946_l(), true);
        if (testStack.func_190926_b()) {
            return stack.func_77946_l();
        }
        testStack.func_190920_e(stack.func_190916_E() - testStack.func_190916_E());
        return testStack;
    }
    
    public static boolean hasRoomForSome(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
        final ItemStack testStack = insertStackAt(world, pos, side, stack.func_77946_l(), true);
        return stack.func_190916_E() == 0 || testStack.func_190916_E() != stack.func_190916_E();
    }
    
    public static boolean hasRoomForAll(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack) {
        return insertStackAt(world, pos, side, stack.func_77946_l(), true).func_190926_b();
    }
    
    public static int countTotalItemsIn(final IItemHandler inventory, final ItemStack stack, final InvFilter filter) {
        int count = 0;
        if (inventory != null) {
            for (int a = 0; a < inventory.getSlots(); ++a) {
                if (InventoryUtils.areItemStacksEqual(stack, inventory.getStackInSlot(a), filter)) {
                    count += inventory.getStackInSlot(a).func_190916_E();
                }
            }
        }
        return count;
    }
    
    public static int countTotalItemsIn(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack, final InvFilter filter) {
        return countTotalItemsIn(getItemHandlerAt(world, pos, side), stack, filter);
    }
    
    public static class InvFilter
    {
        public boolean igDmg;
        public boolean igNBT;
        public boolean useOre;
        public boolean useMod;
        public boolean relaxedNBT;
        public static final InvFilter STRICT;
        public static final InvFilter BASEORE;
        
        public InvFilter(final boolean ignoreDamage, final boolean ignoreNBT, final boolean useOre, final boolean useMod) {
            this.relaxedNBT = false;
            this.igDmg = ignoreDamage;
            this.igNBT = ignoreNBT;
            this.useOre = useOre;
            this.useMod = useMod;
        }
        
        public InvFilter setRelaxedNBT() {
            this.relaxedNBT = true;
            return this;
        }
        
        static {
            STRICT = new InvFilter(false, false, false, false);
            BASEORE = new InvFilter(false, false, true, false);
        }
    }
}
