// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.world.World;
import javax.annotation.Nullable;

public interface IIndividualLiving extends IIndividual
{
    @Nullable
    IGenome getMate();
    
    int getHealth();
    
    void setHealth(final int p0);
    
    int getMaxHealth();
    
    void age(final World p0, final float p1);
    
    void mate(final IIndividual p0);
    
    boolean isAlive();
}
