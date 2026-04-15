// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.container;

import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.items.IItemHandlerModifiable;

public class MainHandItemHandler implements IItemHandlerModifiable
{
    protected EntityLivingBase entity;
    
    public MainHandItemHandler(final EntityLivingBase e) {
        this.entity = e;
    }
    
    protected void validateSlotIndex(final int slot) {
        if (slot != 0) {
            throw new RuntimeException("Slot " + slot + " not in valid range - [0,1)");
        }
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return ItemStack.field_190927_a;
        }
        this.validateSlotIndex(slot);
        final ItemStack existing = this.getStackInSlot(slot);
        if (existing.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toExtract = Math.min(amount, existing.func_77976_d());
        if (existing.func_190916_E() <= toExtract) {
            if (!simulate) {
                this.entity.func_184611_a(EnumHand.MAIN_HAND, ItemStack.field_190927_a);
                this.onContentsChanged(slot);
            }
            return existing;
        }
        if (!simulate) {
            this.entity.func_184611_a(EnumHand.MAIN_HAND, ItemHandlerHelper.copyStackWithSize(existing, existing.func_190916_E() - toExtract));
            this.onContentsChanged(slot);
        }
        return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public int getSlots() {
        return 1;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        this.validateSlotIndex(slot);
        final ItemStack stack = this.entity.func_184614_ca();
        return (stack != null) ? stack : ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        this.validateSlotIndex(slot);
        final ItemStack existing = this.getStackInSlot(slot);
        int limit = Math.min(this.getSlotLimit(slot), stack.func_77976_d());
        if (!existing.func_190926_b()) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, existing)) {
                return stack;
            }
            limit -= existing.func_190916_E();
        }
        if (limit <= 0) {
            return stack;
        }
        final boolean reachedLimit = stack.func_190916_E() > limit;
        if (!simulate) {
            if (existing.func_190926_b()) {
                this.entity.func_184611_a(EnumHand.MAIN_HAND, reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            }
            else {
                existing.func_190917_f(reachedLimit ? limit : stack.func_190916_E());
            }
            this.onContentsChanged(slot);
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - limit) : ItemStack.field_190927_a;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.validateSlotIndex(slot);
        this.entity.func_184611_a(EnumHand.MAIN_HAND, stack);
        this.onContentsChanged(slot);
    }
    
    public void onContentsChanged(final int slot) {
    }
}
