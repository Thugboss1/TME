// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory;

import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import codechicken.lib.util.ArrayUtils;
import java.util.Objects;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.inventory.IInventory;

public class InventorySimple implements IInventory, ICapabilityProvider
{
    public ItemStack[] items;
    public int limit;
    public String name;
    
    public InventorySimple(final ItemStack[] items, final int limit, final String name) {
        ArrayUtils.fillArray(this.items = items, ItemStack.field_190927_a, Objects::isNull);
        this.limit = limit;
        this.name = name;
    }
    
    public InventorySimple(final ItemStack[] items, final String name) {
        this(items, 64, name);
    }
    
    public InventorySimple(final ItemStack[] items, final int limit) {
        this(items, limit, "inv");
    }
    
    public InventorySimple(final ItemStack[] items) {
        this(items, 64, "inv");
    }
    
    public InventorySimple(final int size, final int limit, final String name) {
        this(new ItemStack[size], limit, name);
    }
    
    public InventorySimple(final int size, final int limit) {
        this(size, limit, "inv");
    }
    
    public InventorySimple(final int size, final String name) {
        this(size, 64, name);
    }
    
    public InventorySimple(final int size) {
        this(size, 64, "inv");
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
        return this.limit;
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer player) {
        return true;
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    public void func_70296_d() {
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
        for (int i = 0; i < this.items.length; ++i) {
            this.items[i] = ItemStack.field_190927_a;
        }
    }
    
    @Nonnull
    public String func_70005_c_() {
        return this.name;
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)new InvWrapper((IInventory)this);
        }
        return null;
    }
}
