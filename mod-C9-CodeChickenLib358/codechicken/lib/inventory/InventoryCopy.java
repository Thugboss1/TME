// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import codechicken.lib.util.ArrayUtils;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class InventoryCopy implements IInventory
{
    public boolean[] accessible;
    public ItemStack[] items;
    public IInventory inv;
    
    public InventoryCopy(final IInventory inv) {
        ArrayUtils.fillArray(this.items = new ItemStack[inv.func_70302_i_()], ItemStack.field_190927_a, Objects::isNull);
        this.accessible = new boolean[inv.func_70302_i_()];
        this.inv = inv;
        this.update();
    }
    
    public void update() {
        for (int i = 0; i < this.items.length; ++i) {
            final ItemStack stack = this.inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                this.items[i] = stack.func_77946_l();
            }
        }
    }
    
    public InventoryCopy open(final InventoryRange access) {
        final int lslot = access.lastSlot();
        if (lslot > this.accessible.length) {
            final boolean[] l_accessible = new boolean[lslot];
            final ItemStack[] l_items = new ItemStack[lslot];
            System.arraycopy(this.accessible, 0, l_accessible, 0, this.accessible.length);
            System.arraycopy(this.items, 0, l_items, 0, this.items.length);
            this.accessible = l_accessible;
            this.items = l_items;
        }
        for (final int slot : access.slots) {
            this.accessible[slot] = true;
        }
        return this;
    }
    
    public int func_70302_i_() {
        return this.items.length;
    }
    
    public boolean func_191420_l() {
        return ArrayUtils.count(this.items, stack -> !stack.func_190926_b()) <= 0;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        return this.items[slot];
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int amount) {
        return InventoryUtils.decrStackSize((IInventory)this, slot, amount);
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slot) {
        return InventoryUtils.removeStackFromSlot((IInventory)this, slot);
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack stack) {
        this.items[slot] = stack;
        this.func_70296_d();
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return this.inv.func_94041_b(i, itemstack);
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    @Nonnull
    public String func_70005_c_() {
        return "copy";
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
}
