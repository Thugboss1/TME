// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraft.inventory.InventoryBasic;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotDrawer extends Slot
{
    private static IInventory emptyInventory;
    private ContainerDrawers container;
    private final IDrawerGroup group;
    private final IDrawer drawer;
    
    public SlotDrawer(final ContainerDrawers container, final IDrawerGroup drawerGroup, final int index, final int xPosition, final int yPosition) {
        super(SlotDrawer.emptyInventory, index, xPosition, yPosition);
        this.container = container;
        this.group = drawerGroup;
        this.drawer = this.group.getDrawer(index);
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return !stack.func_190926_b() && this.drawer.canItemBeStored(stack);
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        final ItemStack stack = ItemStackHelper.encodeItemStack(this.drawer.getStoredItemPrototype(), this.drawer.getStoredItemCount());
        this.container.setLastAccessedItem(stack);
        return stack;
    }
    
    public void func_75215_d(@Nonnull ItemStack stack) {
        stack = ItemStackHelper.decodeItemStack(stack);
        final IDrawer target = this.drawer.setStoredItem(stack);
        target.setStoredItemCount(stack.func_190916_E());
    }
    
    public void func_75220_a(@Nonnull final ItemStack p_75220_1_, @Nonnull final ItemStack p_75220_2_) {
    }
    
    public int func_178170_b(@Nonnull final ItemStack stack) {
        return Math.min(stack.func_77976_d(), this.drawer.getRemainingCapacity());
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    @Nonnull
    public ItemStack func_75209_a(final int amount) {
        final int withdraw = Math.min(amount, this.drawer.getStoredItemCount());
        this.drawer.setStoredItemCount(withdraw);
        final ItemStack stack = this.drawer.getStoredItemPrototype().func_77946_l();
        stack.func_190920_e(this.drawer.getStoredItemCount() - withdraw);
        return stack;
    }
    
    public IDrawerGroup getDrawerGroup() {
        return this.group;
    }
    
    public boolean isSameInventory(final Slot other) {
        return other instanceof SlotDrawer && ((SlotDrawer)other).getDrawerGroup() == this.group;
    }
    
    static {
        SlotDrawer.emptyInventory = (IInventory)new InventoryBasic("[Null]", true, 0);
    }
}
