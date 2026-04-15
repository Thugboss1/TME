// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.lepidopterology.genetics.Butterfly;
import forestry.api.lepidopterology.IButterfly;
import java.util.Arrays;
import forestry.lepidopterology.genetics.MothDefinition;
import forestry.lepidopterology.genetics.ButterflyDefinition;
import forestry.api.lepidopterology.IButterflyMutationBuilder;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.lepidopterology.IAlleleButterflySpeciesBuilder;
import java.awt.Color;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.AlleleManager;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IClassification;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.lepidopterology.genetics.IButterflyDefinition;

public enum ButterflySpecies implements IButterflyDefinition
{
    White_Admiral("White Admiral", "Limenitis camilla", 16448250), 
    Purple_Emperor("Purple Emperor", "Apatura iris", 4338374), 
    Red_Admiral("Red Admiral", "Vanessa atalanta", 15101764), 
    Painted_Lady("Painted Lady", "Vanessa cardui", 15573064), 
    Small_Tortoiseshell("Small Tortoiseshell", "Aglais urticae", 15365387), 
    Camberwell_Beauty("Camberwell Beauty", "Aglais antiopa", 9806540), 
    Peacock("Peacock", "Inachis io", 13842434), 
    Wall("Wall", "Lasiommata megera", 15707678), 
    Crimson_Rose("Crimson Rose", "Atrophaneura hector", 16736891), 
    Kaiser_I_Hind("Kaiser-i-Hind", "Teinopalpus imperialis", 7839808), 
    Golden_Birdwing("Golden Birdwing", "Troides aeacus", 16374814), 
    Marsh_Fritillary("Marsh Fritillary", "Euphydryas aurinia", 16747520), 
    Pearl_Bordered_Fritillary("Pearl-bordered Fritillary", "Boloria euphrosyne", 16747267), 
    Queen_Of_Spain_Fritillary("Queen of Spain Fritillary", "Issoria lathonia", 16765247), 
    Speckled_Wood("Speckled Wood", "Pararge aegeria", 16119949), 
    Scotch_Angus("Scotch Angus", "Erebia aethiops", 12735523), 
    Gatekeeper("Gatekeeper", "Pyronia tithonus", 16433962), 
    Meadow_Brown("Meadow Brown", "Maniola jurtina", 14914841), 
    Small_Heath("Small Heath", "Coenonympha pamphilus", 16754226), 
    Ringlet("Ringlet", "Aphantopus hyperantus", 9919799), 
    Monarch("Monarch", "Danaus plexippus", 16757254), 
    Marbled_White("Marbled White", "Melanargia galathea", 15527148);
    
    public static final ButterflySpecies[] VALUES;
    private final IAlleleButterflySpecies species;
    private final IClassification branch;
    private IAllele[] template;
    private IButterflyGenome genome;
    
    private ButterflySpecies(final String name, final String scientific, final int colour) {
        final String branchName = scientific.split(" ")[0].toLowerCase();
        final String binomial = scientific.split(" ")[1];
        final String branchUid = "trees." + branchName.toLowerCase();
        IClassification branch = AlleleManager.alleleRegistry.getClassification("genus." + branchUid);
        if (branch == null) {
            branch = AlleleManager.alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.GENUS, branchUid, scientific);
        }
        this.branch = branch;
        final String uid = "extrabutterflies.species." + this.toString().toLowerCase().replace("_", "");
        final String unlocalizedName = uid + ".name";
        final IClassification parent = branch.getParent();
        final String unlocalizedDescription = "for.description." + uid;
        final String texture = "butterflies/" + this.toString().toLowerCase();
        final IAlleleButterflySpeciesBuilder speciesBuilder = ButterflyManager.butterflyFactory.createSpecies(uid, unlocalizedName, "Binnie", unlocalizedDescription, "extratrees", texture, true, branch, binomial, new Color(colour));
        speciesBuilder.setRarity(0.5f);
        this.setSpeciesProperties(speciesBuilder);
        this.species = speciesBuilder.build();
    }
    
    public static void initButterflies() {
        for (final ButterflySpecies butterfly : ButterflySpecies.VALUES) {
            butterfly.init();
        }
        for (final ButterflySpecies butterfly : ButterflySpecies.VALUES) {
            butterfly.registerMutations();
        }
    }
    
    public static void preInit() {
    }
    
    private void init() {
        this.template = ButterflyManager.butterflyRoot.getDefaultTemplate();
        AlleleHelper.getInstance().set(this.template, (Enum)EnumButterflyChromosome.SPECIES, (IAllele)this.species);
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
        if (parent1 instanceof ButterflySpecies) {
            species1 = ((ButterflySpecies)parent1).species;
        }
        else if (parent1 instanceof ButterflyDefinition) {
            species1 = ((ButterflyDefinition)parent1).getSpecies();
        }
        else {
            if (!(parent1 instanceof MothDefinition)) {
                throw new IllegalArgumentException("Unknown parent1: " + parent1);
            }
            species1 = ((MothDefinition)parent1).getSpecies();
        }
        IAlleleButterflySpecies species2;
        if (parent2 instanceof ButterflySpecies) {
            species2 = ((ButterflySpecies)parent2).species;
        }
        else if (parent2 instanceof ButterflyDefinition) {
            species2 = ((ButterflyDefinition)parent2).getSpecies();
        }
        else {
            if (!(parent2 instanceof MothDefinition)) {
                throw new IllegalArgumentException("Unknown parent2: " + parent2);
            }
            species2 = ((MothDefinition)parent2).getSpecies();
        }
        return ButterflyManager.butterflyMutationFactory.createMutation(species1, species2, this.getTemplate(), chance);
    }
    
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    public final IButterflyGenome getGenome() {
        return this.genome;
    }
    
    public final IButterfly getIndividual() {
        return (IButterfly)new Butterfly(this.genome);
    }
    
    public final ItemStack getMemberStack(final EnumFlutterType flutterType) {
        final IButterfly butterfly = this.getIndividual();
        return ButterflyManager.butterflyRoot.getMemberStack((IIndividual)butterfly, (ISpeciesType)flutterType);
    }
    
    public IAlleleButterflySpecies getSpecies() {
        return this.species;
    }
    
    static {
        VALUES = values();
    }
}
