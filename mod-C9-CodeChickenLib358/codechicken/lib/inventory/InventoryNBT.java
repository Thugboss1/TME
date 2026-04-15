// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import codechicken.lib.util.ArrayUtils;
import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class InventoryNBT implements IInventory
{
    protected ItemStack[] items;
    protected NBTTagCompound tag;
    
    public InventoryNBT(final int size, final NBTTagCompound tag) {
        this.tag = tag;
        ArrayUtils.fillArray(this.items = new ItemStack[size], ItemStack.field_190927_a, Objects::isNull);
        this.readNBT();
    }
    
    private void writeNBT() {
        this.tag.func_74782_a("items", (NBTBase)InventoryUtils.writeItemStacksToTag(this.items, this.func_70297_j_()));
    }
    
    private void readNBT() {
        if (this.tag.func_74764_b("items")) {
            InventoryUtils.readItemStacksFromTag(this.items, this.tag.func_150295_c("items", 10));
        }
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
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        this.writeNBT();
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.items.length; ++i) {
            this.items[i] = ItemStack.field_190927_a;
        }
        this.func_70296_d();
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    @Nonnull
    public String func_70005_c_() {
        return "NBT";
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
}
