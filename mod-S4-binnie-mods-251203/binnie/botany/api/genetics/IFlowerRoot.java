// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.genetics;

import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import java.util.List;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;

public interface IFlowerRoot extends ISpeciesRoot
{
    @Nullable
    IFlower getMember(final ItemStack p0);
    
    IFlower templateAsIndividual(final IAllele[] p0);
    
    IFlower templateAsIndividual(final IAllele[] p0, final IAllele[] p1);
    
    IFlowerGenome templateAsGenome(final IAllele[] p0);
    
    IFlowerGenome templateAsGenome(final IAllele[] p0, final IAllele[] p1);
    
    IBotanistTracker getBreedingTracker(final World p0, @Nullable final GameProfile p1);
    
    List<? extends IFlowerMutation> getMutations(final boolean p0);
    
    @Nullable
    EnumFlowerStage getType(final ItemStack p0);
    
    IFlower getFlower(final IFlowerGenome p0);
    
    void addConversion(final ItemStack p0, final IAllele[] p1);
    
    @Nullable
    IFlower getConversion(final ItemStack p0);
    
    Collection<IColorMix> getColorMixes(final boolean p0);
    
    void registerColourMix(final IColorMix p0);
    
    boolean plant(final World p0, final BlockPos p1, final IFlower p2, final GameProfile p3);
    
    void tryGrowSection(final World p0, final BlockPos p1);
    
    void onGrowFromSeed(final World p0, final BlockPos p1);
}
