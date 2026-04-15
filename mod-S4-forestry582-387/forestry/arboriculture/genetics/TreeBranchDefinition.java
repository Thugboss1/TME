// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IAlleleRegistry;
import forestry.api.genetics.AlleleManager;
import java.util.Arrays;
import forestry.arboriculture.genetics.alleles.AlleleLeafEffects;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.arboriculture.EnumTreeChromosome;
import org.apache.commons.lang3.text.WordUtils;
import java.util.Locale;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IClassification;
import forestry.core.genetics.IBranchDefinition;

public enum TreeBranchDefinition implements IBranchDefinition
{
    ACACIA, 
    ACER, 
    ADANSONIA, 
    ASTRONIUM, 
    BETULA, 
    CASTANEA, 
    CEIBA, 
    CHLOROCARDIUM, 
    CITRUS, 
    DALBERGIA, 
    EBONY("Diospyros"), 
    JUGLANS, 
    LARIX, 
    MAHOGANY("Shorea"), 
    MILLETTIA, 
    OCHROMA, 
    PHOENIX, 
    PICEA, 
    PINUS, 
    POPULUS, 
    PRUNUS, 
    PTEROCARPUS, 
    QUERCUS, 
    SALIX, 
    SEQUOIA, 
    SEQUOIADENDRON, 
    TABEBUIA, 
    TALIPARITI, 
    TECTONA, 
    TILIA, 
    CARICA, 
    TROPICAL("");
    
    private final IClassification branch;
    @Nullable
    private static IAllele[] defaultTemplate;
    
    private TreeBranchDefinition() {
        final String name = this.name().toLowerCase(Locale.ENGLISH);
        final String scientific = WordUtils.capitalize(name);
        this.branch = new BranchTrees(name, scientific);
    }
    
    private TreeBranchDefinition(final String scientific) {
        final String name = this.name().toLowerCase(Locale.ENGLISH);
        this.branch = new BranchTrees(name, scientific);
    }
    
    @Override
    public IAllele[] getTemplate() {
        if (TreeBranchDefinition.defaultTemplate == null) {
            TreeBranchDefinition.defaultTemplate = new IAllele[EnumTreeChromosome.values().length];
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.FRUITS, AlleleFruits.fruitNone);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALL);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOWER);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.YIELD, EnumAllele.Yield.LOWEST);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWEST);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.EFFECT, AlleleLeafEffects.leavesNone);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.AVERAGE);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.GIRTH, 1);
            AlleleHelper.getInstance().set(TreeBranchDefinition.defaultTemplate, EnumTreeChromosome.FIREPROOF, EnumAllele.Fireproof.FALSE);
        }
        return Arrays.copyOf(TreeBranchDefinition.defaultTemplate, TreeBranchDefinition.defaultTemplate.length);
    }
    
    @Override
    public IClassification getBranch() {
        return this.branch;
    }
    
    public static void registerAlleles() {
        final IAlleleRegistry alleleRegistry = AlleleManager.alleleRegistry;
        final IClassification plantae = alleleRegistry.getClassification("kingdom.plantae");
        plantae.addMemberGroup(alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.DIVISION, "angiosperms", "Angiosperms", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "asterids", "Asterids", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "ericales", "Ericales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "ebenaceae", "Ebenaceae", TreeBranchDefinition.EBONY.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "fabaceae", "Fabaceae", TreeBranchDefinition.ACACIA.getBranch(), TreeBranchDefinition.DALBERGIA.getBranch(), TreeBranchDefinition.MILLETTIA.getBranch(), TreeBranchDefinition.PTEROCARPUS.getBranch())), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "lamiales", "Lamiales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "bignoniaceae", "Bignoniaceae", TreeBranchDefinition.TABEBUIA.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "lamiaceae", "Lamiaceae", TreeBranchDefinition.TECTONA.getBranch()))), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "commelinids", "Commelinids", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "arecales", "Arecales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "arecaceae", "Arecaceae", TreeBranchDefinition.PHOENIX.getBranch()))), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "rosids", "Rosids", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "brassicales", "Brassicales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "caricaceae", "Caricaceae")), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "fabales", "Fabales"), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "fagales", "Fagales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "betulaceae", "Betulaceae", TreeBranchDefinition.BETULA.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "fagaceae", "Fagaceae", TreeBranchDefinition.CASTANEA.getBranch(), TreeBranchDefinition.QUERCUS.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "juglandaceae", "Juglandaceae", TreeBranchDefinition.JUGLANS.getBranch())), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "rosales", "Rosales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "rosaceae", "Rosaceae", TreeBranchDefinition.PRUNUS.getBranch())), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "malvales", "Malvales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "dipterocarpaceae", "Dipterocarpaceae", TreeBranchDefinition.MAHOGANY.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "malvaceae", "Malvaceae", TreeBranchDefinition.ADANSONIA.getBranch(), TreeBranchDefinition.CEIBA.getBranch(), TreeBranchDefinition.OCHROMA.getBranch(), TreeBranchDefinition.TALIPARITI.getBranch(), TreeBranchDefinition.TILIA.getBranch())), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "laurales", "Laurales"), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "malpighiales", "Malpighiales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "salicaceae", "Salicaceae", TreeBranchDefinition.CHLOROCARDIUM.getBranch(), TreeBranchDefinition.POPULUS.getBranch(), TreeBranchDefinition.SALIX.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "lauraceae", "Lauraceae")), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "sapindales", "Sapindales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "rutaceae", "Rutaceae", TreeBranchDefinition.CITRUS.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "sapindaceae", "Sapindaceae", TreeBranchDefinition.ACER.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "anacardiaceae", "Anacardiaceae", TreeBranchDefinition.ASTRONIUM.getBranch())))));
        plantae.addMemberGroup(alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.DIVISION, "pinophyta", "Pinophyta", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "pinopsida", "Pinopsida", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "pinales", "Pinales", alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "pinaceae", "Pinaceae", TreeBranchDefinition.PICEA.getBranch(), TreeBranchDefinition.PINUS.getBranch(), TreeBranchDefinition.LARIX.getBranch()), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "cupressaceae", "Cupressaceae", TreeBranchDefinition.SEQUOIA.getBranch(), TreeBranchDefinition.SEQUOIADENDRON.getBranch()))), alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.CLASS, "magnoliopsida", "Magnoliopsida")));
        plantae.addMemberGroup(alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.DIVISION, "magnoliophyta", "Magnoliophyta"));
    }
}
