// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.inventory;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class InventoryHelper
{
    public static ItemStack checkItems(final InventorySlot.IInventorySlotInventory inventory, final Item[] items, final int[] amounts, final int[] meta) {
        if (inventory.func_70302_i_() != amounts.length || amounts.length != meta.length || items.length != amounts.length) {
            throw new IllegalArgumentException("There has to be one amount and meta value for each slot");
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            final int actual = stack.func_190926_b() ? 0 : (stack.func_77973_b().equals(items[i]) ? ((meta[i] == 32767 || stack.func_77960_j() == meta[i] || (meta[i] < 0 && stack.func_77960_j() >= -meta[i])) ? stack.func_190916_E() : 0) : 0);
            if (actual < amounts[i]) {
                return new ItemStack(items[i], amounts[i] - actual, (meta[i] == 32767) ? 0 : ((meta[i] < 0) ? (-meta[i]) : meta[i]));
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static void removeItems(final InventorySlot.IInventorySlotInventory inventory, final int[] amounts) {
        if (inventory.func_70302_i_() != amounts.length) {
            throw new IllegalArgumentException("There has to be one amount and meta value for each slot");
        }
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b() && amounts[i] > 0) {
                stack.func_190917_f(-amounts[i]);
                if (stack.func_190926_b()) {
                    inventory.func_70304_b(i);
                }
            }
        }
    }
    
    @Nullable
    public static IItemHandler tryGetItemHandler(final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c().hasTileEntity(state)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
                return (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            }
        }
        return null;
    }
}
