// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.energy;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u0014" }, d2 = { "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "", "canGive", "", "getCanGive", "()Z", "canTake", "getCanTake", "capacity", "", "getCapacity", "()J", "stored", "getStored", "givePower", "power", "simulated", "takePower", "tryGive", "tryTake", "tesla-core-lib" })
public interface IGenericEnergyStorage
{
    long getCapacity();
    
    long getStored();
    
    boolean getCanGive();
    
    long givePower(final long p0, final boolean p1);
    
    boolean tryGive();
    
    boolean getCanTake();
    
    long takePower(final long p0, final boolean p1);
    
    boolean tryTake();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean tryGive(final IGenericEnergyStorage $this) {
            return 1L == $this.givePower(1L, true);
        }
        
        public static boolean tryTake(final IGenericEnergyStorage $this) {
            return 1L == $this.takePower(1L, true);
        }
    }
}
