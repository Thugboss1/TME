// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IAlleleRegistry;
import forestry.api.genetics.AlleleManager;
import java.util.Arrays;
import forestry.lepidopterology.genetics.alleles.ButterflyAlleles;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.genetics.IClassification;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.core.genetics.IBranchDefinition;

public enum ButterflyBranchDefinition implements IBranchDefinition
{
    Anthocharis, 
    Attacus, 
    Bassarona, 
    Batesia, 
    Bombyx, 
    Celastrina, 
    Cethosia, 
    Chiasmia, 
    Colias, 
    Danaus, 
    Gonepteryx, 
    Greta, 
    Heliconius, 
    Morpho, 
    Myscelia, 
    Opisthograptis, 
    Papilio, 
    Parantica, 
    Pararge, 
    Pieris, 
    Polygonia, 
    Pontia, 
    Protographium, 
    Siproeta, 
    Speyeria;
    
    @Nullable
    private static IAllele[] defaultTemplate;
    private final IClassification branch;
    
    private ButterflyBranchDefinition() {
        this.branch = new BranchButterflies(this.name());
    }
    
    @Override
    public IAllele[] getTemplate() {
        if (ButterflyBranchDefinition.defaultTemplate == null) {
            ButterflyBranchDefinition.defaultTemplate = new IAllele[EnumButterflyChromosome.values().length];
            final AlleleHelper alleleHelper = AlleleHelper.getInstance();
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.SIZE, EnumAllele.Size.SMALL);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.SPEED, EnumAllele.Speed.SLOWEST);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.LIFESPAN, EnumAllele.Lifespan.SHORTER);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.METABOLISM, 3);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.FERTILITY, 3);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.TEMPERATURE_TOLERANCE, EnumAllele.Tolerance.NONE);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.HUMIDITY_TOLERANCE, EnumAllele.Tolerance.NONE);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.NOCTURNAL, false);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.TOLERANT_FLYER, false);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.FIRE_RESIST, false);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.FLOWER_PROVIDER, EnumAllele.Flowers.VANILLA);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.EFFECT, ButterflyAlleles.butterflyNone);
            alleleHelper.set(ButterflyBranchDefinition.defaultTemplate, EnumButterflyChromosome.COCOON, ButterflyAlleles.cocoonDefault);
        }
        return Arrays.copyOf(ButterflyBranchDefinition.defaultTemplate, ButterflyBranchDefinition.defaultTemplate.length);
    }
    
    @Override
    public IClassification getBranch() {
        return this.branch;
    }
    
    public static void createAlleles() {
        final IAlleleRegistry alleleRegistry = AlleleManager.alleleRegistry;
        alleleRegistry.getClassification("class.insecta").addMemberGroup(alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "lepidoptera", "Lepidoptera", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "geometridae", "Geometridae", ButterflyBranchDefinition.Opisthograptis.getBranch(), ButterflyBranchDefinition.Chiasmia.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "saturniidae", "Saturniidae", ButterflyBranchDefinition.Attacus.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "pieridae", "Pieridae", ButterflyBranchDefinition.Pieris.getBranch(), ButterflyBranchDefinition.Gonepteryx.getBranch(), ButterflyBranchDefinition.Anthocharis.getBranch(), ButterflyBranchDefinition.Colias.getBranch(), ButterflyBranchDefinition.Pontia.getBranch(), ButterflyBranchDefinition.Celastrina.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "nymphalidae", "Nymphalidae", ButterflyBranchDefinition.Pararge.getBranch(), ButterflyBranchDefinition.Polygonia.getBranch(), ButterflyBranchDefinition.Morpho.getBranch(), ButterflyBranchDefinition.Greta.getBranch(), ButterflyBranchDefinition.Batesia.getBranch(), ButterflyBranchDefinition.Myscelia.getBranch(), ButterflyBranchDefinition.Danaus.getBranch(), ButterflyBranchDefinition.Bassarona.getBranch(), ButterflyBranchDefinition.Parantica.getBranch(), ButterflyBranchDefinition.Heliconius.getBranch(), ButterflyBranchDefinition.Siproeta.getBranch(), ButterflyBranchDefinition.Cethosia.getBranch(), ButterflyBranchDefinition.Speyeria.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "lycaenidae", "Lycaenidae"), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "papilionidae", "Papilionidae", ButterflyBranchDefinition.Papilio.getBranch(), ButterflyBranchDefinition.Protographium.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "notchidae", "Notchidae"), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "bombycidae", "Bombycidae", ButterflyBranchDefinition.Bombyx.getBranch())));
    }
}
