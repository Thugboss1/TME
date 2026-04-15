// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.inventory;

import net.minecraft.item.Item;
import forestry.api.mail.IStamps;
import net.minecraft.init.Items;
import forestry.core.utils.ItemStackUtil;
import forestry.core.utils.SlotUtil;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import forestry.core.inventory.InventoryAdapter;

public class InventoryTradeStation extends InventoryAdapter
{
    public InventoryTradeStation() {
        super(40, "INV");
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        final List<Integer> slots = new ArrayList<Integer>();
        for (int i = 5; i < 11; ++i) {
            slots.add(i);
        }
        for (int i = 11; i < 15; ++i) {
            slots.add(i);
        }
        for (int i = 15; i < 30; ++i) {
            slots.add(i);
        }
        for (int i = 30; i < 40; ++i) {
            slots.add(i);
        }
        final int[] slotsInt = new int[slots.size()];
        for (int j = 0; j < slots.size(); ++j) {
            slotsInt[j] = slots.get(j);
        }
        return slotsInt;
    }
    
    @Override
    public boolean func_180461_b(final int slot, final ItemStack itemStack, final EnumFacing side) {
        return SlotUtil.isSlotInRange(slot, 15, 15);
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        if (SlotUtil.isSlotInRange(slotIndex, 30, 10)) {
            for (int i = 0; i < 1; ++i) {
                final ItemStack tradeGood = this.func_70301_a(0 + i);
                if (ItemStackUtil.isIdenticalItem(tradeGood, itemStack)) {
                    return true;
                }
            }
            return false;
        }
        if (SlotUtil.isSlotInRange(slotIndex, 5, 6)) {
            final Item item = itemStack.func_77973_b();
            return item == Items.field_151121_aF;
        }
        if (SlotUtil.isSlotInRange(slotIndex, 11, 4)) {
            final Item item = itemStack.func_77973_b();
            return item instanceof IStamps;
        }
        return false;
    }
    
    @Override
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return this.canSlotAccept(i, itemstack);
    }
}
