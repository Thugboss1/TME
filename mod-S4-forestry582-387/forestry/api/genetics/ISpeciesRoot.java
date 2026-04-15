// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface ISpeciesRoot
{
    String getUID();
    
    Class<? extends IIndividual> getMemberClass();
    
    int getSpeciesCount();
    
    boolean isMember(final ItemStack p0);
    
    boolean isMember(final ItemStack p0, final ISpeciesType p1);
    
    boolean isMember(final IIndividual p0);
    
    @Nullable
    IIndividual getMember(final ItemStack p0);
    
    IIndividual getMember(final NBTTagCompound p0);
    
     <O, I extends IIndividual> void registerTranslator(final Object p0, final IIndividualTranslator<I, O> p1);
    
    @Nullable
     <O, I extends IIndividual> IIndividualTranslator<I, O> getTranslator(final Object p0);
    
    @Nullable
     <O, I extends IIndividual> I translateMember(final O p0);
    
    @Nullable
    ISpeciesType getType(final ItemStack p0);
    
    ISpeciesType getIconType();
    
    default ISpeciesType[] getTypes() {
        return new ISpeciesType[0];
    }
    
    ItemStack getMemberStack(final IIndividual p0, final ISpeciesType p1);
    
    default ItemStack getMemberStack(final IAlleleSpecies species, final ISpeciesType type) {
        return this.getMemberStack(this.getTemplate(species), type);
    }
    
    default ItemStack getMemberStack(final IAllele[] template, final ISpeciesType type) {
        return this.getMemberStack(this.templateAsIndividual(template), type);
    }
    
    IBreedingTracker getBreedingTracker(final World p0, @Nullable final GameProfile p1);
    
    IIndividual templateAsIndividual(final IAllele[] p0);
    
    IIndividual templateAsIndividual(final IAllele[] p0, final IAllele[] p1);
    
    IChromosome[] templateAsChromosomes(final IAllele[] p0);
    
    IChromosome[] templateAsChromosomes(final IAllele[] p0, final IAllele[] p1);
    
    IGenome templateAsGenome(final IAllele[] p0);
    
    IGenome templateAsGenome(final IAllele[] p0, final IAllele[] p1);
    
    void registerTemplate(final IAllele[] p0);
    
    void registerTemplate(final String p0, final IAllele[] p1);
    
    @Nullable
    IAllele[] getTemplate(final String p0);
    
    IAllele[] getTemplate(final IAlleleSpecies p0);
    
    IAllele[] getDefaultTemplate();
    
    IAllele[] getRandomTemplate(final Random p0);
    
    Map<String, IAllele[]> getGenomeTemplates();
    
    List<? extends IIndividual> getIndividualTemplates();
    
    default ISpeciesType getTypeForMutation(final int position) {
        return this.getIconType();
    }
    
    void registerMutation(final IMutation p0);
    
    List<? extends IMutation> getMutations(final boolean p0);
    
    List<? extends IMutation> getCombinations(final IAllele p0);
    
    List<? extends IMutation> getResultantMutations(final IAllele p0);
    
    List<IMutation> getCombinations(final IAlleleSpecies p0, final IAlleleSpecies p1, final boolean p2);
    
    Collection<? extends IMutation> getPaths(final IAllele p0, final IChromosomeType p1);
    
    Map<ItemStack, Float> getResearchCatalysts();
    
    void setResearchSuitability(final ItemStack p0, final float p1);
    
    IChromosomeType[] getKaryotype();
    
    IChromosomeType getSpeciesChromosomeType();
    
    IAlyzerPlugin getAlyzerPlugin();
    
    @Nullable
    @SideOnly(Side.CLIENT)
    default IDatabasePlugin getSpeciesPlugin() {
        return null;
    }
}
