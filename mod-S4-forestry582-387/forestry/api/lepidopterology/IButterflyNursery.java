// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import net.minecraft.world.World;
import forestry.api.genetics.IIndividual;
import javax.annotation.Nullable;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IHousing;

public interface IButterflyNursery extends IHousing, IClimateProvider
{
    @Nullable
    IButterfly getCaterpillar();
    
    @Nullable
    IIndividual getNanny();
    
    void setCaterpillar(@Nullable final IButterfly p0);
    
    boolean canNurse(final IButterfly p0);
    
    World getWorldObj();
}
