// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.lepidopterology;

import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.core.IErrorState;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.genetics.IIndividualLiving;

public interface IButterfly extends IIndividualLiving
{
    IButterflyGenome getGenome();
    
    IButterflyGenome getMate();
    
    float getSize();
    
    boolean canSpawn(final World p0, final double p1, final double p2, final double p3);
    
    boolean canTakeFlight(final World p0, final double p1, final double p2, final double p3);
    
    boolean isAcceptedEnvironment(final World p0, final double p1, final double p2, final double p3);
    
    @Nullable
    IButterfly spawnCaterpillar(final World p0, final IButterflyNursery p1);
    
    Set<IErrorState> getCanGrow(final IButterflyNursery p0, @Nullable final IButterflyCocoon p1);
    
    Set<IErrorState> getCanSpawn(final IButterflyNursery p0, @Nullable final IButterflyCocoon p1);
    
    NonNullList<ItemStack> getLootDrop(final IEntityButterfly p0, final boolean p1, final int p2);
    
    NonNullList<ItemStack> getCaterpillarDrop(final IButterflyNursery p0, final boolean p1, final int p2);
    
    NonNullList<ItemStack> getCocoonDrop(final IButterflyCocoon p0);
    
    IButterfly copy();
}
