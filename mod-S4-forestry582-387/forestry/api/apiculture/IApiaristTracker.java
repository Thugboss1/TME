// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IBreedingTracker;

public interface IApiaristTracker extends IBreedingTracker
{
    void registerQueen(final IIndividual p0);
    
    int getQueenCount();
    
    void registerPrincess(final IIndividual p0);
    
    int getPrincessCount();
    
    void registerDrone(final IIndividual p0);
    
    int getDroneCount();
}
