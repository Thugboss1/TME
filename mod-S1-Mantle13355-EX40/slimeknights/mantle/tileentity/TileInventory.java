// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.tileentity;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import slimeknights.mantle.util.ItemStackList;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class TileInventory extends MantleTileEntity implements IInventory
{
    private NonNullList<ItemStack> inventory;
    protected String inventoryTitle;
    protected boolean hasCustomName;
    protected int stackSizeLimit;
    protected IItemHandlerModifiable itemHandler;
    
    public TileInventory(final String name, final int inventorySize) {
        this(name, inventorySize, 64);
    }
    
    public TileInventory(final String name, final int inventorySize, final int maxStackSize) {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(inventorySize, (Object)ItemStack.field_190927_a);
        this.stackSizeLimit = maxStackSize;
        this.inventoryTitle = name;
        this.itemHandler = (IItemHandlerModifiable)new InvWrapper((IInventory)this);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public IItemHandlerModifiable getItemHandler() {
        return this.itemHandler;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        if (slot < 0 || slot >= this.inventory.size()) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)this.inventory.get(slot);
    }
    
    public boolean isStackInSlot(final int slot) {
        return !this.func_70301_a(slot).func_190926_b();
    }
    
    private void resizeInternal(final int size) {
        if (size == this.inventory.size()) {
            return;
        }
        final ItemStackList newInventory = ItemStackList.withSize(size);
        for (int i = 0; i < size && i < this.inventory.size(); ++i) {
            newInventory.set(i, this.inventory.get(i));
        }
        this.inventory = newInventory;
    }
    
    public void resize(final int size) {
        this.resizeInternal(size);
        this.markDirtyFast();
    }
    
    public int func_70302_i_() {
        return this.inventory.size();
    }
    
    public int func_70297_j_() {
        return this.stackSizeLimit;
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack itemstack) {
        if (slot < 0 || slot >= this.inventory.size()) {
            return;
        }
        final ItemStack current = (ItemStack)this.inventory.get(slot);
        this.inventory.set(slot, (Object)itemstack);
        if (!itemstack.func_190926_b() && itemstack.func_190916_E() > this.func_70297_j_()) {
            itemstack.func_190920_e(this.func_70297_j_());
        }
        if (!ItemStack.func_77989_b(current, itemstack)) {
            this.markDirtyFast();
        }
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int quantity) {
        if (quantity <= 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack itemStack = this.func_70301_a(slot);
        if (itemStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (itemStack.func_190916_E() <= quantity) {
            this.func_70299_a(slot, ItemStack.field_190927_a);
            this.markDirtyFast();
            return itemStack;
        }
        itemStack = itemStack.func_77979_a(quantity);
        if (this.func_70301_a(slot).func_190916_E() == 0) {
            this.func_70299_a(slot, ItemStack.field_190927_a);
        }
        this.markDirtyFast();
        return itemStack;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slot) {
        final ItemStack itemStack = this.func_70301_a(slot);
        this.func_70299_a(slot, ItemStack.field_190927_a);
        return itemStack;
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack itemstack) {
        return slot < this.func_70302_i_() && (((ItemStack)this.inventory.get(slot)).func_190926_b() || itemstack.func_190916_E() + ((ItemStack)this.inventory.get(slot)).func_190916_E() <= this.func_70297_j_());
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.inventory.size(); ++i) {
            this.inventory.set(i, (Object)ItemStack.field_190927_a);
        }
    }
    
    @Nonnull
    public String func_70005_c_() {
        return this.inventoryTitle;
    }
    
    public boolean func_145818_k_() {
        return this.hasCustomName;
    }
    
    public void setCustomName(final String customName) {
        this.hasCustomName = true;
        this.inventoryTitle = customName;
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        if (this.func_145818_k_()) {
            return (ITextComponent)new TextComponentString(this.func_70005_c_());
        }
        return (ITextComponent)new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        return this.field_145850_b.func_175625_s(this.field_174879_c) == this && this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c() != Blocks.field_150350_a && entityplayer.func_70092_e(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
    }
    
    public void func_145839_a(final NBTTagCompound tags) {
        super.func_145839_a(tags);
        this.resizeInternal(tags.func_74762_e("InventorySize"));
        this.readInventoryFromNBT(tags);
        if (tags.func_150297_b("CustomName", 8)) {
            this.inventoryTitle = tags.func_74779_i("CustomName");
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound tags) {
        super.func_189515_b(tags);
        tags.func_74768_a("InventorySize", this.inventory.size());
        this.writeInventoryToNBT(tags);
        if (this.func_145818_k_()) {
            tags.func_74778_a("CustomName", this.inventoryTitle);
        }
        return tags;
    }
    
    public void writeInventoryToNBT(final NBTTagCompound tag) {
        final IInventory inventory = (IInventory)this;
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            if (!inventory.func_70301_a(i).func_190926_b()) {
                final NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.func_74774_a("Slot", (byte)i);
                inventory.func_70301_a(i).func_77955_b(itemTag);
                nbttaglist.func_74742_a((NBTBase)itemTag);
            }
        }
        tag.func_74782_a("Items", (NBTBase)nbttaglist);
    }
    
    public void readInventoryFromNBT(final NBTTagCompound tag) {
        final NBTTagList nbttaglist = tag.func_150295_c("Items", 10);
        final int limit = this.func_70297_j_();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound itemTag = nbttaglist.func_150305_b(i);
            final int slot = itemTag.func_74771_c("Slot") & 0xFF;
            if (slot >= 0 && slot < this.inventory.size()) {
                final ItemStack stack = new ItemStack(itemTag);
                if (!stack.func_190926_b() && stack.func_190916_E() > limit) {
                    stack.func_190920_e(limit);
                }
                this.inventory.set(slot, (Object)stack);
            }
        }
    }
    
    @Nonnull
    public ItemStack getStackInSlotOnClosing(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.inventory) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
}
