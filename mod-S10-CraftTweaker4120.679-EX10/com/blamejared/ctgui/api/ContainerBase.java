// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api;

import net.minecraft.inventory.Slot;
import javax.annotation.Nullable;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.inventory.Container;

public class ContainerBase extends Container
{
    protected List<SlotRecipe> recipeSlots;
    
    public ContainerBase() {
        this.recipeSlots = new LinkedList<SlotRecipe>();
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    @Nullable
    public ItemStack func_184996_a(final int i, final int mousebtn, final ClickType clickTypeIn, final EntityPlayer player) {
        ItemStack stack = ItemStack.field_190927_a;
        if (i >= 0 && this.func_75139_a(i) instanceof SlotRecipe) {
            if (mousebtn == 2) {
                this.func_75139_a(i).func_75215_d(ItemStack.field_190927_a);
            }
            else if (mousebtn == 0) {
                final InventoryPlayer playerInv = player.field_71071_by;
                this.func_75139_a(i).func_75218_e();
                final ItemStack stackSlot = this.func_75139_a(i).func_75211_c();
                final ItemStack stackHeld = playerInv.func_70445_o();
                if (!stackSlot.func_190926_b()) {
                    stack = stackSlot.func_77946_l();
                }
                if (!stackHeld.func_190926_b()) {
                    final ItemStack newStack = stackHeld.func_77946_l();
                    if (!(this.func_75139_a(i) instanceof SlotRecipeOutput)) {
                        newStack.func_190920_e(1);
                    }
                    this.func_75139_a(i).func_75215_d(newStack);
                }
                else {
                    this.func_75139_a(i).func_75215_d(ItemStack.field_190927_a);
                }
            }
            else if (mousebtn == 1) {
                final InventoryPlayer playerInv = player.field_71071_by;
                this.func_75139_a(i).func_75218_e();
                final ItemStack stackSlot = this.func_75139_a(i).func_75211_c();
                ItemStack stackHeld = playerInv.func_70445_o();
                if (!stackSlot.func_190926_b()) {
                    stack = stackSlot.func_77946_l();
                }
                if (!stackHeld.func_190926_b()) {
                    stackHeld = stackHeld.func_77946_l();
                    if (!stackSlot.func_190926_b() && stackHeld.func_77969_a(stackSlot) && i == 0) {
                        final int max = stackSlot.func_77976_d();
                        stackSlot.func_190920_e(stackSlot.func_190916_E() + 1);
                        if (stackSlot.func_190916_E() > max) {
                            stackSlot.func_190920_e(max);
                        }
                        this.func_75139_a(i).func_75215_d(stackSlot);
                    }
                    else {
                        stackHeld.func_190920_e(1);
                        this.func_75139_a(i).func_75215_d(stackHeld);
                    }
                }
                else if (!stackSlot.func_190926_b()) {
                    stackSlot.func_190920_e(stackSlot.func_190916_E() - 1);
                    if (stackSlot.func_190916_E() == 0) {
                        this.func_75139_a(i).func_75215_d(ItemStack.field_190927_a);
                    }
                }
            }
        }
        else {
            stack = super.func_184996_a(i, mousebtn, clickTypeIn, player);
        }
        return stack;
    }
    
    @Nullable
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public List<SlotRecipe> getRecipeSlots() {
        return this.recipeSlots;
    }
    
    protected Slot func_75146_a(final Slot slotIn) {
        if (slotIn instanceof SlotRecipe) {
            this.getRecipeSlots().add((SlotRecipe)slotIn);
        }
        return super.func_75146_a(slotIn);
    }
}
