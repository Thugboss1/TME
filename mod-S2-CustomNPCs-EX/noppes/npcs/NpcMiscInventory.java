// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.util.text.ITextComponent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class NpcMiscInventory implements IInventory
{
    public final NonNullList<ItemStack> items;
    public int stackLimit;
    private int size;
    
    public NpcMiscInventory(final int size) {
        this.stackLimit = 64;
        this.size = size;
        this.items = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
    }
    
    public NBTTagCompound getToNBT() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        nbttagcompound.func_74782_a("NpcMiscInv", (NBTBase)NBTTags.nbtItemStackList(this.items));
        return nbttagcompound;
    }
    
    public void setFromNBT(final NBTTagCompound nbttagcompound) {
        NBTTags.getItemStackList(nbttagcompound.func_150295_c("NpcMiscInv", 10), this.items);
    }
    
    public int func_70302_i_() {
        return this.size;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.items.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return ItemStackHelper.func_188382_a((List)this.items, index, count);
    }
    
    public boolean decrStackSize(final ItemStack eating, final int decrease) {
        for (int slot = 0; slot < this.items.size(); ++slot) {
            final ItemStack item = (ItemStack)this.items.get(slot);
            if (!item.func_190926_b() && eating == item && item.func_190916_E() >= decrease) {
                item.func_77979_a(decrease);
                if (item.func_190916_E() <= 0) {
                    this.items.set(slot, (Object)ItemStack.field_190927_a);
                }
                return true;
            }
        }
        return false;
    }
    
    public ItemStack func_70304_b(final int var1) {
        return (ItemStack)this.items.set(var1, (Object)ItemStack.field_190927_a);
    }
    
    public void func_70299_a(final int var1, final ItemStack var2) {
        if (var1 < this.func_70302_i_()) {
            this.items.set(var1, (Object)var2);
        }
    }
    
    public int func_70297_j_() {
        return this.stackLimit;
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public void func_70296_d() {
    }
    
    public boolean addItemStack(final ItemStack item) {
        boolean merged = false;
        ItemStack mergable;
        while (!(mergable = this.getMergableItem(item)).func_190926_b() && mergable.func_190916_E() > 0) {
            final int slot = mergable.func_77976_d() - mergable.func_190916_E();
            if (slot > item.func_190916_E()) {
                mergable.func_190920_e(mergable.func_77976_d());
                item.func_190920_e(item.func_190916_E() - slot);
                merged = true;
            }
            else {
                mergable.func_190920_e(mergable.func_190916_E() + item.func_190916_E());
                item.func_190920_e(0);
            }
        }
        if (item.func_190916_E() <= 0) {
            return true;
        }
        final int slot = this.firstFreeSlot();
        if (slot >= 0) {
            this.items.set(slot, (Object)item.func_77946_l());
            item.func_190920_e(0);
            return true;
        }
        return merged;
    }
    
    public ItemStack getMergableItem(final ItemStack item) {
        for (final ItemStack is : this.items) {
            if (NoppesUtilPlayer.compareItems(item, is, false, false) && is.func_190916_E() < is.func_77976_d()) {
                return is;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public int firstFreeSlot() {
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            if (((ItemStack)this.items.get(i)).func_190926_b()) {
                return i;
            }
        }
        return -1;
    }
    
    public void setSize(final int i) {
        this.size = i;
    }
    
    public String func_70005_c_() {
        return "Npc Misc Inventory";
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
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
    
    public boolean func_191420_l() {
        for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
            final ItemStack item = this.func_70301_a(slot);
            if (!NoppesUtilServer.IsItemStackNull(item) && !item.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
}
