// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import appeng.util.item.AEItemStack;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEItemStack;

public class ItemSlot
{
    private int slot;
    private boolean isExtractable;
    private IAEItemStack aeItemStack;
    private ItemStack itemStack;
    
    public ItemStack getItemStack() {
        return this.itemStack.func_190926_b() ? ((this.aeItemStack == null) ? ItemStack.field_190927_a : (this.itemStack = this.aeItemStack.createItemStack())) : this.itemStack;
    }
    
    public void setItemStack(final ItemStack is) {
        this.aeItemStack = null;
        this.itemStack = is;
    }
    
    public IAEItemStack getAEItemStack() {
        return (this.aeItemStack == null) ? (this.itemStack.func_190926_b() ? null : (this.aeItemStack = AEItemStack.fromItemStack(this.itemStack))) : this.aeItemStack;
    }
    
    void setAEItemStack(final IAEItemStack is) {
        this.aeItemStack = is;
        this.itemStack = ItemStack.field_190927_a;
    }
    
    public boolean isExtractable() {
        return this.isExtractable;
    }
    
    void setExtractable(final boolean isExtractable) {
        this.isExtractable = isExtractable;
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    public void setSlot(final int slot) {
        this.slot = slot;
    }
}
