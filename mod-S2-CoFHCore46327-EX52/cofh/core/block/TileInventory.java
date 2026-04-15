// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.block;

import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Arrays;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandler;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.BlockHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public abstract class TileInventory extends TileAugmentableSecure implements IInventory
{
    public ItemStack[] inventory;
    
    public TileInventory() {
        this.inventory = new ItemStack[0];
    }
    
    public boolean extractItem(final int slot, int amount, final EnumFacing side) {
        if (slot > this.inventory.length) {
            return false;
        }
        ItemStack stack = this.inventory[slot];
        if (!stack.func_190926_b()) {
            amount = Math.min(amount, stack.func_77976_d() - stack.func_190916_E());
            stack = this.inventory[slot].func_77946_l();
        }
        final int initialAmount = amount;
        final TileEntity adjInv = BlockHelper.getAdjacentTileEntity(this, side);
        if (InventoryHelper.isAccessibleInput(adjInv, side)) {
            final IItemHandler inv = InventoryHelper.getItemHandlerCap(adjInv, side.func_176734_d());
            if (inv == null) {
                return false;
            }
            for (int i = 0; i < inv.getSlots() && amount > 0; ++i) {
                final ItemStack queryStack = inv.extractItem(i, amount, true);
                if (!queryStack.func_190926_b()) {
                    if (stack.func_190926_b()) {
                        if (this.func_94041_b(slot, queryStack)) {
                            final int toExtract = Math.min(amount, queryStack.func_190916_E());
                            stack = inv.extractItem(i, toExtract, false);
                            amount -= toExtract;
                        }
                    }
                    else if (ItemHelper.itemsEqualWithMetadata(stack, queryStack, true)) {
                        int toExtract = Math.min(stack.func_77976_d() - stack.func_190916_E(), Math.min(amount, queryStack.func_190916_E()));
                        final ItemStack extracted = inv.extractItem(i, toExtract, false);
                        toExtract = Math.min(toExtract, extracted.func_190926_b() ? 0 : extracted.func_190916_E());
                        stack.func_190917_f(toExtract);
                        amount -= toExtract;
                    }
                }
            }
            if (initialAmount != amount) {
                this.inventory[slot] = stack;
                adjInv.func_70296_d();
                return true;
            }
        }
        return false;
    }
    
    public boolean transferItem(final int slot, final int amount, final EnumFacing side) {
        if (this.inventory[slot].func_190926_b() || slot > this.inventory.length) {
            return false;
        }
        final ItemStack initialStack = this.inventory[slot].func_77946_l();
        initialStack.func_190920_e(Math.min(amount, initialStack.func_190916_E()));
        final TileEntity adjInv = BlockHelper.getAdjacentTileEntity(this, side);
        if (!InventoryHelper.isAccessibleOutput(adjInv, side)) {
            return false;
        }
        final ItemStack inserted = InventoryHelper.addToInventory(adjInv, side, initialStack);
        if (inserted.func_190916_E() >= initialStack.func_190916_E()) {
            return false;
        }
        this.inventory[slot].func_190918_g(initialStack.func_190916_E() - inserted.func_190916_E());
        if (this.inventory[slot].func_190916_E() <= 0) {
            this.inventory[slot] = ItemStack.field_190927_a;
        }
        return true;
    }
    
    public int getInvSlotCount() {
        return this.inventory.length;
    }
    
    public boolean hasGui() {
        return true;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readInventoryFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.writeInventoryToNBT(nbt);
        return nbt;
    }
    
    public void readInventoryFromNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Inventory", 10);
        Arrays.fill(this.inventory = new ItemStack[this.inventory.length], ItemStack.field_190927_a);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final int slot = tag.func_74762_e("Slot");
            if (slot >= 0 && slot < this.inventory.length) {
                this.inventory[slot] = new ItemStack(tag);
            }
        }
    }
    
    public void writeInventoryToNBT(final NBTTagCompound nbt) {
        if (this.inventory.length <= 0) {
            return;
        }
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.inventory.length; ++i) {
            if (!this.inventory[i].func_190926_b()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("Slot", i);
                this.inventory[i].func_77955_b(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        if (list.func_74745_c() > 0) {
            nbt.func_74782_a("Inventory", (NBTBase)list);
        }
    }
    
    public int func_70302_i_() {
        return this.inventory.length;
    }
    
    public boolean func_191420_l() {
        return InventoryHelper.isEmpty(this.inventory);
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.inventory[slot];
    }
    
    public ItemStack func_70298_a(final int slot, int amount) {
        if (this.inventory[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.inventory[slot].func_190916_E() <= amount) {
            amount = this.inventory[slot].func_190916_E();
        }
        final ItemStack stack = this.inventory[slot].func_77979_a(amount);
        if (this.inventory[slot].func_190916_E() <= 0) {
            this.inventory[slot] = ItemStack.field_190927_a;
        }
        return stack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        if (this.inventory[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = this.inventory[slot];
        this.inventory[slot] = ItemStack.field_190927_a;
        return stack;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.inventory[slot] = stack;
        this.markChunkDirty();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.isUsable(player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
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
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, from);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (this instanceof ISidedInventory && facing != null) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)new SidedInvWrapper((ISidedInventory)this, facing));
        }
        return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)new InvWrapper((IInventory)this));
    }
}
