// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.IItemHandler;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class WardedInventory implements IWardedInventory, INBTSerializable<NBTTagCompound>
{
    private ItemStackHandler wrapped;
    
    public WardedInventory(final int slots) {
        this.wrapped = new ItemStackHandler(slots);
    }
    
    @Nonnull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.wrapped.extractItem(slot, amount, simulate);
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return this.wrapped.getSlotLimit(slot);
    }
    
    @Override
    public int getSlots() {
        return this.wrapped.getSlots();
    }
    
    @Nonnull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        return this.wrapped.getStackInSlot(slot);
    }
    
    @Override
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return this.wrapped.insertItem(slot, stack, simulate);
    }
    
    @Override
    public IItemHandler getItemHandler() {
        return (IItemHandler)this.wrapped;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.wrapped.deserializeNBT(nbt);
    }
    
    public NBTTagCompound serializeNBT() {
        return this.wrapped.serializeNBT();
    }
}
