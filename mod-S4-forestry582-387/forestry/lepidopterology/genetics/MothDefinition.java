// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.lepidopterology.genetics.alleles.ButterflyAlleles;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.IButterfly;
import java.util.Arrays;
import forestry.api.lepidopterology.IButterflyMutationBuilder;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.lepidopterology.IAlleleButterflySpeciesBuilder;
import forestry.api.genetics.IClassification;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.core.utils.StringUtil;
import java.util.Locale;
import java.awt.Color;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.api.genetics.IAllele;
import forestry.api.lepidopterology.IAlleleButterflySpecies;

public enum MothDefinition implements IButterflyDefinition
{
    Brimstone(ButterflyBranchDefinition.Opisthograptis, "brimstone", "luteolata", new Color(16771648), true, 1.0f), 
    LatticedHeath(ButterflyBranchDefinition.Chiasmia, "latticedHeath", "clathrata", new Color(15921342), true, 0.5f) {
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.SIZE, EnumAllele.Size.SMALLEST);
        }
    }, 
    Atlas(ButterflyBranchDefinition.Attacus, "atlas", "atlas", new Color(14249533), false, 0.1f) {
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.SIZE, EnumAllele.Size.LARGEST);
        }
    }, 
    BombyxMori(ButterflyBranchDefinition.Bombyx, "bombyxMori", "bombyxMori", new Color(14342874), false, 0.0f) {
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.SIZE, EnumAllele.Size.SMALLEST);
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.METABOLISM, 4);
            AlleleHelper.getInstance().set(alleles, EnumButterflyChromosome.COCOON, ButterflyAlleles.cocoonSilk);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(MothDefinition.LatticedHeath, ButterflyDefinition.Brimstone, 7);
        }
    };
    
    private final IAlleleButterflySpecies species;
    private final ButterflyBranchDefinition branch;
    private IAllele[] template;
    private IButterflyGenome genome;
    
    private MothDefinition(final ButterflyBranchDefinition branchDefinition, final String speciesName, final String binomial, final Color serumColor, final boolean dominant, final float rarity) {
        this.branch = branchDefinition;
        final String uid = "moth" + this.name();
        final IClassification parent = this.branch.getBranch().getParent();
        final String unlocalizedName = "for.butterflies.species." + parent.getUID().substring(parent.getLevel().name().toLowerCase(Locale.ENGLISH).length() + 1) + '.' + speciesName;
        final String unlocalizedDescription = "for.description." + uid;
        final String texture = StringUtil.camelCaseToUnderscores("butterflies/" + uid);
        final IAlleleButterflySpeciesBuilder speciesBuilder = ButterflyManager.butterflyFactory.createSpecies("forestry." + uid, unlocalizedName, "Sengir", unlocalizedDescription, "forestry", texture, dominant, branchDefinition.getBranch(), binomial, serumColor);
        speciesBuilder.setRarity(rarity);
        speciesBuilder.setNocturnal();
        this.setSpeciesProperties(speciesBuilder);
        this.species = speciesBuilder.build();
    }
    
    public static void preInit() {
    }
    
    public static void initMoths() {
        for (final MothDefinition butterfly : values()) {
            butterfly.init();
        }
        for (final MothDefinition butterfly : values()) {
            butterfly.registerMutations();
        }
    }
    
    private void init() {
        this.template = this.branch.getTemplate();
        AlleleHelper.getInstance().set(this.template, EnumButterflyChromosome.SPECIES, this.species);
        this.setAlleles(this.template);
        this.genome = ButterflyManager.butterflyRoot.templateAsGenome(this.template);
        ButterflyManager.butterflyRoot.registerTemplate(this.template);
    }
    
    protected void setSpeciesProperties(final IAlleleButterflySpeciesBuilder species) {
    }
    
    protected void setAlleles(final IAllele[] alleles) {
    }
    
    protected void registerMutations() {
    }
    
    protected final IButterflyMutationBuilder registerMutation(final IButterflyDefinition parent1, final IButterflyDefinition parent2, final int chance) {
        IAlleleButterflySpecies species1;
        if (parent1 instanceof MothDefinition) {
            species1 = ((MothDefinition)parent1).species;
        }
        else {
            if (!(parent1 instanceof ButterflyDefinition)) {
                throw new IllegalArgumentException("Unknown parent1: " + parent1);
            }
            species1 = ((ButterflyDefinition)parent1).getSpecies();
        }
        IAlleleButterflySpecies species2;
        if (parent2 instanceof MothDefinition) {
            species2 = ((MothDefinition)parent2).species;
        }
        else {
            if (!(parent2 instanceof ButterflyDefinition)) {
                throw new IllegalArgumentException("Unknown parent2: " + parent2);
            }
            species2 = ((ButterflyDefinition)parent2).getSpecies();
        }
        return ButterflyManager.butterflyMutationFactory.createMutation(species1, species2, this.getTemplate(), chance);
    }
    
    @Override
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    @Override
    public final IButterflyGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public final IButterfly getIndividual() {
        return new Butterfly(this.genome);
    }
    
    @Override
    public final ItemStack getMemberStack(final EnumFlutterType flutterType) {
        final IButterfly butterfly = this.getIndividual();
        return ButterflyManager.butterflyRoot.getMemberStack(butterfly, flutterType);
    }
    
    public IAlleleButterflySpecies getSpecies() {
        return this.species;
    }
}
