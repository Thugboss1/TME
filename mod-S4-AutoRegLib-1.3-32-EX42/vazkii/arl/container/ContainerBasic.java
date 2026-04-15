// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.container;

import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;

public abstract class ContainerBasic<T extends IInventory> extends Container
{
    protected final T tile;
    protected final int tileSlots;
    
    public ContainerBasic(final InventoryPlayer playerInv, final T tile) {
        this.tile = tile;
        this.tileSlots = this.addSlots();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)playerInv, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int k = 0; k < 9; ++k) {
            this.func_75146_a(new Slot((IInventory)playerInv, k, 8 + k * 18, 142));
        }
    }
    
    public abstract int addSlots();
    
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        return this.tile.func_70300_a(playerIn);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < this.tileSlots) {
                if (!this.func_75135_a(itemstack2, this.tileSlots, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(itemstack2, 0, this.tileSlots, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return itemstack;
    }
    
    public boolean func_75135_a(final ItemStack stack, final int start, final int length, final boolean r) {
        boolean successful = false;
        int i = r ? (length - 1) : start;
        final int iterOrder = r ? -1 : 1;
        if (stack.func_77985_e()) {
            while (stack.func_190916_E() > 0 && ((!r && i < length) || (r && i >= start))) {
                final Slot slot = this.field_75151_b.get(i);
                final ItemStack existingStack = slot.func_75211_c();
                if (!existingStack.func_190926_b()) {
                    final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                    final int rmv = Math.min(maxStack, stack.func_190916_E());
                    if (slot.func_75214_a(cloneStack(stack, rmv)) && existingStack.func_77973_b().equals(stack.func_77973_b()) && (!stack.func_77981_g() || stack.func_77952_i() == existingStack.func_77952_i()) && ItemStack.func_77970_a(stack, existingStack)) {
                        final int existingSize = existingStack.func_190916_E() + stack.func_190916_E();
                        if (existingSize <= maxStack) {
                            stack.func_190920_e(0);
                            existingStack.func_190920_e(existingSize);
                            slot.func_75215_d(existingStack);
                            successful = true;
                        }
                        else if (existingStack.func_190916_E() < maxStack) {
                            stack.func_190918_g(maxStack - existingStack.func_190916_E());
                            existingStack.func_190920_e(maxStack);
                            slot.func_75215_d(existingStack);
                            successful = true;
                        }
                    }
                }
                i += iterOrder;
            }
        }
        if (stack.func_190916_E() > 0) {
            for (i = (r ? (length - 1) : start); stack.func_190916_E() > 0 && ((!r && i < length) || (r && i >= start)); i += iterOrder) {
                final Slot slot = this.field_75151_b.get(i);
                ItemStack existingStack = slot.func_75211_c();
                if (existingStack.func_190926_b()) {
                    final int maxStack = Math.min(stack.func_77976_d(), slot.func_75219_a());
                    final int rmv = Math.min(maxStack, stack.func_190916_E());
                    if (slot.func_75214_a(cloneStack(stack, rmv))) {
                        existingStack = stack.func_77979_a(rmv);
                        slot.func_75215_d(existingStack);
                        successful = true;
                    }
                }
            }
        }
        return successful;
    }
    
    private static ItemStack cloneStack(final ItemStack stack, final int size) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack copy = stack.func_77946_l();
        copy.func_190920_e(size);
        return copy;
    }
}
