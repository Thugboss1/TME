// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.nbt.NBTTagCompound;

public abstract class TileSimpleInventory extends TileMod
{
    protected SimpleItemStackHandler itemHandler;
    
    public TileSimpleInventory() {
        this.itemHandler = this.createItemHandler();
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound par1NBTTagCompound) {
        (this.itemHandler = this.createItemHandler()).deserializeNBT(par1NBTTagCompound);
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound par1NBTTagCompound) {
        par1NBTTagCompound.func_179237_a(this.itemHandler.serializeNBT());
    }
    
    public abstract int getSizeInventory();
    
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, true);
    }
    
    public IItemHandlerModifiable getItemHandler() {
        return (IItemHandlerModifiable)this.itemHandler;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> cap, final EnumFacing side) {
        return cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)cap, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> cap, final EnumFacing side) {
        if (cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler);
        }
        return (T)super.getCapability((Capability)cap, side);
    }
    
    protected static class SimpleItemStackHandler extends ItemStackHandler
    {
        private final boolean allowWrite;
        private final TileSimpleInventory tile;
        
        public SimpleItemStackHandler(final TileSimpleInventory inv, final boolean allowWrite) {
            super(inv.getSizeInventory());
            this.allowWrite = allowWrite;
            this.tile = inv;
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            if (this.allowWrite) {
                return super.insertItem(slot, stack, simulate);
            }
            return stack;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            if (this.allowWrite) {
                return super.extractItem(slot, amount, simulate);
            }
            return ItemStack.field_190927_a;
        }
        
        public void onContentsChanged(final int slot) {
            this.tile.func_70296_d();
        }
    }
}
