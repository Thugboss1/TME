// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import java.util.HashMap;
import binnie.core.api.gui.IPoint;
import java.util.Map;
import binnie.core.api.genetics.IFieldKitPlugin;
import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.core.genetics.Tolerance;
import binnie.core.genetics.ForestryAllele;
import java.util.TreeSet;
import binnie.botany.core.BotanyCore;
import forestry.api.genetics.IIndividual;
import binnie.botany.api.genetics.EnumFlowerStage;
import forestry.api.genetics.ISpeciesType;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.IBotanistTracker;
import forestry.api.genetics.IBreedingTracker;
import binnie.botany.api.BotanyAPI;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import binnie.core.Binnie;
import binnie.core.genetics.BreedingSystem;

public class FlowerBreedingSystem extends BreedingSystem
{
    public FlowerBreedingSystem() {
        this.iconUndiscovered = Binnie.RESOURCE.getUndiscoveredBeeSprite();
        this.iconDiscovered = Binnie.RESOURCE.getDiscoveredBeeSprite();
    }
    
    @Override
    public float getChance(final IMutation mutation, final EntityPlayer player, final IAlleleSpecies firstSpecies, final IAlleleSpecies secondSpecies) {
        return mutation.getBaseChance();
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return (ISpeciesRoot)BotanyAPI.flowerRoot;
    }
    
    @Override
    public int getColour() {
        return 14563127;
    }
    
    @Override
    public Class<? extends IBreedingTracker> getTrackerClass() {
        return (Class<? extends IBreedingTracker>)IBotanistTracker.class;
    }
    
    @Override
    public String getAlleleName(final IChromosomeType chromosome, final IAllele allele) {
        if (chromosome == EnumFlowerChromosome.FERTILITY) {
            if (allele.getUID().contains("Low")) {
                return I18N.localise("binniecore.allele.fertility.low");
            }
            if (allele.getUID().contains("Normal")) {
                return I18N.localise("binniecore.allele.fertility.normal");
            }
            if (allele.getUID().contains("High")) {
                return I18N.localise("binniecore.allele.fertility.high");
            }
            if (allele.getUID().contains("Maximum")) {
                return I18N.localise("binniecore.allele.fertility.maximum");
            }
        }
        return super.getAlleleName(chromosome, allele);
    }
    
    @Override
    public boolean isDNAManipulable(final ItemStack member) {
        final ISpeciesType type = this.getSpeciesRoot().getType(member);
        return type != null && this.isDNAManipulable(type);
    }
    
    @Override
    public boolean isDNAManipulable(final ISpeciesType type) {
        return type == EnumFlowerStage.POLLEN;
    }
    
    @Override
    public IIndividual getConversion(final ItemStack stack) {
        return (IIndividual)BotanyCore.getFlowerRoot().getConversion(stack);
    }
    
    @Override
    public ISpeciesType[] getActiveTypes() {
        return new ISpeciesType[] { (ISpeciesType)EnumFlowerStage.FLOWER, (ISpeciesType)EnumFlowerStage.POLLEN, (ISpeciesType)EnumFlowerStage.SEED };
    }
    
    @Override
    public void addExtraAlleles(final IChromosomeType chromosome, final TreeSet<IAllele> alleles) {
        switch ((EnumFlowerChromosome)chromosome) {
            case FERTILITY: {
                for (final ForestryAllele.Fertility fertility : ForestryAllele.Fertility.values()) {
                    alleles.add(fertility.getAllele());
                }
                break;
            }
            case LIFESPAN: {
                for (final ForestryAllele.Lifespan lifespan : ForestryAllele.Lifespan.values()) {
                    alleles.add(lifespan.getAllele());
                }
                break;
            }
            case HUMIDITY_TOLERANCE:
            case PH_TOLERANCE:
            case TEMPERATURE_TOLERANCE: {
                for (final Tolerance tolerance : Tolerance.values()) {
                    alleles.add(tolerance.getAllele());
                }
                break;
            }
            case PRIMARY:
            case SECONDARY:
            case STEM: {
                for (final EnumFlowerColor color : EnumFlowerColor.values()) {
                    alleles.add((IAllele)color.getFlowerColorAllele());
                }
                break;
            }
            case SAPPINESS: {
                for (final ForestryAllele.Sappiness sappiness : ForestryAllele.Sappiness.values()) {
                    alleles.add(sappiness.getAllele());
                }
                break;
            }
            case TERRITORY: {
                for (final ForestryAllele.Territory territory : ForestryAllele.Territory.values()) {
                    alleles.add(territory.getAllele());
                }
                break;
            }
        }
    }
    
    @Override
    public IFieldKitPlugin getFieldKitPlugin() {
        return new FieldKitPlugin();
    }
    
    private static class FieldKitPlugin implements IFieldKitPlugin
    {
        @Override
        public Map<IChromosomeType, IPoint> getChromosomePickerPositions() {
            final Map<IChromosomeType, IPoint> positions = new HashMap<IChromosomeType, IPoint>();
            positions.put((IChromosomeType)EnumFlowerChromosome.SPECIES, new Point(35, 81));
            positions.put((IChromosomeType)EnumFlowerChromosome.PRIMARY, new Point(36, 28));
            positions.put((IChromosomeType)EnumFlowerChromosome.SECONDARY, new Point(27, 13));
            positions.put((IChromosomeType)EnumFlowerChromosome.FERTILITY, new Point(47, 15));
            positions.put((IChromosomeType)EnumFlowerChromosome.TERRITORY, new Point(54, 31));
            positions.put((IChromosomeType)EnumFlowerChromosome.EFFECT, new Point(15, 55));
            positions.put((IChromosomeType)EnumFlowerChromosome.LIFESPAN, new Point(23, 38));
            positions.put((IChromosomeType)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, new Point(17, 77));
            positions.put((IChromosomeType)EnumFlowerChromosome.HUMIDITY_TOLERANCE, new Point(52, 51));
            positions.put((IChromosomeType)EnumFlowerChromosome.PH_TOLERANCE, new Point(54, 80));
            positions.put((IChromosomeType)EnumFlowerChromosome.SAPPINESS, new Point(41, 42));
            positions.put((IChromosomeType)EnumFlowerChromosome.STEM, new Point(37, 63));
            return positions;
        }
        
        @Override
        public ITexture getTypeTexture() {
            return new StandardTexture(0, 96, 96, 96, BinnieCoreTexture.GUI_BREEDING);
        }
    }
}
