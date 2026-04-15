// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

public interface IImpetusStorage
{
    long receiveEnergy(final long p0, final boolean p1);
    
    long extractEnergy(final long p0, final boolean p1);
    
    long getEnergyStored();
    
    long getMaxEnergyStored();
    
    boolean canReceive();
    
    boolean canExtract();
    
    default void onEnergyChanged() {
    }
}
