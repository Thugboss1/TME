// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.passive.IAnimals;

public interface IEntityButterfly extends IAnimals
{
    void changeExhaustion(final int p0);
    
    int getExhaustion();
    
    IButterfly getButterfly();
    
    EntityCreature getEntity();
    
    @Nullable
    IIndividual getPollen();
    
    void setPollen(@Nullable final IIndividual p0);
    
    boolean canMateWith(final IEntityButterfly p0);
    
    boolean canMate();
}
