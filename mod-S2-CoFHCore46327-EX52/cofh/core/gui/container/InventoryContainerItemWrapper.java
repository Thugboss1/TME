// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.InventoryHelper;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import java.util.Arrays;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import cofh.api.item.IInventoryContainerItem;
import net.minecraft.inventory.IInventory;

public class InventoryContainerItemWrapper implements IInventory
{
    protected final IInventoryContainerItem inventoryItem;
    protected final ItemStack stack;
    protected NBTTagCompound tag;
    protected ItemStack[] inventory;
    protected boolean dirty;
    
    public InventoryContainerItemWrapper(final ItemStack itemstack) {
        this.dirty = false;
        this.stack = itemstack;
        this.inventoryItem = (IInventoryContainerItem)this.stack.func_77973_b();
        Arrays.fill(this.inventory = new ItemStack[this.func_70302_i_()], ItemStack.field_190927_a);
        this.loadInventory();
        this.func_70296_d();
    }
    
    protected void loadInventory() {
        if (!this.stack.func_77942_o() || !this.stack.func_77978_p().func_74764_b("Inventory")) {
            final boolean loaded = this.stack.func_77942_o();
            if (loaded) {
                if (this.stack.func_77978_p().func_74764_b("inventory")) {
                    this.tag = this.stack.func_77978_p().func_74775_l("inventory");
                    this.stack.func_77978_p().func_82580_o("inventory");
                }
                else {
                    this.tag = this.stack.func_77978_p();
                }
                this.loadStacks();
                this.tag = new NBTTagCompound();
                this.saveStacks();
            }
            else {
                this.stack.func_77983_a("Inventory", (NBTBase)new NBTTagCompound());
            }
        }
        this.tag = this.stack.func_77978_p().func_74775_l("Inventory");
        this.loadStacks();
    }
    
    protected void loadStacks() {
        int i = this.inventory.length;
        while (i-- > 0) {
            if (this.tag.func_74764_b("Slot" + i)) {
                this.inventory[i] = new ItemStack(this.tag.func_74775_l("Slot" + i));
            }
            else if (this.tag.func_74764_b("slot" + i)) {
                this.inventory[i] = new ItemStack(this.tag.func_74775_l("slot" + i));
            }
            else {
                this.inventory[i] = ItemStack.field_190927_a;
            }
        }
    }
    
    protected void saveStacks() {
        int i = this.inventory.length;
        while (i-- > 0) {
            if (this.inventory[i].func_190926_b()) {
                this.tag.func_82580_o("Slot" + i);
            }
            else {
                this.tag.func_74782_a("Slot" + i, (NBTBase)this.inventory[i].func_77955_b(new NBTTagCompound()));
            }
        }
        this.stack.func_77983_a("Inventory", (NBTBase)this.tag);
    }
    
    public void func_70296_d() {
        this.saveStacks();
        this.dirty = true;
    }
    
    public boolean getDirty() {
        final boolean r = this.dirty;
        this.dirty = false;
        return r;
    }
    
    public Item getContainerItem() {
        return this.stack.func_77973_b();
    }
    
    public ItemStack getContainerStack() {
        this.saveStacks();
        return this.stack;
    }
    
    public String func_70005_c_() {
        return this.stack.func_82833_r();
    }
    
    public boolean func_145818_k_() {
        return this.stack.func_82837_s();
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.stack.func_82833_r());
    }
    
    public int func_70302_i_() {
        return this.inventoryItem.getSizeInventory(this.stack);
    }
    
    public boolean func_191420_l() {
        return InventoryHelper.isEmpty(this.inventory);
    }
    
    public ItemStack func_70301_a(final int i) {
        return this.inventory[i];
    }
    
    public ItemStack func_70298_a(final int i, final int j) {
        final ItemStack s = this.inventory[i];
        if (s.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack r = s.func_77979_a(j);
        if (s.func_190916_E() <= 0) {
            this.inventory[i] = ItemStack.field_190927_a;
            r.func_190917_f(s.func_190916_E());
        }
        return r;
    }
    
    public ItemStack func_70304_b(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int i, final ItemStack itemstack) {
        this.inventory[i] = itemstack;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
        this.func_70296_d();
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return stack.func_190926_b() || !(stack.func_77973_b() instanceof IInventoryContainerItem) || ((IInventoryContainerItem)stack.func_77973_b()).getSizeInventory(stack) <= 0;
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
}
