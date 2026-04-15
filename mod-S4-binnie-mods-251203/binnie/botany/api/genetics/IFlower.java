// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.IGenome;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;

public interface IFlower extends IIndividual
{
    IFlowerGenome getGenome();
    
    @Nullable
    IFlowerGenome getMate();
    
    void mate(final IFlower p0);
    
    void removeMate();
    
    IFlower getOffspring(final World p0, final BlockPos p1);
    
    int getAge();
    
    void setAge(final int p0);
    
    void age();
    
    int getMaxAge();
    
    boolean isWilted();
    
    void setWilted(final boolean p0);
    
    boolean hasFlowered();
    
    void setFlowered(final boolean p0);
}
