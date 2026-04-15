// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IFruitFamily;
import java.util.List;
import forestry.api.genetics.IChromosome;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRootPollinatable;

public interface ITreeRoot extends ISpeciesRootPollinatable
{
    boolean isMember(final ItemStack p0);
    
    @Nullable
    ITree getMember(final ItemStack p0);
    
    ITree getMember(final NBTTagCompound p0);
    
    ITree templateAsIndividual(final IAllele[] p0);
    
    ITree templateAsIndividual(final IAllele[] p0, final IAllele[] p1);
    
    ITreeGenome templateAsGenome(final IAllele[] p0);
    
    ITreeGenome templateAsGenome(final IAllele[] p0, final IAllele[] p1);
    
    IArboristTracker getBreedingTracker(final World p0, @Nullable final GameProfile p1);
    
    void registerLeafTickHandler(final ILeafTickHandler p0);
    
    Collection<ILeafTickHandler> getLeafTickHandlers();
    
    @Nullable
    EnumGermlingType getType(final ItemStack p0);
    
    @Nullable
    ITree getTree(final World p0, final BlockPos p1);
    
    ITree getTree(final World p0, final ITreeGenome p1);
    
    boolean plantSapling(final World p0, final ITree p1, final GameProfile p2, final BlockPos p3);
    
    IChromosome[] templateAsChromosomes(final IAllele[] p0);
    
    IChromosome[] templateAsChromosomes(final IAllele[] p0, final IAllele[] p1);
    
    boolean setFruitBlock(final World p0, final ITreeGenome p1, final IAlleleFruit p2, final float p3, final BlockPos p4);
    
    List<ITreekeepingMode> getTreekeepingModes();
    
    ITreekeepingMode getTreekeepingMode(final World p0);
    
    @Nullable
    ITreekeepingMode getTreekeepingMode(final String p0);
    
    void registerTreekeepingMode(final ITreekeepingMode p0);
    
    void setTreekeepingMode(final World p0, final ITreekeepingMode p1);
    
    List<ITree> getIndividualTemplates();
    
    List<ITreeMutation> getMutations(final boolean p0);
    
    Collection<IFruitProvider> getFruitProvidersForFruitFamily(final IFruitFamily p0);
}
