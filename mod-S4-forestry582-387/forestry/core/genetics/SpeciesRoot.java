// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.api.genetics.IChromosome;
import forestry.api.genetics.IChromosomeType;
import java.util.Iterator;
import java.util.ArrayList;
import forestry.api.genetics.IMutation;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import forestry.api.genetics.IAlleleSpecies;
import java.util.Arrays;
import java.util.Collection;
import java.util.Random;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Map;
import forestry.api.genetics.IAllele;
import net.minecraft.item.ItemStack;
import java.util.LinkedHashMap;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IIndividualTranslator;
import java.util.HashMap;
import forestry.api.genetics.ISpeciesRoot;

public abstract class SpeciesRoot implements ISpeciesRoot
{
    private final HashMap<Object, IIndividualTranslator<IIndividual, Object>> translators;
    private final LinkedHashMap<ItemStack, Float> researchCatalysts;
    protected final HashMap<String, IAllele[]> speciesTemplates;
    
    public SpeciesRoot() {
        this.translators = new HashMap<Object, IIndividualTranslator<IIndividual, Object>>();
        this.researchCatalysts = new LinkedHashMap<ItemStack, Float>();
        this.speciesTemplates = new HashMap<String, IAllele[]>();
    }
    
    @Override
    public Map<ItemStack, Float> getResearchCatalysts() {
        return Collections.unmodifiableMap((Map<? extends ItemStack, ? extends Float>)this.researchCatalysts);
    }
    
    @Override
    public void setResearchSuitability(final ItemStack itemstack, final float suitability) {
        this.researchCatalysts.put(itemstack, suitability);
    }
    
    @Override
    public Map<String, IAllele[]> getGenomeTemplates() {
        return this.speciesTemplates;
    }
    
    @Override
    public void registerTemplate(final IAllele[] template) {
        Preconditions.checkNotNull((Object)template, (Object)"Tried to register null template");
        Preconditions.checkArgument(template.length > 0, (Object)"Tried to register empty template");
        this.registerTemplate(template[0].getUID(), template);
    }
    
    @Override
    public IAllele[] getRandomTemplate(final Random rand) {
        final Collection<IAllele[]> templates = this.speciesTemplates.values();
        final int size = templates.size();
        final IAllele[][] templatesArray = templates.toArray(new IAllele[size][]);
        return templatesArray[rand.nextInt(size)];
    }
    
    @Override
    public IAllele[] getTemplate(final String identifier) {
        final IAllele[] template = this.speciesTemplates.get(identifier);
        if (template == null) {
            return null;
        }
        return Arrays.copyOf(template, template.length);
    }
    
    @Override
    public IAllele[] getTemplate(final IAlleleSpecies species) {
        final IAllele[] template = this.getTemplate(species.getUID());
        if (template == null) {
            throw new IllegalStateException("No template found for species " + species.getUID());
        }
        return template;
    }
    
    @Override
    public <O, I extends IIndividual> void registerTranslator(final Object translatorKey, final IIndividualTranslator<I, O> translator) {
        if (!this.translators.containsKey(translatorKey)) {
            this.translators.put(translatorKey, (IIndividualTranslator<IIndividual, Object>)translator);
        }
    }
    
    @Nullable
    @Override
    public <O, I extends IIndividual> IIndividualTranslator<I, O> getTranslator(final Object translatorKey) {
        return (IIndividualTranslator)this.translators.get(translatorKey);
    }
    
    @Nullable
    @Override
    public <O, I extends IIndividual> I translateMember(final O objectToTranslator) {
        Object translatorKey = null;
        if (objectToTranslator instanceof ItemStack) {
            translatorKey = ((ItemStack)objectToTranslator).func_77973_b();
        }
        else if (objectToTranslator instanceof IBlockState) {
            translatorKey = ((IBlockState)objectToTranslator).func_177230_c();
        }
        if (translatorKey == null) {
            return null;
        }
        final IIndividualTranslator<I, O> translator = this.getTranslator(translatorKey);
        if (translator == null) {
            return null;
        }
        return translator.getIndividualFromObject(objectToTranslator);
    }
    
    @Override
    public List<IMutation> getCombinations(final IAllele other) {
        final List<IMutation> combinations = new ArrayList<IMutation>();
        for (final IMutation mutation : this.getMutations(false)) {
            if (mutation.isPartner(other)) {
                combinations.add(mutation);
            }
        }
        return combinations;
    }
    
    @Override
    public List<? extends IMutation> getResultantMutations(final IAllele other) {
        final List<IMutation> mutations = new ArrayList<IMutation>();
        final int speciesIndex = this.getSpeciesChromosomeType().ordinal();
        for (final IMutation mutation : this.getMutations(false)) {
            final IAllele[] template = mutation.getTemplate();
            if (template != null) {
                if (template.length <= speciesIndex) {
                    continue;
                }
                final IAllele speciesAllele = template[speciesIndex];
                if (speciesAllele != other) {
                    continue;
                }
                mutations.add(mutation);
            }
        }
        return mutations;
    }
    
    @Override
    public List<IMutation> getCombinations(final IAlleleSpecies parentSpecies0, final IAlleleSpecies parentSpecies1, final boolean shuffle) {
        final List<IMutation> combinations = new ArrayList<IMutation>();
        final String parentSpecies1UID = parentSpecies1.getUID();
        for (final IMutation mutation : this.getMutations(shuffle)) {
            if (mutation.isPartner(parentSpecies0)) {
                final IAllele partner = mutation.getPartner(parentSpecies0);
                if (!partner.getUID().equals(parentSpecies1UID)) {
                    continue;
                }
                combinations.add(mutation);
            }
        }
        return combinations;
    }
    
    @Override
    public Collection<? extends IMutation> getPaths(final IAllele result, final IChromosomeType chromosomeType) {
        final ArrayList<IMutation> paths = new ArrayList<IMutation>();
        for (final IMutation mutation : this.getMutations(false)) {
            if (mutation.getTemplate()[chromosomeType.ordinal()] == result) {
                paths.add(mutation);
            }
        }
        return paths;
    }
    
    @Override
    public IChromosome[] templateAsChromosomes(final IAllele[] template) {
        final Chromosome[] chromosomes = new Chromosome[template.length];
        for (int i = 0; i < template.length; ++i) {
            if (template[i] != null) {
                chromosomes[i] = new Chromosome(template[i]);
            }
        }
        return chromosomes;
    }
    
    @Override
    public IChromosome[] templateAsChromosomes(final IAllele[] templateActive, final IAllele[] templateInactive) {
        final Chromosome[] chromosomes = new Chromosome[templateActive.length];
        for (int i = 0; i < templateActive.length; ++i) {
            if (templateActive[i] != null) {
                chromosomes[i] = new Chromosome(templateActive[i], templateInactive[i]);
            }
        }
        return chromosomes;
    }
}
