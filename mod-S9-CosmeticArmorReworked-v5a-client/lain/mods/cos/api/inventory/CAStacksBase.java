// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.api.inventory;

import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.IItemHandler;

public class CAStacksBase implements IItemHandler, IItemHandlerModifiable, INBTSerializable<NBTTagCompound>
{
    protected NonNullList<ItemStack> stacks;
    protected boolean[] isSkinArmor;
    
    public CAStacksBase() {
        this(4);
    }
    
    public CAStacksBase(final int size) {
        this.setSize(size);
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.setSize(nbt.func_150297_b("CosArmor.Inventory.Size", 3) ? nbt.func_74762_e("CosArmor.Inventory.Size") : this.stacks.size());
        final NBTTagList tagList = nbt.func_150295_c("CosArmor.Inventory", 10);
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound itemTags = tagList.func_150305_b(i);
            final int slot = itemTags.func_74771_c("Slot") & 0xFF;
            if (slot >= 0 && slot < this.stacks.size()) {
                this.stacks.set(slot, (Object)new ItemStack(itemTags));
                this.isSkinArmor[slot] = itemTags.func_74767_n("isSkinArmor");
            }
        }
        this.onLoad();
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return ItemStack.field_190927_a;
        }
        this.validateSlotIndex(slot);
        final ItemStack existing = (ItemStack)this.stacks.get(slot);
        if (existing.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toExtract = Math.min(amount, existing.func_77976_d());
        if (existing.func_190916_E() <= toExtract) {
            if (!simulate) {
                this.stacks.set(slot, (Object)ItemStack.field_190927_a);
                this.onContentsChanged(slot);
            }
            return existing;
        }
        if (!simulate) {
            this.stacks.set(slot, (Object)ItemHandlerHelper.copyStackWithSize(existing, existing.func_190916_E() - toExtract));
            this.onContentsChanged(slot);
        }
        return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public int getSlots() {
        return this.stacks.size();
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        this.validateSlotIndex(slot);
        return (ItemStack)this.stacks.get(slot);
    }
    
    protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
        return Math.min(this.getSlotLimit(slot), stack.func_77976_d());
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        this.validateSlotIndex(slot);
        final ItemStack existing = (ItemStack)this.stacks.get(slot);
        int limit = this.getStackLimit(slot, stack);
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
                this.stacks.set(slot, (Object)(reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack));
            }
            else {
                existing.func_190917_f(reachedLimit ? limit : stack.func_190916_E());
            }
            this.onContentsChanged(slot);
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - limit) : ItemStack.field_190927_a;
    }
    
    public boolean isSkinArmor(final int slot) {
        this.validateSlotIndex(slot);
        return this.isSkinArmor[slot];
    }
    
    protected void onContentsChanged(final int slot) {
    }
    
    protected void onLoad() {
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagList nbtTagList = new NBTTagList();
        for (int i = 0; i < this.stacks.size(); ++i) {
            final NBTTagCompound itemTag = new NBTTagCompound();
            itemTag.func_74774_a("Slot", (byte)i);
            if (!((ItemStack)this.stacks.get(i)).func_190926_b()) {
                ((ItemStack)this.stacks.get(i)).func_77955_b(itemTag);
            }
            itemTag.func_74757_a("isSkinArmor", this.isSkinArmor[i]);
            nbtTagList.func_74742_a((NBTBase)itemTag);
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74782_a("CosArmor.Inventory", (NBTBase)nbtTagList);
        nbt.func_74768_a("CosArmor.Inventory.Size", this.stacks.size());
        return nbt;
    }
    
    public void setSize(final int size) {
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.isSkinArmor = new boolean[size];
    }
    
    public void setSkinArmor(final int slot, final boolean enabled) {
        this.validateSlotIndex(slot);
        if (this.isSkinArmor[slot] == enabled) {
            return;
        }
        this.isSkinArmor[slot] = enabled;
        this.onContentsChanged(slot);
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
        this.validateSlotIndex(slot);
        if (ItemStack.func_77989_b((ItemStack)this.stacks.get(slot), stack)) {
            return;
        }
        this.stacks.set(slot, (Object)stack);
        this.onContentsChanged(slot);
    }
    
    protected void validateSlotIndex(final int slot) {
        if (slot < 0 || slot >= this.stacks.size()) {
            throw new RuntimeException("Slot " + slot + " not in valid range - [0," + this.stacks.size() + ")");
        }
    }
}
