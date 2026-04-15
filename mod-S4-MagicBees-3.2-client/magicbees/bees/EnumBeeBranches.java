// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees;

import net.minecraftforge.fml.common.Loader;
import magicbees.util.Config;
import forestry.api.genetics.IAlleleEffect;
import magicbees.elec332.corerepack.compat.forestry.bee.ForestryBeeEffects;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import forestry.api.genetics.IAlleleFlowers;
import magicbees.init.AlleleRegister;
import magicbees.elec332.corerepack.compat.forestry.ForestryAlleles;
import magicbees.elec332.corerepack.compat.forestry.IGenomeTemplate;
import forestry.api.genetics.AlleleManager;
import java.awt.Color;
import javax.annotation.Nonnull;
import magicbees.util.Utils;
import forestry.api.genetics.IAlleleSpeciesBuilder;
import magicbees.elec332.corerepack.compat.forestry.bee.BeeGenomeTemplate;
import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.IClassification;
import magicbees.util.IMagicBeesBranch;

public enum EnumBeeBranches implements IMagicBeesBranch
{
    VEILED("Velatapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
        }
        
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
        }
    }, 
    ARCANE("Arcanapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            genomeTemplate.setFloweringSpeed(ForestryAlleles.FLOWERING_SLOW);
            genomeTemplate.setFertility(ForestryAlleles.FERTILITY_HIGH);
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(16751968);
        }
    }, 
    SUPERNATURAL("Occultapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_NORMAL);
            genomeTemplate.setFloweringSpeed(ForestryAlleles.FLOWERING_SLOWEST);
        }
        
        @Override
        public Color getSecondaryColor() {
            return EnumBeeBranches$3.ARCANE.getSecondaryColor();
        }
    }, 
    SCHOLARLY("Doctapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_SLOW);
            genomeTemplate.setLifeSpan(ForestryAlleles.LIFESPAN_ELONGATED);
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_UP_2);
            genomeTemplate.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setFlowerProvider((IAlleleFlowers)AlleleRegister.flowersBookshelf);
        }
        
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
            super.setIndividualProperties(speciesBuilder);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
        }
    }, 
    SKULKING("Malevolenapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_FAST);
            genomeTemplate.setFloweringSpeed(ForestryAlleles.FLOWERING_FASTER);
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setFertility(ForestryAlleles.FERTILITY_NORMAL);
        }
        
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(14766646);
        }
    }, 
    MAGICAL("Magicapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_NORMAL);
            genomeTemplate.setLifeSpan(ForestryAlleles.LIFESPAN_NORMAL);
        }
    }, 
    TIME("Tempestivapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            genomeTemplate.setFertility(ForestryAlleles.FERTILITY_NORMAL);
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_NORMAL);
            genomeTemplate.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        }
    }, 
    SOUL("Animapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            genomeTemplate.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
        }
    }, 
    ABOMINABLE("Detestabilapis") {
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
            super.setIndividualProperties(speciesBuilder);
            speciesBuilder.setTemperature(EnumTemperature.HELLISH);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            genomeTemplate.setFlowerProvider(ForestryAlleles.FLOWERS_NETHER);
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setEffect((IAlleleEffect)ForestryBeeEffects.effectAggressive);
            genomeTemplate.setLifeSpan(ForestryAlleles.LIFESPAN_SHORT);
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(9834240);
        }
    }, 
    EXTRINSIC("Extrarapis") {
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
            super.setIndividualProperties(speciesBuilder);
            speciesBuilder.setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_UP_2);
            genomeTemplate.setEffect((IAlleleEffect)ForestryBeeEffects.effectAggressive);
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setFlowerProvider(ForestryAlleles.FLOWERS_END);
            genomeTemplate.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(16160511);
        }
    }, 
    METALLIC("Metalliapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_SLOWEST);
            genomeTemplate.setFertility(ForestryAlleles.FERTILITY_LOW);
            genomeTemplate.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            genomeTemplate.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        }
        
        @Override
        public boolean enabled() {
            return Config.Bees.enableGemBees;
        }
    }, 
    GEM("Lapidapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            EnumBeeBranches$12.METALLIC.setBranchProperties(genomeTemplate);
        }
        
        @Override
        public boolean enabled() {
            return Config.Bees.enableGemBees;
        }
    }, 
    TRANSMUTING("Transmutapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTEST);
            genomeTemplate.setHumidityTolerance(ForestryAlleles.TOLERANCE_UP_1);
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
        }
    }, 
    THAUMIC("Thaumiapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setFertility(ForestryAlleles.FERTILITY_LOW);
            genomeTemplate.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowersThaumcraft);
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(10066329);
        }
        
        @Override
        public boolean enabled() {
            return Loader.isModLoaded("thaumcraft");
        }
    }, 
    FLESHY("Carnosapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            EnumBeeBranches$15.SKULKING.setBranchProperties(genomeTemplate);
        }
    }, 
    ALCHEMICAL("Alchimiapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            throw new IllegalStateException();
        }
    }, 
    ESSENTIAL("Essentiapis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            throw new IllegalStateException();
        }
    }, 
    THERMAL("Thermametallic") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTE(template);
        }
        
        @Override
        public boolean enabled() {
            return Loader.isModLoaded("thermalfoundation");
        }
    }, 
    ADORABLE("Amabilis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            throw new IllegalStateException();
        }
    }, 
    BLOODY("Sanguis") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            throw new IllegalStateException();
        }
    }, 
    BOTANICAL("Botanica") {
        @Override
        public void setBranchProperties(final BeeGenomeTemplate genomeTemplate) {
            genomeTemplate.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            genomeTemplate.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            genomeTemplate.setSpeed(ForestryAlleles.SPEED_SLOWER);
        }
        
        @Override
        public Color getSecondaryColor() {
            return new Color(16757435);
        }
        
        @Override
        public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
        }
        
        @Override
        public boolean enabled() {
            return Loader.isModLoaded("botania");
        }
    };
    
    private final IClassification classification;
    
    private EnumBeeBranches(final String scientificName) {
        this.classification = BeeManager.beeFactory.createBranch("magicbees.branch." + this.name().toLowerCase(), scientificName);
    }
    
    @Override
    public abstract void setBranchProperties(final BeeGenomeTemplate p0);
    
    @Override
    public void setIndividualProperties(final IAlleleSpeciesBuilder speciesBuilder) {
        Utils.setSecret(speciesBuilder);
    }
    
    @Nonnull
    @Override
    public IClassification getClassification() {
        return this.classification;
    }
    
    @Override
    public boolean enabled() {
        return true;
    }
    
    @Override
    public Color getSecondaryColor() {
        return new Color(16743462);
    }
    
    public static void registerClassifications() {
        final IClassification bees = AlleleManager.alleleRegistry.getClassification("family.apidae");
        for (final EnumBeeBranches classification : values()) {
            bees.addMemberGroup(classification.getClassification());
        }
    }
}
