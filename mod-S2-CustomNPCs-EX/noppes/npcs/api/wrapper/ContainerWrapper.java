// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import noppes.npcs.api.IContainer;

public class ContainerWrapper implements IContainer
{
    private IInventory inventory;
    private Container container;
    
    public ContainerWrapper(final IInventory inventory) {
        this.inventory = inventory;
    }
    
    public ContainerWrapper(final Container container) {
        this.container = container;
    }
    
    @Override
    public int getSize() {
        if (this.inventory != null) {
            return this.inventory.func_70302_i_();
        }
        return this.container.field_75151_b.size();
    }
    
    @Override
    public IItemStack getSlot(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            throw new CustomNPCsException("Slot is out of range " + slot, new Object[0]);
        }
        if (this.inventory != null) {
            return NpcAPI.Instance().getIItemStack(this.inventory.func_70301_a(slot));
        }
        return NpcAPI.Instance().getIItemStack(this.container.func_75139_a(slot).func_75211_c());
    }
    
    @Override
    public void setSlot(final int slot, final IItemStack item) {
        if (slot < 0 || slot >= this.getSize()) {
            throw new CustomNPCsException("Slot is out of range " + slot, new Object[0]);
        }
        final ItemStack itemstack = (item == null) ? ItemStack.field_190927_a : item.getMCItemStack();
        if (this.inventory != null) {
            this.inventory.func_70299_a(slot, itemstack);
        }
        else {
            this.container.func_75141_a(slot, itemstack);
            this.container.func_75142_b();
        }
    }
    
    @Override
    public int count(final IItemStack item, final boolean ignoreDamage, final boolean ignoreNBT) {
        int count = 0;
        for (int i = 0; i < this.getSize(); ++i) {
            final IItemStack toCompare = this.getSlot(i);
            if (NoppesUtilPlayer.compareItems(item.getMCItemStack(), toCompare.getMCItemStack(), ignoreDamage, ignoreNBT)) {
                count += toCompare.getStackSize();
            }
        }
        return count;
    }
    
    @Override
    public IInventory getMCInventory() {
        return this.inventory;
    }
    
    @Override
    public Container getMCContainer() {
        return this.container;
    }
    
    @Override
    public IItemStack[] getItems() {
        final IItemStack[] items = new IItemStack[this.getSize()];
        for (int i = 0; i < this.getSize(); ++i) {
            items[i] = this.getSlot(i);
        }
        return items;
    }
}
