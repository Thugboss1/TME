// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import mekanism.common.Upgrade;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.LangUtils;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandler;
import mekanism.common.base.ItemHandlerWrapper;
import mekanism.common.capabilities.CapabilityWrapperManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.capabilities.IToggleableCapability;
import net.minecraft.util.ITickable;
import mekanism.common.base.ISustainedInventory;
import net.minecraft.inventory.ISidedInventory;

public abstract class TileEntityContainerBlock extends TileEntityBasicBlock implements ISidedInventory, ISustainedInventory, ITickable, IToggleableCapability
{
    public NonNullList<ItemStack> inventory;
    public String fullName;
    private CapabilityWrapperManager<ISidedInventory, ItemHandlerWrapper> itemManager;
    private IItemHandler nullHandler;
    
    public TileEntityContainerBlock(final String name) {
        this.itemManager = new CapabilityWrapperManager<ISidedInventory, ItemHandlerWrapper>(ISidedInventory.class, ItemHandlerWrapper.class);
        this.nullHandler = (IItemHandler)new InvWrapper((IInventory)this) {
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                return stack;
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return ItemStack.field_190927_a;
            }
            
            public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
            }
        };
        this.fullName = name;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.getInventory()) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (this.handleInventory()) {
            final NBTTagList tagList = nbtTags.func_150295_c("Items", 10);
            this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
            for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
                final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
                final byte slotID = tagCompound.func_74771_c("Slot");
                if (slotID >= 0 && slotID < this.func_70302_i_()) {
                    this.func_70299_a(slotID, new ItemStack(tagCompound));
                }
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.handleInventory()) {
            final NBTTagList tagList = new NBTTagList();
            for (int slotCount = 0; slotCount < this.func_70302_i_(); ++slotCount) {
                final ItemStack stackInSlot = this.func_70301_a(slotCount);
                if (!stackInSlot.func_190926_b()) {
                    final NBTTagCompound tagCompound = new NBTTagCompound();
                    tagCompound.func_74774_a("Slot", (byte)slotCount);
                    stackInSlot.func_77955_b(tagCompound);
                    tagList.func_74742_a((NBTBase)tagCompound);
                }
            }
            nbtTags.func_74782_a("Items", (NBTBase)tagList);
        }
        return nbtTags;
    }
    
    protected NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    public int func_70302_i_() {
        return (this.getInventory() != null) ? this.getInventory().size() : 0;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slotID) {
        return (ItemStack)((this.getInventory() != null) ? this.getInventory().get(slotID) : ItemStack.field_190927_a);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slotID, final int amount) {
        if (this.getInventory() == null) {
            return ItemStack.field_190927_a;
        }
        return ItemStackHelper.func_188382_a((List)this.getInventory(), slotID, amount);
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slotID) {
        if (this.getInventory() == null) {
            return ItemStack.field_190927_a;
        }
        return ItemStackHelper.func_188383_a((List)this.getInventory(), slotID);
    }
    
    public void func_70299_a(final int slotID, @Nonnull final ItemStack itemstack) {
        this.getInventory().set(slotID, (Object)itemstack);
        if (!itemstack.func_190926_b() && itemstack.func_190916_E() > this.func_70297_j_()) {
            itemstack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        return !this.func_145837_r() && this.field_145850_b.func_175667_e(this.field_174879_c);
    }
    
    @Nonnull
    public String func_70005_c_() {
        return LangUtils.localize(this.func_145838_q().func_149739_a() + "." + this.fullName + ".name");
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    public boolean func_180462_a(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return this.func_94041_b(slotID, itemstack);
    }
    
    @Nonnull
    public abstract int[] func_180463_a(@Nonnull final EnumFacing p0);
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return true;
    }
    
    public void setInventory(final NBTTagList nbtTags, final Object... data) {
        if (nbtTags == null || nbtTags.func_74745_c() == 0 || !this.handleInventory()) {
            return;
        }
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int slots = 0; slots < nbtTags.func_74745_c(); ++slots) {
            final NBTTagCompound tagCompound = nbtTags.func_150305_b(slots);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < this.inventory.size()) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
    }
    
    public NBTTagList getInventory(final Object... data) {
        final NBTTagList tagList = new NBTTagList();
        if (this.handleInventory()) {
            for (int slots = 0; slots < this.inventory.size(); ++slots) {
                if (!((ItemStack)this.inventory.get(slots)).func_190926_b()) {
                    final NBTTagCompound tagCompound = new NBTTagCompound();
                    tagCompound.func_74774_a("Slot", (byte)slots);
                    ((ItemStack)this.inventory.get(slots)).func_77955_b(tagCompound);
                    tagList.func_74742_a((NBTBase)tagCompound);
                }
            }
        }
        return tagList;
    }
    
    public boolean handleInventory() {
        return true;
    }
    
    public void recalculateUpgradables(final Upgrade upgradeType) {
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
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.getItemHandler(side));
        }
        return super.getCapability(capability, side);
    }
    
    protected IItemHandler getItemHandler(final EnumFacing side) {
        return (IItemHandler)((side == null) ? this.nullHandler : this.itemManager.getWrapper((ISidedInventory)this, side));
    }
}
