// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IMutation;
import net.minecraft.item.Item;
import forestry.core.genetics.ItemResearchNote;
import forestry.core.ModuleCore;
import com.mojang.authlib.GameProfile;
import forestry.core.genetics.Classification;
import java.util.Collection;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IIndividual;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Map;
import java.util.HashSet;
import java.util.ArrayList;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleHandler;
import java.util.Set;
import forestry.api.genetics.IFruitFamily;
import forestry.api.genetics.IClassification;
import forestry.api.genetics.IChromosomeType;
import com.google.common.collect.HashMultimap;
import forestry.api.genetics.IAllele;
import java.util.LinkedHashMap;
import forestry.api.genetics.IAlleleRegistry;

public class AlleleRegistry implements IAlleleRegistry
{
    private static final int ALLELE_ARRAY_SIZE = 2048;
    private final LinkedHashMap<String, IAllele> alleleMap;
    private final HashMultimap<IChromosomeType, IAllele> allelesByType;
    private final HashMultimap<IAllele, IChromosomeType> typesByAllele;
    private final LinkedHashMap<String, IAllele> deprecatedAlleleMap;
    private final LinkedHashMap<String, IClassification> classificationMap;
    private final LinkedHashMap<String, IFruitFamily> fruitMap;
    private final Set<IAlleleHandler> alleleHandlers;
    private final LinkedHashMap<String, ISpeciesRoot> rootMap;
    private final ArrayList<String> blacklist;
    
    public AlleleRegistry() {
        this.alleleMap = new LinkedHashMap<String, IAllele>(2048);
        this.allelesByType = (HashMultimap<IChromosomeType, IAllele>)HashMultimap.create();
        this.typesByAllele = (HashMultimap<IAllele, IChromosomeType>)HashMultimap.create();
        this.deprecatedAlleleMap = new LinkedHashMap<String, IAllele>(32);
        this.classificationMap = new LinkedHashMap<String, IClassification>(128);
        this.fruitMap = new LinkedHashMap<String, IFruitFamily>(64);
        this.alleleHandlers = new HashSet<IAlleleHandler>();
        this.rootMap = new LinkedHashMap<String, ISpeciesRoot>(16);
        this.blacklist = new ArrayList<String>();
    }
    
    @Override
    public void registerSpeciesRoot(final ISpeciesRoot root) {
        this.rootMap.put(root.getUID(), root);
    }
    
