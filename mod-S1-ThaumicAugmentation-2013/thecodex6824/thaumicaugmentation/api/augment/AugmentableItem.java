// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class AugmentableItem implements IAugmentableItem, INBTSerializable<NBTTagCompound>
{
    private ItemStack[] augments;
    
    public AugmentableItem(final int slots) {
        Arrays.fill(this.augments = new ItemStack[slots], 0, this.augments.length, ItemStack.field_190927_a);
    }
    
    public AugmentableItem(final ItemStack[] augs) {
        this.augments = Arrays.copyOf(augs, augs.length);
        for (int i = 0; i < this.augments.length; ++i) {
            if (this.augments[i] == null) {
                this.augments[i] = ItemStack.field_190927_a;
            }
        }
    }
    
    @Override
    public void setAugment(final ItemStack augment, final int slot) {
        if (slot > -1 && slot < this.augments.length) {
            this.augments[slot] = ((augment != null) ? augment : ItemStack.field_190927_a);
        }
    }
    
    @Override
    public ItemStack[] setAllAugments(final ItemStack[] augs) {
        final ItemStack[] old = Arrays.copyOf(this.augments, this.augments.length);
        for (int i = 0; i < Math.min(this.augments.length, augs.length); ++i) {
            this.augments[i] = ((augs[i] != null) ? augs[i] : ItemStack.field_190927_a);
        }
        return old;
    }
    
    @Override
    public ItemStack[] getAllAugments() {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>(this.augments.length);
        for (final ItemStack stack : this.augments) {
            if (!stack.func_190926_b()) {
                stacks.add(stack);
            }
        }
        return stacks.toArray(new ItemStack[stacks.size()]);
    }
    
    @Override
    public ItemStack getAugment(final int slot) {
        if (slot > -1 && slot < this.augments.length) {
            return this.augments[slot];
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack removeAugment(final int slot) {
        if (slot > -1 && slot < this.augments.length) {
            final ItemStack old = this.augments[slot];
            this.augments[slot] = ItemStack.field_190927_a;
            return old;
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public int getUsedAugmentSlots() {
        for (int i = 0; i < this.augments.length; ++i) {
            if (this.augments[i].func_190926_b()) {
                return i;
            }
        }
        return this.getTotalAugmentSlots();
    }
    
    @Override
    public int getTotalAugmentSlots() {
        return this.augments.length;
    }
    
    @Override
    public boolean isAugmentAcceptable(final ItemStack augment, final int slot) {
        for (final ItemStack aug : this.augments) {
            if (!aug.func_190926_b() && !((IAugment)aug.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null)).isCompatible(augment)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getNextAvailableSlot() {
        for (int i = 0; i < this.augments.length; ++i) {
            if (this.augments[i].func_190926_b()) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public boolean isAugmented() {
        for (final ItemStack stack : this.augments) {
            if (!stack.func_190926_b()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public NBTTagCompound getSyncNBT() {
        return this.serializeNBT();
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound tag) {
        this.deserializeNBT(tag);
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("slots", this.augments.length);
        for (int i = 0; i < this.augments.length; ++i) {
            final ItemStack stack = this.augments[i];
            if (stack != null && !stack.func_190926_b()) {
                data.func_74782_a("slot" + i, (NBTBase)stack.serializeNBT());
            }
        }
        return data;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        final NBTTagCompound data = nbt;
        final int slots = data.func_74762_e("slots");
        if (slots < 256) {
            this.augments = new ItemStack[slots];
            for (int i = 0; i < this.augments.length; ++i) {
                if (data.func_150297_b("slot" + i, 10)) {
                    this.augments[i] = new ItemStack(data.func_74775_l("slot" + i));
                }
                else {
                    this.augments[i] = ItemStack.field_190927_a;
                }
            }
        }
    }
}
