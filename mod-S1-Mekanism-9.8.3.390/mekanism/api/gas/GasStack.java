// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;

public class GasStack
{
    public int amount;
    private Gas type;
    
    public GasStack(final int id, final int quantity) {
        this.type = GasRegistry.getGas(id);
        this.amount = quantity;
    }
    
    public GasStack(final Gas gas, final int quantity) {
        this.type = gas;
        this.amount = quantity;
    }
    
    private GasStack() {
    }
    
    @Nullable
    public static GasStack readFromNBT(final NBTTagCompound nbtTags) {
        if (nbtTags == null || nbtTags.func_82582_d()) {
            return null;
        }
        final GasStack stack = new GasStack();
        stack.read(nbtTags);
        if (stack.getGas() == null || stack.amount <= 0) {
            return null;
        }
        return stack;
    }
    
    public Gas getGas() {
        return this.type;
    }
    
    public GasStack withAmount(final int newAmount) {
        this.amount = newAmount;
        return this;
    }
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        this.type.write(nbtTags);
        nbtTags.func_74768_a("amount", this.amount);
        return nbtTags;
    }
    
    public void read(final NBTTagCompound nbtTags) {
        this.type = Gas.readFromNBT(nbtTags);
        this.amount = nbtTags.func_74762_e("amount");
    }
    
    public GasStack copy() {
        return new GasStack(this.type, this.amount);
    }
    
    public boolean isGasEqual(final GasStack stack) {
        return stack != null && this.getGas() == stack.getGas();
    }
    
    @Override
    public String toString() {
        return "[" + this.type + ", " + this.amount + "]";
    }
    
    @Override
    public int hashCode() {
        return (this.type == null) ? 0 : this.type.getID();
    }
}
