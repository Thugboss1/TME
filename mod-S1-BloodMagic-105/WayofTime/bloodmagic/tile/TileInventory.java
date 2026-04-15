// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.util.helper.TextHelper;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;
import WayofTime.bloodmagic.tile.base.TileBase;

public class TileInventory extends TileBase implements IInventory
{
    protected int[] syncedSlots;
    protected NonNullList<ItemStack> inventory;
    IItemHandler handlerDown;
    IItemHandler handlerUp;
    IItemHandler handlerNorth;
    IItemHandler handlerSouth;
    IItemHandler handlerWest;
    IItemHandler handlerEast;
    private int size;
    private String name;
    
    public TileInventory(final int size, final String name) {
        this.syncedSlots = new int[0];
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.size = size;
        this.name = name;
        this.initializeItemHandlers();
    }
    
    protected boolean isSyncedSlot(final int slot) {
        for (final int s : this.syncedSlots) {
            if (s == slot) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        super.deserialize(tagCompound);
        final NBTTagList tags = tagCompound.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.size, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            if (!this.isSyncedSlot(i)) {
                final NBTTagCompound data = tags.func_150305_b(i);
                final byte j = data.func_74771_c("Slot");
                if (j >= 0 && j < this.inventory.size()) {
                    this.inventory.set((int)j, (Object)new ItemStack(data));
                }
            }
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        super.serialize(tagCompound);
        final NBTTagList tags = new NBTTagList();
        for (int i = 0; i < this.inventory.size(); ++i) {
            if (!((ItemStack)this.inventory.get(i)).func_190926_b() && !this.isSyncedSlot(i)) {
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74774_a("Slot", (byte)i);
                ((ItemStack)this.inventory.get(i)).func_77955_b(data);
                tags.func_74742_a((NBTBase)data);
            }
        }
        tagCompound.func_74782_a("Items", (NBTBase)tags);
        return tagCompound;
    }
    
    public void dropItems() {
        InventoryHelper.func_180175_a(this.func_145831_w(), this.func_174877_v(), (IInventory)this);
    }
    
    public int func_70302_i_() {
        return this.size;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.inventory.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        if (this.func_70301_a(index).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!this.func_145831_w().field_72995_K) {
            this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
        }
        if (this.func_70301_a(index).func_190916_E() <= count) {
            final ItemStack itemStack = (ItemStack)this.inventory.get(index);
            this.inventory.set(index, (Object)ItemStack.field_190927_a);
            this.func_70296_d();
            return itemStack;
        }
        final ItemStack itemStack = ((ItemStack)this.inventory.get(index)).func_77979_a(count);
        this.func_70296_d();
        return itemStack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        if (!((ItemStack)this.inventory.get(slot)).func_190926_b()) {
            final ItemStack itemStack = (ItemStack)this.inventory.get(slot);
            this.func_70299_a(slot, ItemStack.field_190927_a);
            return itemStack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.inventory.set(slot, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
        if (!this.func_145831_w().field_72995_K) {
            this.func_145831_w().func_184138_a(this.func_174877_v(), this.func_145831_w().func_180495_p(this.func_174877_v()), this.func_145831_w().func_180495_p(this.func_174877_v()), 3);
        }
    }
    
    public int func_70297_j_() {
        return 64;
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
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.size, (Object)ItemStack.field_190927_a);
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.inventory) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public String func_70005_c_() {
        return TextHelper.localize("tile.bloodmagic." + this.name + ".name", new Object[0]);
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    protected void initializeItemHandlers() {
        if (this instanceof ISidedInventory) {
            this.handlerDown = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.DOWN);
            this.handlerUp = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.UP);
            this.handlerNorth = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.NORTH);
            this.handlerSouth = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.SOUTH);
            this.handlerWest = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.WEST);
            this.handlerEast = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, EnumFacing.EAST);
        }
        else {
            this.handlerDown = (IItemHandler)new InvWrapper((IInventory)this);
            this.handlerUp = this.handlerDown;
            this.handlerNorth = this.handlerDown;
            this.handlerSouth = this.handlerDown;
            this.handlerWest = this.handlerDown;
            this.handlerEast = this.handlerDown;
        }
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (facing != null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            switch (facing) {
                case DOWN: {
                    return (T)this.handlerDown;
                }
                case EAST: {
                    return (T)this.handlerEast;
                }
                case NORTH: {
                    return (T)this.handlerNorth;
                }
                case SOUTH: {
                    return (T)this.handlerSouth;
                }
                case UP: {
                    return (T)this.handlerUp;
                }
                case WEST: {
                    return (T)this.handlerWest;
                }
            }
        }
        else if (facing == null && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.handlerDown;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
}
