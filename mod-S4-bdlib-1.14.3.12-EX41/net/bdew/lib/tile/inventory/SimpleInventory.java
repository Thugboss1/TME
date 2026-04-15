// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import scala.runtime.TraitSetter;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001A2A!\u0001\u0002\u0001\u001b\ty1+[7qY\u0016LeN^3oi>\u0014\u0018P\u0003\u0002\u0004\t\u0005I\u0011N\u001c<f]R|'/\u001f\u0006\u0003\u000b\u0019\tA\u0001^5mK*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u00192\u0001\u0001\b\u0017!\tyA#D\u0001\u0011\u0015\t\t\"#\u0001\u0003mC:<'\"A\n\u0002\t)\fg/Y\u0005\u0003+A\u0011aa\u00142kK\u000e$\bCA\f\u0019\u001b\u0005\u0011\u0011BA\r\u0003\u00055\u0011\u0015m]3J]Z,g\u000e^8ss\"A1\u0004\u0001B\u0001B\u0003%A$\u0001\u0003tSj,\u0007CA\u000f!\u001b\u0005q\"\"A\u0010\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0005r\"aA%oi\")1\u0005\u0001C\u0001I\u00051A(\u001b8jiz\"\"!\n\u0014\u0011\u0005]\u0001\u0001\"B\u000e#\u0001\u0004a\u0002\"\u0002\u0015\u0001\t\u0003J\u0013\u0001E4fiNK'0Z%om\u0016tGo\u001c:z)\u0005a\u0002\"B\u0016\u0001\t\u0003b\u0013!C7be.$\u0015N\u001d;z)\u0005i\u0003CA\u000f/\u0013\tycD\u0001\u0003V]&$\b")
public class SimpleInventory implements BaseInventory
{
    private final int size;
    private ItemStack[] inv;
    
    @Override
    public ItemStack[] inv() {
        return this.inv;
    }
    
    @TraitSetter
    @Override
    public void inv_$eq(final ItemStack[] x$1) {
        this.inv = x$1;
    }
    
    @Override
    public int func_70297_j_() {
        return BaseInventory$class.getInventoryStackLimit(this);
    }
    
    @Override
    public boolean func_145818_k_() {
        return BaseInventory$class.hasCustomName(this);
    }
    
    @Override
    public ITextComponent func_145748_c_() {
        return BaseInventory$class.getDisplayName(this);
    }
    
    @Override
    public String func_70005_c_() {
        return BaseInventory$class.getName(this);
    }
    
    @Override
    public boolean func_70300_a(final EntityPlayer player) {
        return BaseInventory$class.isUsableByPlayer(this, player);
    }
    
    @Override
    public void func_174886_c(final EntityPlayer player) {
        BaseInventory$class.closeInventory(this, player);
    }
    
    @Override
    public void func_174889_b(final EntityPlayer player) {
        BaseInventory$class.openInventory(this, player);
    }
    
    @Override
    public boolean func_191420_l() {
        return BaseInventory$class.isEmpty(this);
    }
    
    @Override
    public ItemStack func_70301_a(final int i) {
        return BaseInventory$class.getStackInSlot(this, i);
    }
    
    @Override
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return BaseInventory$class.isItemValidForSlot(this, slot, stack);
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack stack) {
        BaseInventory$class.setInventorySlotContents(this, slot, stack);
    }
    
    @Override
    public ItemStack func_70304_b(final int slot) {
        return BaseInventory$class.removeStackFromSlot(this, slot);
    }
    
    @Override
    public ItemStack func_70298_a(final int slot, final int n) {
        return BaseInventory$class.decrStackSize(this, slot, n);
    }
    
    @Override
    public void func_174888_l() {
        BaseInventory$class.clear(this);
    }
    
    @Override
    public int func_174890_g() {
        return BaseInventory$class.getFieldCount(this);
    }
    
    @Override
    public int func_174887_a_(final int id) {
        return BaseInventory$class.getField(this, id);
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        BaseInventory$class.setField(this, id, value);
    }
    
    public int func_70302_i_() {
        return this.size;
    }
    
    public void func_70296_d() {
    }
    
    public SimpleInventory(final int size) {
        this.size = size;
        BaseInventory$class.$init$(this);
    }
}
