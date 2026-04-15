// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.util.math.Vec3i;
import forestry.api.genetics.IFlowerProvider;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IGenome;

public interface IBeeGenome extends IGenome
{
    IAlleleBeeSpecies getPrimary();
    
    IAlleleBeeSpecies getSecondary();
    
    float getSpeed();
    
    int getLifespan();
    
    int getFertility();
    
    EnumTolerance getToleranceTemp();
    
    EnumTolerance getToleranceHumid();
    
    boolean getNeverSleeps();
    
    boolean getToleratesRain();
    
    boolean getCaveDwelling();
    
    IFlowerProvider getFlowerProvider();
    
    int getFlowering();
    
    Vec3i getTerritory();
    
    IAlleleBeeEffect getEffect();
}
