// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import codechicken.lib.util.ItemUtils;
import codechicken.lib.inventory.InventoryUtils;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotDummy extends SlotHandleClicks
{
    public final int stackLimit;
    
    public SlotDummy(final IInventory inv, final int slot, final int x, final int y) {
        this(inv, slot, x, y, 64);
    }
    
    public SlotDummy(final IInventory inv, final int slot, final int x, final int y, final int limit) {
        super(inv, slot, x, y);
        this.stackLimit = limit;
    }
    
    @Override
    public ItemStack slotClick(final ContainerExtended container, final EntityPlayer player, final int button, final ClickType clickType) {
        final ItemStack held = player.field_71071_by.func_70445_o();
        final boolean shift = clickType == ClickType.QUICK_MOVE;
        this.slotClick(held, button, shift);
        return ItemStack.field_190927_a;
    }
    
    public void slotClick(@Nonnull final ItemStack held, final int button, final boolean shift) {
        final ItemStack tstack = this.func_75211_c();
        if (!held.func_190926_b() && (tstack.func_190926_b() || !InventoryUtils.canStack(held, tstack))) {
            int quantity = Math.min(held.func_190916_E(), this.stackLimit);
            if (shift) {
                quantity = Math.min(this.stackLimit, held.func_77976_d() * 16);
            }
            if (button == 1) {
                quantity = 1;
            }
            this.func_75215_d(ItemUtils.copyStack(held, quantity));
        }
        else if (!tstack.func_190926_b()) {
            int inc;
            if (!held.func_190926_b()) {
                inc = ((button == 1) ? (-held.func_190916_E()) : held.func_190916_E());
                if (shift) {
                    inc *= 16;
                }
            }
            else {
                inc = ((button == 1) ? -1 : 1);
                if (shift) {
                    inc *= 16;
                }
            }
            final int quantity2 = tstack.func_190916_E() + inc;
            if (quantity2 <= 0) {
                this.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                this.func_75215_d(ItemUtils.copyStack(tstack, quantity2));
            }
        }
    }
    
    public void func_75215_d(@Nonnull ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_190916_E() > this.stackLimit) {
            stack = ItemUtils.copyStack(stack, this.stackLimit);
        }
        super.func_75215_d(stack);
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
}
