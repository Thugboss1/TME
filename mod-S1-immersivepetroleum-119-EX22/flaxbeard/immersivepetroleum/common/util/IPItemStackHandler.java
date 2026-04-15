// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.util;

import net.minecraft.util.NonNullList;
import flaxbeard.immersivepetroleum.common.items.ItemIPInternalStorage;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.items.ItemStackHandler;

public class IPItemStackHandler extends ItemStackHandler implements ICapabilityProvider
{
    private boolean first;
    private ItemStack stack;
    @Nonnull
    private Runnable onChange;
    
    public IPItemStackHandler(final ItemStack stack) {
        this.first = true;
        this.onChange = (() -> {});
        this.stack = stack;
    }
    
    public void setTile(final TileEntity tile) {
        if (tile != null) {
            this.onChange = tile::func_70296_d;
        }
        else {
            this.onChange = (() -> {});
        }
    }
    
    public void setInventoryForUpdate(final IInventory inv) {
        if (inv != null) {
            this.onChange = inv::func_70296_d;
        }
        else {
            this.onChange = (() -> {});
        }
    }
    
    protected void onContentsChanged(final int slot) {
        super.onContentsChanged(slot);
        this.onChange.run();
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (this.first) {
            final int idealSize = ((ItemIPInternalStorage)this.stack.func_77973_b()).getSlotCount(this.stack);
            final NonNullList<ItemStack> newList = (NonNullList<ItemStack>)NonNullList.func_191197_a(idealSize, (Object)ItemStack.field_190927_a);
            for (int i = 0; i < Math.min(this.stacks.size(), idealSize); ++i) {
                newList.set(i, this.stacks.get(i));
            }
            this.stacks = newList;
            this.stack = ItemStack.field_190927_a;
            this.first = false;
        }
        return (T)((capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this : null);
    }
    
    public NonNullList<ItemStack> getContainedItems() {
        return (NonNullList<ItemStack>)this.stacks;
    }
}
