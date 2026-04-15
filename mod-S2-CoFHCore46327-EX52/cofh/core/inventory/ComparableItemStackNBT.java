// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class ComparableItemStackNBT extends ComparableItemStack
{
    public NBTTagCompound tag;
    
    public ComparableItemStackNBT(final ItemStack stack) {
        super(stack);
        if (!stack.func_190926_b() && stack.func_77978_p() != null) {
            this.tag = stack.func_77978_p().func_74737_b();
        }
    }
    
    @Override
    public boolean isEqual(final ComparableItemStack other) {
        if (other == null) {
            return false;
        }
        if (this.metadata == other.metadata) {
            if (this.item == other.item) {
                return true;
            }
            if (this.item != null && other.item != null) {
                return this.item.delegate.get() == other.item.delegate.get();
            }
        }
        return false;
    }
    
    @Override
    public boolean isStackEqual(final ComparableItemStack other) {
        return super.isStackEqual(other) && this.isStackTagEqual((ComparableItemStackNBT)other);
    }
    
    private boolean isStackTagEqual(final ComparableItemStackNBT other) {
        return (this.tag == null) ? (other.tag == null) : (other.tag != null && this.tag.equals((Object)other.tag));
    }
    
    @Override
    public ItemStack toItemStack() {
        final ItemStack ret = super.toItemStack();
        if (!ret.func_190926_b() && this.tag != null) {
            ret.func_77982_d(this.tag.func_74737_b());
        }
        return ret;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ComparableItemStackNBT && this.isItemEqual((ComparableItemStack)o) && this.isStackTagEqual((ComparableItemStackNBT)o);
    }
    
    @Override
    public int hashCode() {
        return (this.oreID != -1) ? this.oreName.hashCode() : ((this.tag != null) ? (17 + this.tag.toString().hashCode() * 31 + (this.metadata & 0xFFFF) + (this.getId() << 16)) : ((this.metadata & 0xFFFF) | this.getId() << 16));
    }
}
