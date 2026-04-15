// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.genetics.IFlowerColor;
import forestry.api.core.EnumTemperature;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.core.Binnie;
import binnie.botany.api.gardening.EnumAcidity;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.EnumTolerance;
import binnie.botany.api.genetics.IFlowerType;
import forestry.api.genetics.IAlleleInteger;
import binnie.botany.core.BotanyCore;
import javax.annotation.Nullable;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.genetics.ISpeciesRoot;
import binnie.botany.api.BotanyAPI;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IChromosome;
import net.minecraft.nbt.NBTTagCompound;
import binnie.botany.api.genetics.IFlowerGenome;
import forestry.core.genetics.Genome;

public class FlowerGenome extends Genome implements IFlowerGenome
{
    public FlowerGenome(final NBTTagCompound nbttagcompound) {
        super(nbttagcompound);
    }
    
    public FlowerGenome(final IChromosome[] chromosomes) {
        super(chromosomes);
    }
    
    @Nullable
    public static IAlleleFlowerSpecies getSpecies(final ItemStack itemStack) {
        if (!BotanyAPI.flowerRoot.isMember(itemStack)) {
            return null;
        }
        final IAlleleSpecies species = getSpeciesDirectly((ISpeciesRoot)BotanyAPI.flowerRoot, itemStack);
        if (species instanceof IAlleleFlowerSpecies) {
            return (IAlleleFlowerSpecies)species;
        }
        return (IAlleleFlowerSpecies)getActiveAllele(itemStack, (IChromosomeType)EnumFlowerChromosome.SPECIES, (ISpeciesRoot)BotanyAPI.flowerRoot);
    }
    
    public IAlleleFlowerSpecies getPrimary() {
        return (IAlleleFlowerSpecies)this.getChromosomes()[EnumFlowerChromosome.SPECIES.ordinal()].getPrimaryAllele();
    }
    
    public IAlleleFlowerSpecies getSecondary() {
        return (IAlleleFlowerSpecies)this.getChromosomes()[EnumFlowerChromosome.SPECIES.ordinal()].getSecondaryAllele();
    }
    
    public ISpeciesRoot getSpeciesRoot() {
        return (ISpeciesRoot)BotanyCore.getFlowerRoot();
    }
    
    public AlleleFlowerColor getPrimaryColor() {
        return (AlleleFlowerColor)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.PRIMARY);
    }
    
    public AlleleFlowerColor getSecondaryColor() {
        return (AlleleFlowerColor)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.SECONDARY);
    }
    
    public AlleleFlowerColor getStemColor() {
        return (AlleleFlowerColor)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.STEM);
    }
    
    public int getFertility() {
        return ((IAlleleInteger)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.FERTILITY)).getValue();
    }
    
    public int getLifespan() {
        return ((IAlleleInteger)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.LIFESPAN)).getValue() / 5;
    }
    
    public IFlowerType getType() {
        return this.getPrimary().getType();
    }
    
    public EnumTolerance getToleranceTemperature() {
        return ((IAlleleTolerance)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.TEMPERATURE_TOLERANCE)).getValue();
    }
    
    public EnumTolerance getToleranceMoisture() {
        return ((IAlleleTolerance)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.HUMIDITY_TOLERANCE)).getValue();
    }
    
    public EnumTolerance getTolerancePH() {
        return ((IAlleleTolerance)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.PH_TOLERANCE)).getValue();
    }
    
    public float getAgeChance() {
        return 1.0f * (float)Math.sqrt(2.0f / this.getLifespan());
    }
    
    public float getSappiness() {
        return ((IAlleleFloat)this.getActiveAllele((IChromosomeType)EnumFlowerChromosome.SAPPINESS)).getValue();
    }
    
    public boolean canTolerate(final EnumAcidity acidity) {
        final int pH = acidity.ordinal();
        final int[] pHTol = Binnie.GENETICS.getTolerance(this.getTolerancePH());
        final int fPH = this.getPrimary().getPH().ordinal();
        return pH >= fPH + pHTol[0] && pH <= fPH + pHTol[1];
    }
    
    public boolean canTolerate(final EnumMoisture moist) {
        final int moisture = moist.ordinal();
        final int[] moistTol = Binnie.GENETICS.getTolerance(this.getToleranceMoisture());
        final int fMoisture = this.getPrimary().getMoisture().ordinal();
        return moisture >= fMoisture + moistTol[0] && moisture <= fMoisture + moistTol[1];
    }
    
    public boolean canTolerate(final EnumTemperature temperature) {
        final int temp = temperature.ordinal();
        final int[] tempTol = Binnie.GENETICS.getTolerance(this.getToleranceTemperature());
        final int fTemp = this.getPrimary().getTemperature().ordinal();
        return temp >= fTemp + tempTol[0] && temp <= fTemp + tempTol[1];
    }
}
