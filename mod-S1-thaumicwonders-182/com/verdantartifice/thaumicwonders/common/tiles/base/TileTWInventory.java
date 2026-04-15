// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.base;

import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.ISidedInventory;

public class TileTWInventory extends TileTW implements ISidedInventory
{
    private NonNullList<ItemStack> stacks;
    protected int[] syncedSlots;
    private NonNullList<ItemStack> syncedStacks;
    protected String customName;
    private int[] faceSlots;
    protected IItemHandler handlerTop;
    protected IItemHandler handlerBottom;
    protected IItemHandler handlerWest;
    protected IItemHandler handlerEast;
    protected IItemHandler handlerNorth;
    protected IItemHandler handlerSouth;
    
    public TileTWInventory(final int size) {
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.syncedSlots = new int[0];
        this.syncedStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.handlerTop = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.UP);
        this.handlerBottom = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.DOWN);
        this.handlerWest = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.WEST);
        this.handlerEast = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.EAST);
        this.handlerNorth = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.NORTH);
        this.handlerSouth = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.SOUTH);
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.syncedStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.faceSlots = new int[size];
        for (int a = 0; a < size; ++a) {
            this.faceSlots[a] = a;
        }
    }
    
    public int func_70302_i_() {
        return this.stacks.size();
    }
    
    protected NonNullList<ItemStack> getItems() {
        return this.stacks;
    }
    
    public ItemStack getSyncedStackInSlot(final int index) {
        return (ItemStack)this.syncedStacks.get(index);
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.stacks) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.getItems().get(index);
    }
    
    private boolean isSyncedSlot(final int slot) {
        for (final int num : this.syncedSlots) {
            if (num == slot) {
                return true;
            }
        }
        return false;
    }
    
    protected void syncSlots(@Nullable final EntityPlayerMP player) {
        if (this.syncedSlots.length > 0) {
            final NBTTagCompound nbt = new NBTTagCompound();
            final NBTTagList nbttaglist = new NBTTagList();
            for (int i = 0; i < this.func_70302_i_(); ++i) {
                if (!this.func_70301_a(i).func_190926_b() && this.isSyncedSlot(i)) {
                    final NBTTagCompound compound = new NBTTagCompound();
                    compound.func_74774_a("Slot", (byte)i);
                    this.func_70301_a(i).func_77955_b(compound);
                    nbttaglist.func_74742_a((NBTBase)compound);
                }
            }
            nbt.func_74782_a("ItemsSynced", (NBTBase)nbttaglist);
            this.sendMessageToClient(nbt, player);
        }
    }
    
    @Override
    public void syncTile(final boolean rerender) {
        super.syncTile(rerender);
        this.syncSlots(null);
    }
    
    @Override
    public void messageFromClient(final NBTTagCompound nbt, final EntityPlayerMP player) {
        super.messageFromClient(nbt, player);
        if (nbt.func_74764_b("requestSync")) {
            this.syncSlots(player);
        }
    }
    
    @Override
    public void messageFromServer(final NBTTagCompound nbt) {
        super.messageFromServer(nbt);
        if (nbt.func_74764_b("ItemsSynced")) {
            this.syncedStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
            final NBTTagList nbttaglist = nbt.func_150295_c("ItemsSynced", 10);
            for (int index = 0; index < nbttaglist.func_74745_c(); ++index) {
                final NBTTagCompound compound = nbttaglist.func_150305_b(index);
                final byte slot = compound.func_74771_c("Slot");
                if (this.isSyncedSlot(slot)) {
                    this.syncedStacks.set((int)slot, (Object)new ItemStack(compound));
                }
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (compound.func_74764_b("CustomName")) {
            this.customName = compound.func_74779_i("CustomName");
        }
        ItemStackHelper.func_191283_b(compound, (NonNullList)(this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a)));
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (this.func_145818_k_()) {
            compound.func_74778_a("CustomName", this.customName);
        }
        ItemStackHelper.func_191282_a(compound, (NonNullList)this.stacks);
        return compound;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = ItemStackHelper.func_188382_a((List)this.getItems(), index, count);
        if (!stack.func_190926_b() && this.isSyncedSlot(index)) {
            this.syncSlots(null);
        }
        this.func_70296_d();
        return stack;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = ItemStackHelper.func_188383_a((List)this.getItems(), index);
        if (this.isSyncedSlot(index)) {
            this.syncSlots(null);
        }
        this.func_70296_d();
        return stack;
    }
    
    public void func_70299_a(final int index, @Nullable final ItemStack stack) {
        this.getItems().set(index, (Object)stack);
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
        if (this.isSyncedSlot(index)) {
            this.syncSlots(null);
        }
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.field_145850_b.func_175625_s(this.func_174877_v()) == this;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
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
    }
    
    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : "container.thaumic_wonders";
    }
    
    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    @Nullable
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.faceSlots;
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return this.func_94041_b(index, itemStackIn);
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return true;
    }
    
    public void onLoad() {
        if (!this.field_145850_b.field_72995_K) {
            this.syncSlots(null);
        }
        else {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74757_a("requestSync", true);
            this.sendMessageToServer(nbt);
        }
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (facing != null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            switch (facing) {
                case UP: {
                    return (T)this.handlerTop;
                }
                case DOWN: {
                    return (T)this.handlerBottom;
                }
                case NORTH: {
                    return (T)this.handlerNorth;
                }
                case SOUTH: {
                    return (T)this.handlerSouth;
                }
                case WEST: {
                    return (T)this.handlerWest;
                }
                case EAST: {
                    return (T)this.handlerEast;
                }
                default: {
                    ThaumicWonders.LOGGER.error("Unknown facing value {} in TileTWInventory.getCapability", (Object)facing);
                    break;
                }
            }
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
}
