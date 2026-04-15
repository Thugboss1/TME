// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ITickable;
import net.minecraft.inventory.ISidedInventory;

public class TileThaumcraftInventory extends TileThaumcraft implements ISidedInventory, ITickable
{
    private NonNullList<ItemStack> stacks;
    protected int[] syncedSlots;
    private NonNullList<ItemStack> syncedStacks;
    protected String customName;
    private int[] faceSlots;
    boolean initial;
    IItemHandler handlerTop;
    IItemHandler handlerBottom;
    IItemHandler handlerWest;
    IItemHandler handlerEast;
    IItemHandler handlerNorth;
    IItemHandler handlerSouth;
    
    public TileThaumcraftInventory(final int size) {
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.syncedSlots = new int[0];
        this.syncedStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.initial = true;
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
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.getItems().get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack itemstack = ItemStackHelper.func_188382_a((List)this.getItems(), index, count);
        if (!itemstack.func_190926_b() && this.isSyncedSlot(index)) {
            this.syncSlots(null);
        }
        this.func_70296_d();
        return itemstack;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack s = ItemStackHelper.func_188383_a((List)this.getItems(), index);
        if (this.isSyncedSlot(index)) {
            this.syncSlots(null);
        }
        this.func_70296_d();
        return s;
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
    
    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : "container.thaumcraft";
    }
    
    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
    
    private boolean isSyncedSlot(final int slot) {
        for (final int s : this.syncedSlots) {
            if (s == slot) {
                return true;
            }
        }
        return false;
    }
    
    protected void syncSlots(final EntityPlayerMP player) {
        if (this.syncedSlots.length > 0) {
            final NBTTagCompound nbt = new NBTTagCompound();
            final NBTTagList nbttaglist = new NBTTagList();
            for (int i = 0; i < this.stacks.size(); ++i) {
                if (!((ItemStack)this.stacks.get(i)).func_190926_b() && this.isSyncedSlot(i)) {
                    final NBTTagCompound nbttagcompound1 = new NBTTagCompound();
                    nbttagcompound1.func_74774_a("Slot", (byte)i);
                    ((ItemStack)this.stacks.get(i)).func_77955_b(nbttagcompound1);
                    nbttaglist.func_74742_a((NBTBase)nbttagcompound1);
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
            for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                final NBTTagCompound nbttagcompound1 = nbttaglist.func_150305_b(i);
                final byte b0 = nbttagcompound1.func_74771_c("Slot");
                if (this.isSyncedSlot(b0)) {
                    this.syncedStacks.set((int)b0, (Object)new ItemStack(nbttagcompound1));
                }
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtCompound) {
        super.func_145839_a(nbtCompound);
        if (nbtCompound.func_74764_b("CustomName")) {
            this.customName = nbtCompound.func_74779_i("CustomName");
        }
        ItemStackHelper.func_191283_b(nbtCompound, (NonNullList)(this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a)));
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtCompound) {
        super.func_189515_b(nbtCompound);
        if (this.func_145818_k_()) {
            nbtCompound.func_74778_a("CustomName", this.customName);
        }
        ItemStackHelper.func_191282_a(nbtCompound, (NonNullList)this.stacks);
        return nbtCompound;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer par1EntityPlayer) {
        return this.field_145850_b.func_175625_s(this.func_174877_v()) == this && par1EntityPlayer.func_174831_c(this.func_174877_v()) <= 64.0;
    }
    
    public boolean func_94041_b(final int par1, final ItemStack stack2) {
        return true;
    }
    
    public int[] func_180463_a(final EnumFacing par1) {
        return this.faceSlots;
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
    
    public boolean func_180462_a(final int par1, final ItemStack stack2, final EnumFacing par3) {
        return this.func_94041_b(par1, stack2);
    }
    
    public boolean func_180461_b(final int par1, final ItemStack stack2, final EnumFacing par3) {
        return true;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.stacks) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public void func_73660_a() {
        if (this.initial) {
            this.initial = false;
            if (!this.field_145850_b.field_72995_K) {
                this.syncSlots(null);
            }
            else {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74757_a("requestSync", true);
                this.sendMessageToServer(nbt);
            }
        }
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (facing == null || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (facing == EnumFacing.DOWN) {
            return (T)this.handlerBottom;
        }
        if (facing == EnumFacing.UP) {
            return (T)this.handlerTop;
        }
        if (facing == EnumFacing.WEST) {
            return (T)this.handlerWest;
        }
        if (facing == EnumFacing.EAST) {
            return (T)this.handlerEast;
        }
        if (facing == EnumFacing.NORTH) {
            return (T)this.handlerNorth;
        }
        return (T)this.handlerSouth;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
}
