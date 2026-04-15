// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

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
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.genetics.ISpeciesType;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import binnie.core.ModId;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.ILepidopteristTracker;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IMutation;
import binnie.core.AbstractMod;
import binnie.extratrees.ExtraTrees;
import binnie.core.Binnie;
import binnie.core.genetics.BreedingSystem;

public class MothBreedingSystem extends BreedingSystem
{
    public MothBreedingSystem() {
        this.iconUndiscovered = Binnie.RESOURCE.getItemSprite(ExtraTrees.instance, "icon/undiscovered_moth");
        this.iconDiscovered = Binnie.RESOURCE.getItemSprite(ExtraTrees.instance, "icon/discovered_moth");
    }
    
    @Override
    public float getChance(final IMutation mutation, final EntityPlayer player, final IAlleleSpecies firstSpecies, final IAlleleSpecies secondSpecies) {
        return 0.0f;
    }
    
    @Override
    public ISpeciesRoot getSpeciesRoot() {
        return (ISpeciesRoot)ButterflyManager.butterflyRoot;
    }
    
    @Override
    public int getColour() {
        return 62194;
    }
    
    @Override
    public Class<? extends IBreedingTracker> getTrackerClass() {
        return (Class<? extends IBreedingTracker>)ILepidopteristTracker.class;
    }
    
    @Override
    public String getAlleleName(final IChromosomeType chromosome, final IAllele allele) {
        if (chromosome == EnumButterflyChromosome.METABOLISM) {
            final int metabolism = ((IAlleleInteger)allele).getValue();
            if (metabolism >= 19) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.highest", new Object[0]);
            }
            if (metabolism >= 16) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.higher", new Object[0]);
            }
            if (metabolism >= 13) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.high", new Object[0]);
            }
            if (metabolism >= 10) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.normal", new Object[0]);
            }
            if (metabolism >= 7) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.slow", new Object[0]);
            }
            if (metabolism >= 4) {
                return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.slower", new Object[0]);
            }
            return I18N.localise(ModId.EXTRA_TREES, "allele.metabolism.slowest", new Object[0]);
        }
        else {
            if (chromosome == EnumButterflyChromosome.FERTILITY) {
                final int metabolism = ((IAlleleInteger)allele).getValue();
                return metabolism + "x";
            }
            return super.getAlleleName(chromosome, allele);
        }
    }
    
    @Override
    public boolean isDNAManipulable(final ItemStack member) {
        final ISpeciesType type = this.getSpeciesRoot().getType(member);
        return type != null && this.isDNAManipulable(type);
    }
    
    @Override
    public boolean isDNAManipulable(final ISpeciesType type) {
        return type == EnumFlutterType.SERUM;
    }
    
    @Override
    public ISpeciesType[] getActiveTypes() {
        return new ISpeciesType[] { (ISpeciesType)EnumFlutterType.BUTTERFLY, (ISpeciesType)EnumFlutterType.CATERPILLAR, (ISpeciesType)EnumFlutterType.SERUM };
    }
    
    @Override
    public void addExtraAlleles(final IChromosomeType chromosome, final TreeSet<IAllele> alleles) {
        switch ((EnumButterflyChromosome)chromosome) {
            case FERTILITY:
            case METABOLISM: {
                for (final ForestryAllele.Int a : ForestryAllele.Int.values()) {
                    alleles.add(a.getAllele());
                }
                break;
            }
            case LIFESPAN: {
                for (final ForestryAllele.Lifespan a2 : ForestryAllele.Lifespan.values()) {
                    alleles.add(a2.getAllele());
                }
                break;
            }
            case TOLERANT_FLYER:
            case FIRE_RESIST:
            case NOCTURNAL: {
                for (final ForestryAllele.Bool a3 : ForestryAllele.Bool.values()) {
                    alleles.add(a3.getAllele());
                }
                break;
            }
            case SIZE: {
                for (final ForestryAllele.Size a4 : ForestryAllele.Size.values()) {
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
            case HUMIDITY_TOLERANCE:
            case TEMPERATURE_TOLERANCE: {
                for (final Tolerance tolerance : Tolerance.values()) {
                    alleles.add(tolerance.getAllele());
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
            positions.put((IChromosomeType)EnumButterflyChromosome.SPECIES, new Point(40, 40));
            positions.put((IChromosomeType)EnumButterflyChromosome.SIZE, new Point(63, 32));
            positions.put((IChromosomeType)EnumButterflyChromosome.SPEED, new Point(32, 63));
            positions.put((IChromosomeType)EnumButterflyChromosome.LIFESPAN, new Point(11, 27));
            positions.put((IChromosomeType)EnumButterflyChromosome.METABOLISM, new Point(16, 12));
            positions.put((IChromosomeType)EnumButterflyChromosome.FERTILITY, new Point(17, 63));
            positions.put((IChromosomeType)EnumButterflyChromosome.TEMPERATURE_TOLERANCE, new Point(34, 12));
            positions.put((IChromosomeType)EnumButterflyChromosome.HUMIDITY_TOLERANCE, new Point(22, 46));
            positions.put((IChromosomeType)EnumButterflyChromosome.NOCTURNAL, new Point(53, 26));
            positions.put((IChromosomeType)EnumButterflyChromosome.TOLERANT_FLYER, new Point(71, 53));
            positions.put((IChromosomeType)EnumButterflyChromosome.FIRE_RESIST, new Point(78, 12));
            positions.put((IChromosomeType)EnumButterflyChromosome.FLOWER_PROVIDER, new Point(55, 55));
            positions.put((IChromosomeType)EnumButterflyChromosome.EFFECT, new Point(27, 31));
            positions.put((IChromosomeType)EnumButterflyChromosome.COCOON, new Point(87, 45));
            return positions;
        }
        
        @Override
        public ITexture getTypeTexture() {
            return new StandardTexture(96, 96, 96, 96, BinnieCoreTexture.GUI_BREEDING);
        }
    }
}
