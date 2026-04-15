// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.inventory;

import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.utils.InterItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class InventoryDummy implements IInventory
{
    public IInventoryListener listener;
    public NonNullList<ItemStack> inventory;
    private final int[] allSlots;
    public int inventoryStackLimit;
    public ISlotPredicate validSlots;
    public NBTTagCompound boundCompound;
    
    public InventoryDummy(final int inventorySize, final NBTTagCompound boundNBT) {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        this.inventoryStackLimit = 64;
        this.validSlots = ((i, stack) -> true);
        this.boundCompound = new NBTTagCompound();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(inventorySize, (Object)ItemStack.field_190927_a);
        this.allSlots = new int[this.inventory.size()];
        for (int i = 0; i < this.allSlots.length; ++i) {
            this.allSlots[i] = i;
        }
        this.boundCompound = boundNBT;
    }
    
    public InventoryDummy(final NBTTagCompound boundNBT, final ItemStack... items) {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        this.inventoryStackLimit = 64;
        this.validSlots = ((i, stack) -> true);
        this.boundCompound = new NBTTagCompound();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(items.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < items.length; ++i) {
            this.inventory.set(i, (Object)items[i]);
        }
        this.allSlots = new int[items.length];
        for (int i = 0; i < this.allSlots.length; ++i) {
            this.allSlots[i] = i;
        }
        this.boundCompound = boundNBT;
    }
    
    public InventoryDummy(final int inventorySize) {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        this.inventoryStackLimit = 64;
        this.validSlots = ((i, stack) -> true);
        this.boundCompound = new NBTTagCompound();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(inventorySize, (Object)ItemStack.field_190927_a);
        this.allSlots = new int[inventorySize];
        for (int i = 0; i < this.allSlots.length; ++i) {
            this.allSlots[i] = i;
        }
    }
    
    public InventoryDummy(final ItemStack... items) {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        this.inventoryStackLimit = 64;
        this.validSlots = ((i, stack) -> true);
        this.boundCompound = new NBTTagCompound();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(items.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < items.length; ++i) {
            this.inventory.set(i, (Object)items[i]);
        }
        this.allSlots = new int[items.length];
        for (int i = 0; i < this.allSlots.length; ++i) {
            this.allSlots[i] = i;
        }
    }
    
    public int[] getAllAvaliableSlots() {
        return this.allSlots;
    }
    
    public String func_70005_c_() {
        return "Dummy Inventory";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public int func_70302_i_() {
        return this.inventory.size();
    }
    
    public ItemStack func_70301_a(final int index) {
        try {
            return (ItemStack)this.inventory.get(index);
        }
        catch (final Throwable t) {
            return InterItemStack.NULL_STACK;
        }
    }
    
    public ItemStack func_70298_a(final int slot, final int count) {
        try {
            if (!((ItemStack)this.inventory.get(slot)).func_190926_b()) {
                if (((ItemStack)this.inventory.get(slot)).func_190916_E() <= count) {
                    final ItemStack is = (ItemStack)this.inventory.get(slot);
                    this.inventory.set(slot, (Object)ItemStack.field_190927_a);
                    if (this.listener != null) {
                        this.listener.slotChange(count, (ItemStack)this.inventory.get(slot));
                    }
                    return is;
                }
                final ItemStack is = ((ItemStack)this.inventory.get(slot)).func_77979_a(count);
                if (((ItemStack)this.inventory.get(slot)).func_190916_E() == 0) {
                    this.inventory.set(slot, (Object)ItemStack.field_190927_a);
                }
                if (this.listener != null) {
                    this.listener.slotChange(count, (ItemStack)this.inventory.get(slot));
                }
                return is;
            }
        }
        catch (final Throwable t) {}
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        try {
            this.inventory.set(index, (Object)stack);
            if (this.listener != null) {
                this.listener.slotChange(index, stack);
            }
            if (((ItemStack)this.inventory.get(index)).func_190916_E() > Math.min(((ItemStack)this.inventory.get(index)).func_77976_d(), this.func_70297_j_())) {
                ((ItemStack)this.inventory.get(index)).func_190920_e(Math.min(((ItemStack)this.inventory.get(index)).func_77976_d(), this.func_70297_j_()));
            }
        }
        catch (final Throwable t) {}
    }
    
    public int func_70297_j_() {
        return this.inventoryStackLimit;
    }
    
    public void func_70296_d() {
        this.writeToNBT();
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.validSlots.test(index, stack);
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
        this.inventory.clear();
        if (this.listener != null) {
            for (int i = 0; i < this.inventory.size(); ++i) {
                this.listener.slotChange(i, (ItemStack)this.inventory.get(i));
            }
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (nbt != null) {
            nbt.func_74768_a("InvSize", this.inventory.size());
            ItemStackHelper.func_191282_a(nbt, (NonNullList)this.inventory);
        }
        return nbt;
    }
    
    public void writeToNBT() {
        this.writeToNBT(this.boundCompound);
    }
    
    public InventoryDummy readFromNBT(final NBTTagCompound nbt) {
        if (nbt != null) {
            ItemStackHelper.func_191283_b(nbt, (NonNullList)(this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(nbt.func_74762_e("InvSize"), (Object)ItemStack.field_190927_a)));
        }
        return this;
    }
    
    public void readFromNBT() {
        this.readFromNBT(this.boundCompound);
    }
    
    public ItemStack func_70304_b(final int slot) {
        final ItemStack s = this.func_70301_a(slot);
        this.func_70299_a(slot, null);
        if (this.listener != null) {
            this.listener.slotChange(slot, null);
        }
        return s;
    }
    
    public boolean func_191420_l() {
        return this.inventory.isEmpty();
    }
    
    public boolean isUsableByPlayer(final EntityPlayer player, final BlockPos from) {
        return player.func_174818_b(from) <= 64.0;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return false;
    }
    
    public void drop(final World world, final BlockPos pos) {
        drop((IInventory)this, world, pos);
    }
    
    public static void drop(final IInventory inv, final World world, final BlockPos pos) {
        if (inv == null || world == null || pos == null) {
            return;
        }
        if (!world.field_72995_K) {
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack s = inv.func_70301_a(i);
                if (!InterItemStack.isStackNull(s)) {
                    WorldUtil.spawnItemStack(world, pos, s);
                }
            }
        }
        inv.func_174888_l();
    }
}
