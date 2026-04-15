// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class GasTank implements GasTankInfo
{
    public GasStack stored;
    private int maxGas;
    
    private GasTank() {
    }
    
    public GasTank(final int max) {
        this.maxGas = max;
    }
    
    public static GasTank readFromNBT(final NBTTagCompound nbtTags) {
        if (nbtTags == null || nbtTags.func_82582_d()) {
            return null;
        }
        final GasTank tank = new GasTank();
        tank.read(nbtTags);
        return tank;
    }
    
    public GasStack draw(final int amount, final boolean doDraw) {
        if (this.stored == null || amount <= 0) {
            return null;
        }
        final GasStack ret = new GasStack(this.stored.getGas(), Math.min(this.getStored(), amount));
        if (ret.amount > 0) {
            if (doDraw) {
                final GasStack stored = this.stored;
                stored.amount -= ret.amount;
                if (this.stored.amount <= 0) {
                    this.stored = null;
                }
            }
            return ret;
        }
        return null;
    }
    
    public int receive(final GasStack amount, final boolean doReceive) {
        if (amount == null || (this.stored != null && !this.stored.isGasEqual(amount))) {
            return 0;
        }
        final int toFill = Math.min(this.getMaxGas() - this.getStored(), amount.amount);
        if (doReceive) {
            if (this.stored == null) {
                this.stored = amount.copy().withAmount(this.getStored() + toFill);
            }
            else {
                this.stored.amount = Math.min(this.getMaxGas(), this.getStored() + amount.amount);
            }
        }
        return toFill;
    }
    
    public boolean canReceive(final Gas gas) {
        return this.getNeeded() != 0 && (this.stored == null || gas == null || gas == this.stored.getGas());
    }
    
    public boolean canReceiveType(final Gas gas) {
        return this.stored == null || gas == null || gas == this.stored.getGas();
    }
    
    public boolean canDraw(final Gas gas) {
        return this.stored != null && (gas == null || gas == this.stored.getGas());
    }
    
    public int getNeeded() {
        return this.getMaxGas() - this.getStored();
    }
    
    @Override
    public int getMaxGas() {
        return this.maxGas;
    }
    
    public void setMaxGas(final int capacity) {
        this.maxGas = capacity;
    }
    
    @Override
    public GasStack getGas() {
        return this.stored;
    }
    
    public void setGas(final GasStack stack) {
        this.stored = stack;
        if (this.stored != null) {
            this.stored.amount = Math.min(this.getMaxGas(), this.stored.amount);
            if (this.stored.amount <= 0) {
                this.stored = null;
            }
        }
    }
    
    public Gas getGasType() {
        return (this.stored != null) ? this.stored.getGas() : null;
    }
    
    @Override
    public int getStored() {
        return (this.stored != null) ? this.stored.amount : 0;
    }
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        if (this.stored != null && this.stored.getGas() != null && this.stored.amount > 0) {
            nbtTags.func_74782_a("stored", (NBTBase)this.stored.write(new NBTTagCompound()));
        }
        nbtTags.func_74768_a("maxGas", this.maxGas);
        return nbtTags;
    }
    
    public void read(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74764_b("stored")) {
            this.stored = GasStack.readFromNBT(nbtTags.func_74775_l("stored"));
            if (this.stored != null && this.stored.amount <= 0) {
                this.stored = null;
            }
        }
        if (nbtTags.func_74764_b("maxGas") && nbtTags.func_74762_e("maxGas") != 0) {
            this.maxGas = nbtTags.func_74762_e("maxGas");
        }
    }
}
