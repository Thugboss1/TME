// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.energy.implementations;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.Metadata;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\tH\u0016J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0004J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0016J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\tH\u0016J \u0010$\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0004R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003@TX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R$\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00038V@TX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u000e\u0010\u001b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lnet/modcrafters/mclib/energy/implementations/GenericEnergyStorage;", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "capacity", "", "inputRate", "outputRate", "initial", "(JJJJ)V", "canGive", "", "getCanGive", "()Z", "canTake", "getCanTake", "<set-?>", "getCapacity", "()J", "setCapacity", "(J)V", "getInputRate", "setInputRate", "getOutputRate", "setOutputRate", "value", "stored", "getStored", "setStored", "storedPower", "givePower", "power", "simulated", "forced", "onChanged", "", "old", "current", "takePower", "tesla-core-lib" })
public class GenericEnergyStorage implements IGenericEnergyStorage
{
    private long storedPower;
    private long capacity;
    private long inputRate;
    private long outputRate;
    
    @Override
    public long getCapacity() {
        return this.capacity;
    }
    
    protected void setCapacity(final long <set-?>) {
        this.capacity = <set-?>;
    }
    
    @Override
    public long getStored() {
        return this.storedPower;
    }
    
    protected void setStored(final long value) {
        this.storedPower = value;
    }
    
    @Override
    public boolean getCanGive() {
        return this.inputRate > 0L;
    }
    
    @Override
    public boolean getCanTake() {
        return this.outputRate > 0L;
    }
    
    @Override
    public long givePower(final long power, final boolean simulated) {
        return this.givePower(power, simulated, false);
    }
    
    protected final long givePower(final long power, final boolean simulated, final boolean forced) {
        final long acceptedTesla = forced ? Math.min(this.getCapacity() - this.getStored(), power) : Math.min(this.getCapacity() - this.getStored(), Math.min(this.inputRate, power));
        if (!simulated) {
            final long old = this.storedPower;
            this.storedPower += acceptedTesla;
            if (old != this.storedPower) {
                this.onChanged(old, this.storedPower);
            }
        }
        return acceptedTesla;
    }
    
    @Override
    public long takePower(final long power, final boolean simulated) {
        return this.takePower(power, simulated, false);
    }
    
    protected final long takePower(final long power, final boolean simulated, final boolean forced) {
        final long removedPower = forced ? Math.min(this.getStored(), power) : Math.min(this.getStored(), Math.min(this.outputRate, power));
        if (!simulated) {
            final long old = this.storedPower;
            this.storedPower -= removedPower;
            if (old != this.storedPower) {
                this.onChanged(old, this.storedPower);
            }
        }
        return removedPower;
    }
    
    public void onChanged(final long old, final long current) {
    }
    
    protected final long getInputRate() {
        return this.inputRate;
    }
    
    protected final void setInputRate(final long <set-?>) {
        this.inputRate = <set-?>;
    }
    
    protected final long getOutputRate() {
        return this.outputRate;
    }
    
    protected final void setOutputRate(final long <set-?>) {
        this.outputRate = <set-?>;
    }
    
    public GenericEnergyStorage(final long capacity, final long inputRate, final long outputRate, final long initial) {
        this.inputRate = inputRate;
        this.outputRate = outputRate;
        this.storedPower = initial;
        this.capacity = capacity;
    }
    
    @Override
    public boolean tryGive() {
        return DefaultImpls.tryGive(this);
    }
    
    @Override
    public boolean tryTake() {
        return DefaultImpls.tryTake(this);
    }
}
