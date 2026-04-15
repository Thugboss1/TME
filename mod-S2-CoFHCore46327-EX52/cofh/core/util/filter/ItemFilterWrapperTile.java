// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.filter;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.IInventory;

public class ItemFilterWrapperTile implements IInventory
{
    protected final TileEntity tile;
    protected final ItemFilter filter;
    
    public ItemFilterWrapperTile(final TileEntity tile, final ItemFilter filter) {
        this.tile = tile;
        this.filter = filter;
    }
    
    public ItemFilter getFilter() {
        return this.filter;
    }
    
    public int func_70302_i_() {
        return this.filter.getSize();
    }
    
    public boolean func_191420_l() {
        return InventoryHelper.isEmpty(this.filter.getItems());
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.filter.getSlot(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        if (count > 0) {
            this.filter.setSlot(index, ItemStack.field_190927_a);
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.func_70298_a(index, 1);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.filter.setSlot(index, stack);
    }
    
    public int func_70297_j_() {
        return 1;
    }
    
    public void func_70296_d() {
        this.tile.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
        this.func_70296_d();
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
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
        this.filter.clear();
    }
    
    public String func_70005_c_() {
        return null;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
}
