// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics;

import binnie.core.resource.IBinnieTexture;
import binnie.core.gui.resource.textures.StandardTexture;
import binnie.core.texture.BinnieCoreTexture;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import java.util.HashMap;
import binnie.core.api.gui.IPoint;
import java.util.Map;
import binnie.core.api.genetics.IFieldKitPlugin;
import binnie.core.genetics.Tolerance;
import binnie.core.genetics.ForestryAllele;
import java.util.TreeSet;
import forestry.api.apiculture.EnumBeeType;
import javax.annotation.Nullable;
import forestry.api.genetics.ISpeciesType;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.IApiaristTracker;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.apiculture.BeeManager;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.core.genetics.VirtualBeeHousing;
import forestry.api.apiculture.IBeeMutation;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import binnie.core.Binnie;
import binnie.core.genetics.BreedingSystem;

public class BeeBreedingSystem extends BreedingSystem
{
    public BeeBreedingSystem() {
        this.iconUndiscovered = Binnie.RESOURCE.getUndiscoveredBeeSprite();
        this.iconDiscovered = Binnie.RESOURCE.getDiscoveredBeeSprite();
    }
    
    @Override
    public float getChance(final IMutation mutation, final EntityPlayer player, final IAlleleSpecies firstSpecies, final IAlleleSpecies secondSpecies) {
        return ((IBeeMutation)mutation).getChance((IBeeHousing)new VirtualBeeHousing(player), (IAlleleBeeSpecies)firstSpecies, (IAlleleBeeSpecies)secondSpecies, (IBeeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate(firstSpecies)), (IBeeGenome)this.getSpeciesRoot().templateAsGenome(this.getSpeciesRoot().getTemplate(secondSpecies)));
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return (ISpeciesRoot)BeeManager.beeRoot;
    }
    
    @Override
    public int getColour() {
        return 16767232;
    }
    
    @Override
    public Class<? extends IBreedingTracker> getTrackerClass() {
        return (Class<? extends IBreedingTracker>)IApiaristTracker.class;
    }
    
    @Override
    public String getAlleleName(final IChromosomeType chromosome, final IAllele allele) {
        if (chromosome == EnumBeeChromosome.FERTILITY) {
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
        return this.isDNAManipulable(type);
    }
    
    @Override
    public boolean isDNAManipulable(@Nullable final ISpeciesType type) {
        return type == EnumBeeType.LARVAE;
    }
    
    @Override
    public ISpeciesType[] getActiveTypes() {
        return new ISpeciesType[] { (ISpeciesType)EnumBeeType.DRONE, (ISpeciesType)EnumBeeType.PRINCESS, (ISpeciesType)EnumBeeType.QUEEN, (ISpeciesType)EnumBeeType.LARVAE };
    }
    
    @Override
    public void addExtraAlleles(final IChromosomeType chromosome, final TreeSet<IAllele> alleles) {
        switch ((EnumBeeChromosome)chromosome) {
            case FERTILITY: {
                for (final ForestryAllele.Fertility a : ForestryAllele.Fertility.values()) {
                    alleles.add(a.getAllele());
                }
                break;
            }
            case FLOWERING: {
                for (final ForestryAllele.Flowering a2 : ForestryAllele.Flowering.values()) {
                    alleles.add(a2.getAllele());
                }
                break;
            }
            case HUMIDITY_TOLERANCE:
            case TEMPERATURE_TOLERANCE: {
                for (final Tolerance a3 : Tolerance.values()) {
                    alleles.add(a3.getAllele());
                }
                break;
            }
            case LIFESPAN: {
                for (final ForestryAllele.Lifespan a4 : ForestryAllele.Lifespan.values()) {
                    alleles.add(a4.getAllele());
                }
                break;
            }
            case SPEED: {
                for (final ForestryAllele.Speed a5 : ForestryAllele.Speed.values()) {
                    alleles.add(a5.getAllele());
                }
                break;
            }
            case TERRITORY: {
                for (final ForestryAllele.Territory a6 : ForestryAllele.Territory.values()) {
                    alleles.add(a6.getAllele());
                }
                break;
            }
            case NEVER_SLEEPS:
            case CAVE_DWELLING:
            case TOLERATES_RAIN: {
                for (final ForestryAllele.Bool a7 : ForestryAllele.Bool.values()) {
                    alleles.add(a7.getAllele());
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
            positions.put((IChromosomeType)EnumBeeChromosome.SPECIES, new Point(28, 47));
            positions.put((IChromosomeType)EnumBeeChromosome.SPEED, new Point(28, 72));
            positions.put((IChromosomeType)EnumBeeChromosome.LIFESPAN, new Point(19, 20));
            positions.put((IChromosomeType)EnumBeeChromosome.FERTILITY, new Point(55, 65));
            positions.put((IChromosomeType)EnumBeeChromosome.TEMPERATURE_TOLERANCE, new Point(28, 1));
            positions.put((IChromosomeType)EnumBeeChromosome.NEVER_SLEEPS, new Point(61, 37));
            positions.put((IChromosomeType)EnumBeeChromosome.HUMIDITY_TOLERANCE, new Point(81, 76));
            positions.put((IChromosomeType)EnumBeeChromosome.TOLERATES_RAIN, new Point(44, 21));
            positions.put((IChromosomeType)EnumBeeChromosome.CAVE_DWELLING, new Point(3, 37));
            positions.put((IChromosomeType)EnumBeeChromosome.FLOWER_PROVIDER, new Point(4, 65));
            positions.put((IChromosomeType)EnumBeeChromosome.FLOWERING, new Point(83, 27));
            positions.put((IChromosomeType)EnumBeeChromosome.TERRITORY, new Point(71, 10));
            positions.put((IChromosomeType)EnumBeeChromosome.EFFECT, new Point(84, 54));
            return positions;
        }
        
        @Override
        public ITexture getTypeTexture() {
            return new StandardTexture(0, 0, 96, 96, BinnieCoreTexture.GUI_BREEDING);
        }
    }
}
