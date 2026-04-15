// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class InventoryList implements IInventory
{
    private final int slotsCount;
    private final NonNullList<ItemStack> inventoryContents;
    private final TileEntity te;
    private String inventoryTitle;
    
    public InventoryList(final NonNullList<ItemStack> list, final TileEntity parent) {
        this.inventoryTitle = "Proxy";
        this.slotsCount = list.size();
        this.inventoryContents = list;
        this.te = parent;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)((index >= 0 && index < this.inventoryContents.size()) ? this.inventoryContents.get(index) : ItemStack.field_190927_a);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack itemstack = ItemStackHelper.func_188382_a((List)this.inventoryContents, index, count);
        if (!itemstack.func_190926_b()) {
            this.func_70296_d();
        }
        return itemstack;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int index) {
        final ItemStack itemstack = (ItemStack)this.inventoryContents.get(index);
        if (itemstack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        this.inventoryContents.set(index, (Object)ItemStack.field_190927_a);
        return itemstack;
    }
    
    public void func_70299_a(final int index, @Nonnull final ItemStack stack) {
        this.inventoryContents.set(index, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public int func_70302_i_() {
        return this.slotsCount;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.inventoryContents) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Nonnull
    public String func_70005_c_() {
        return this.inventoryTitle;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public void setCustomName(final String inventoryTitleIn) {
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)(this.func_145818_k_() ? new TextComponentString(this.func_70005_c_()) : new TextComponentTranslation(this.func_70005_c_(), new Object[0]));
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        this.te.func_70296_d();
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, @Nonnull final ItemStack stack) {
        return true;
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
        this.inventoryContents.clear();
    }
}
