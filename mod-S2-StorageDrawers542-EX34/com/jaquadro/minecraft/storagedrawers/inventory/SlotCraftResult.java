// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotCraftResult extends Slot
{
    private final IInventory inputInventory;
    private final int[] inputSlots;
    private EntityPlayer player;
    private int amountCrafted;
    
    public SlotCraftResult(final EntityPlayer player, final IInventory inputInventory, final IInventory inventory, final int[] inputSlots, final int slot, final int x, final int y) {
        super(inventory, slot, x, y);
        this.player = player;
        this.inputSlots = inputSlots;
        this.inputInventory = inputInventory;
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return false;
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int count) {
        if (this.func_75216_d()) {
            this.amountCrafted += Math.min(count, this.func_75211_c().func_190916_E());
        }
        return super.func_75209_a(count);
    }
    
    protected void func_75210_a(@Nonnull final ItemStack stack, final int count) {
        this.amountCrafted += count;
        super.func_75210_a(stack, count);
    }
    
    protected void func_75208_c(@Nonnull final ItemStack stack) {
        stack.func_77980_a(this.player.func_130014_f_(), this.player, this.amountCrafted);
        this.amountCrafted = 0;
    }
    
    @Nonnull
    public ItemStack func_190901_a(final EntityPlayer player, @Nonnull final ItemStack stack) {
        FMLCommonHandler.instance().firePlayerCraftingEvent(player, stack, this.inputInventory);
        this.func_75208_c(stack);
        for (final int slot : this.inputSlots) {
            final ItemStack itemTarget = this.inputInventory.func_70301_a(slot);
            if (!itemTarget.func_190926_b()) {
                this.inputInventory.func_70298_a(slot, 1);
            }
        }
        return stack;
    }
}