    @Override
    public Map<String, ISpeciesRoot> getSpeciesRoot() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends ISpeciesRoot>)this.rootMap);
    }
    
    @Nullable
    @Override
    public ISpeciesRoot getSpeciesRoot(final String uid) {
        return this.rootMap.get(uid);
    }
    
    @Nullable
    @Override
    public ISpeciesRoot getSpeciesRoot(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        for (final ISpeciesRoot root : this.rootMap.values()) {
            if (root.isMember(stack)) {
                return root;
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public ISpeciesRoot getSpeciesRoot(final Class<? extends IIndividual> individualClass) {
        for (final ISpeciesRoot root : this.rootMap.values()) {
            if (root.getMemberClass().isAssignableFrom(individualClass)) {
                return root;
            }
        }
        return null;
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot(final IIndividual individual) {
        return individual.getGenome().getSpeciesRoot();
    }
    
    @Override
    public boolean isIndividual(final ItemStack stack) {
        return this.getSpeciesRoot(stack) != null;
    }
    
    @Nullable
    @Override
    public IIndividual getIndividual(final ItemStack stack) {
        final ISpeciesRoot root = this.getSpeciesRoot(stack);
        if (root == null) {
            return null;
        }
        return root.getMember(stack);
    }
    
    public void initialize() {
        this.createAndRegisterClassification(IClassification.EnumClassLevel.DOMAIN, "archaea", "Archaea");
        this.createAndRegisterClassification(IClassification.EnumClassLevel.DOMAIN, "bacteria", "Bacteria");
        final IClassification eukarya = this.createAndRegisterClassification(IClassification.EnumClassLevel.DOMAIN, "eukarya", "Eukarya");
        eukarya.addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.KINGDOM, "animalia", "Animalia"));
        eukarya.addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.KINGDOM, "plantae", "Plantae"));
        eukarya.addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.KINGDOM, "fungi", "Fungi"));
        eukarya.addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.KINGDOM, "protista", "Protista"));
        this.getClassification("kingdom.animalia").addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.PHYLUM, "arthropoda", "Arthropoda"));
        this.getClassification("phylum.arthropoda").addMemberGroup(this.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "insecta", "Insecta"));
    }
    
    @Override
    public Map<String, IAllele> getRegisteredAlleles() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends IAllele>)this.alleleMap);
    }
    
    @Override
    public Map<String, IAllele> getDeprecatedAlleleReplacements() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends IAllele>)this.deprecatedAlleleMap);
    }
    
    @Override
    public void registerAllele(final IAllele allele, final IChromosomeType... chromosomeTypes) {
        this.addValidAlleleTypes(allele, chromosomeTypes);
        this.alleleMap.put(allele.getUID(), allele);
        if (allele instanceof IAlleleSpecies) {
            final IClassification branch = ((IAlleleSpecies)allele).getBranch();
            branch.addMemberSpecies((IAlleleSpecies)allele);
        }
        for (final IAlleleHandler handler : this.alleleHandlers) {
            handler.onRegisterAllele(allele);
        }
    }
    
    @Override
    public void addValidAlleleTypes(final IAllele allele, final IChromosomeType... chromosomeTypes) {
        for (final IChromosomeType chromosomeType : chromosomeTypes) {
            if (!chromosomeType.getAlleleClass().isAssignableFrom(allele.getClass())) {
                throw new IllegalArgumentException("Allele class (" + allele.getClass() + ") does not match chromosome type (" + chromosomeType.getAlleleClass() + ").");
            }
            this.allelesByType.put((Object)chromosomeType, (Object)allele);
            this.typesByAllele.put((Object)allele, (Object)chromosomeType);
        }
    }
    
    @Override
    public void registerDeprecatedAlleleReplacement(final String deprecatedUID, final IAllele replacementAllele) {
        if (this.deprecatedAlleleMap.containsKey(deprecatedUID)) {
            return;
        }
        this.deprecatedAlleleMap.put(deprecatedUID, replacementAllele);
    }
    
    @Nullable
    @Override
    public IAllele getAllele(final String uid) {
        IAllele allele = this.alleleMap.get(uid);
        if (allele == null) {
            allele = this.deprecatedAlleleMap.get(uid);
        }
        return allele;
    }
    
    @Override
    public Collection<IAllele> getRegisteredAlleles(final IChromosomeType type) {
        return (Collection<IAllele>)Collections.unmodifiableSet((Set<?>)this.allelesByType.get((Object)type));
    }
    
    @Override
    public Collection<IChromosomeType> getChromosomeTypes(final IAllele allele) {
        return (Collection<IChromosomeType>)Collections.unmodifiableSet((Set<?>)this.typesByAllele.get((Object)allele));
    }
    
    @Override
    public void registerClassification(final IClassification branch) {
        if (this.classificationMap.containsKey(branch.getUID())) {
            throw new RuntimeException(String.format("Could not add new classification '%s', because the key is already taken by %s.", branch.getUID(), this.classificationMap.get(branch.getUID())));
        }
        this.classificationMap.put(branch.getUID(), branch);
        for (final IAlleleHandler handler : this.alleleHandlers) {
            handler.onRegisterClassification(branch);
        }
    }
    
    @Override
    public Map<String, IClassification> getRegisteredClassifications() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends IClassification>)this.classificationMap);
    }
    
    @Override
    public IClassification createAndRegisterClassification(final IClassification.EnumClassLevel level, final String uid, final String scientific) {
        return new Classification(level, uid, scientific);
    }
    
    @Override
    public IClassification createAndRegisterClassification(final IClassification.EnumClassLevel level, final String uid, final String scientific, final IClassification... members) {
        final IClassification classification = new Classification(level, uid, scientific);
        for (final IClassification member : members) {
            classification.addMemberGroup(member);
        }
        return classification;
    }
    
    @Override
    public IClassification getClassification(final String uid) {
        return this.classificationMap.get(uid);
    }
    
    @Override
    public void registerFruitFamily(final IFruitFamily family) {
        this.fruitMap.put(family.getUID(), family);
        for (final IAlleleHandler handler : this.alleleHandlers) {
            handler.onRegisterFruitFamily(family);
        }
    }
    
    @Override
    public Map<String, IFruitFamily> getRegisteredFruitFamilies() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends IFruitFamily>)this.fruitMap);
    }
    
    @Override
    public IFruitFamily getFruitFamily(final String uid) {
        return this.fruitMap.get(uid);
    }
    
    @Override
    public void registerAlleleHandler(final IAlleleHandler handler) {
        this.alleleHandlers.add(handler);
    }
    
    @Override
    public void blacklistAllele(final String uid) {
        this.blacklist.add(uid);
    }
    
    @Override
    public Collection<String> getAlleleBlacklist() {
        return Collections.unmodifiableCollection((Collection<? extends String>)this.blacklist);
    }
    
    @Override
    public boolean isBlacklisted(final String uid) {
        return this.blacklist.contains(uid);
    }
    
    @Override
    public ItemStack getSpeciesNoteStack(final GameProfile researcher, final IAlleleSpecies species) {
        return ItemResearchNote.EnumNoteType.createSpeciesNoteStack(ModuleCore.getItems().researchNote, researcher, species);
    }
    
    @Override
    public ItemStack getMutationNoteStack(final GameProfile researcher, final IMutation mutation) {
        return ItemResearchNote.EnumNoteType.createMutationNoteStack(ModuleCore.getItems().researchNote, researcher, mutation);
    }
}
