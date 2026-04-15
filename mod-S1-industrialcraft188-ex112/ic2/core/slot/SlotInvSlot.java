// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.slot;

import net.minecraft.entity.player.EntityPlayer;
import ic2.core.util.StackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import ic2.core.block.invslot.InvSlot;
import net.minecraft.inventory.Slot;

public class SlotInvSlot extends Slot
{
    public final InvSlot invSlot;
    public final int index;
    
    public SlotInvSlot(final InvSlot invSlot, final int index, final int x, final int y) {
        super((IInventory)invSlot.base, invSlot.base.getBaseIndex(invSlot) + index, x, y);
        this.invSlot = invSlot;
        this.index = index;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.invSlot.accepts(stack);
    }
    
    public ItemStack func_75211_c() {
        return this.invSlot.get(this.index);
    }
    
    public void func_75215_d(final ItemStack stack) {
        this.invSlot.put(this.index, stack);
        this.func_75218_e();
    }
    
    public ItemStack func_75209_a(int amount) {
        if (amount <= 0) {
            return StackUtil.emptyStack;
        }
        final ItemStack stack = this.invSlot.get(this.index);
        if (StackUtil.isEmpty(stack)) {
            return StackUtil.emptyStack;
        }
        amount = Math.min(amount, StackUtil.getSize(stack));
        ItemStack ret;
        if (StackUtil.getSize(stack) == amount) {
            ret = stack;
            this.invSlot.clear(this.index);
        }
        else {
            ret = StackUtil.copyWithSize(stack, amount);
            this.invSlot.put(this.index, StackUtil.decSize(stack, amount));
        }
        this.func_75218_e();
        return ret;
    }
    
    public boolean func_75217_a(final IInventory inventory, final int index) {
        if (inventory != this.invSlot.base) {
            return false;
        }
        final int baseIndex = this.invSlot.base.getBaseIndex(this.invSlot);
        return baseIndex != -1 && baseIndex + this.index == index;
    }
    
    public int func_75219_a() {
        return this.invSlot.getStackSizeLimit();
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, ItemStack stack) {
        stack = super.func_190901_a(player, stack);
        this.invSlot.onPickupFromSlot(player, stack);
        return stack;
    }
}
