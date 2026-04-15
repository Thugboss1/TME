// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

public interface IEnergyHandler
{
    long getCurrentEnergy();
    
    void setCurrentEnergy(final long p0);
    
    long getMaxEnergy();
    
    default long getRemainingCapacity() {
        return this.getMaxEnergy() - this.getCurrentEnergy();
    }
}
