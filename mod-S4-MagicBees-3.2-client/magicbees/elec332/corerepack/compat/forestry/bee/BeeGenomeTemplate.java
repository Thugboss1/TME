// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.elec332.corerepack.compat.forestry.bee;

import forestry.api.genetics.IAlleleSpecies;
import java.util.Arrays;
import magicbees.elec332.corerepack.compat.forestry.ForestryAlleles;
import javax.annotation.Nonnull;
import forestry.api.genetics.IAlleleEffect;
import forestry.api.genetics.IAlleleArea;
import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IAlleleFloat;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import magicbees.elec332.corerepack.compat.forestry.IGenomeTemplate;

public class BeeGenomeTemplate implements IGenomeTemplate<IAlleleBeeSpecies>
{
    private IAllele[] alleles;
    private static IAllele[] defaultTemplate;
    
    public BeeGenomeTemplate() {
        this.alleles = getDefaultTemplate();
    }
    
    @Override
    public BeeGenomeTemplate setSpecies(final IAlleleBeeSpecies species) {
        this.setAllele(EnumBeeChromosome.SPECIES, (IAllele)species);
        return this;
    }
    
    public BeeGenomeTemplate setSpeed(final IAlleleFloat speed) {
        this.setAllele(EnumBeeChromosome.SPEED, (IAllele)speed);
        return this;
    }
    
    public BeeGenomeTemplate setLifeSpan(final IAlleleInteger lifeSpan) {
        this.setAllele(EnumBeeChromosome.LIFESPAN, (IAllele)lifeSpan);
        return this;
    }
    
    public BeeGenomeTemplate setFertility(final IAlleleInteger fertility) {
        this.setAllele(EnumBeeChromosome.FERTILITY, (IAllele)fertility);
        return this;
    }
    
    public BeeGenomeTemplate setTemperatureTolerance(final IAlleleTolerance temperatureTolerance) {
        this.setAllele(EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IAllele)temperatureTolerance);
        return this;
    }
    
    public BeeGenomeTemplate setNeverSleeps(final IAlleleBoolean neverSleeps) {
        this.setAllele(EnumBeeChromosome.NEVER_SLEEPS, (IAllele)neverSleeps);
        return this;
    }
    
    public BeeGenomeTemplate setHumidityTolerance(final IAlleleTolerance humidityTolerance) {
        this.setAllele(EnumBeeChromosome.HUMIDITY_TOLERANCE, (IAllele)humidityTolerance);
        return this;
    }
    
    public BeeGenomeTemplate setToleratesRain(final IAlleleBoolean toleratesRain) {
        this.setAllele(EnumBeeChromosome.TOLERATES_RAIN, (IAllele)toleratesRain);
        return this;
    }
    
    public BeeGenomeTemplate setCaveDwelling(final IAlleleBoolean caveDwelling) {
        this.setAllele(EnumBeeChromosome.CAVE_DWELLING, (IAllele)caveDwelling);
        return this;
    }
    
    public BeeGenomeTemplate setFlowerProvider(final IAlleleFlowers flowerProvider) {
        this.setAllele(EnumBeeChromosome.FLOWER_PROVIDER, (IAllele)flowerProvider);
        return this;
    }
    
    public BeeGenomeTemplate setFloweringSpeed(final IAlleleInteger floweringSpeed) {
        this.setAllele(EnumBeeChromosome.FLOWERING, (IAllele)floweringSpeed);
        return this;
    }
    
    public BeeGenomeTemplate setTerritory(final IAlleleArea territory) {
        this.setAllele(EnumBeeChromosome.TERRITORY, (IAllele)territory);
        return this;
    }
    
    public BeeGenomeTemplate setEffect(final IAlleleEffect effect) {
        this.setAllele(EnumBeeChromosome.EFFECT, (IAllele)effect);
        return this;
    }
    
    @Nonnull
    @Override
    public BeeGenomeTemplate copy() {
        final BeeGenomeTemplate ret = new BeeGenomeTemplate();
        System.arraycopy(this.alleles, 0, ret.alleles, 0, this.alleles.length);
        return ret;
    }
    
    @Nonnull
    @Override
    public IAllele[] getAlleles() {
        return this.alleles;
    }
    
    @Override
    public IAlleleBeeSpecies getSpecies(final IAllele[] alleles) {
        return (IAlleleBeeSpecies)alleles[EnumBeeChromosome.SPECIES.ordinal()];
    }
    
    private void setAllele(final EnumBeeChromosome chromosome, final IAllele allele) {
        this.alleles[chromosome.ordinal()] = allele;
    }
    
    private static IAllele[] getDefaultTemplate() {
        if (BeeGenomeTemplate.defaultTemplate == null) {
            (BeeGenomeTemplate.defaultTemplate = new IAllele[EnumBeeChromosome.values().length])[EnumBeeChromosome.SPEED.ordinal()] = (IAllele)ForestryAlleles.SPEED_SLOWEST;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.LIFESPAN.ordinal()] = (IAllele)ForestryAlleles.LIFESPAN_SHORTER;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.FERTILITY.ordinal()] = (IAllele)ForestryAlleles.FERTILITY_NORMAL;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.TEMPERATURE_TOLERANCE.ordinal()] = (IAllele)ForestryAlleles.TOLERANCE_NONE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.NEVER_SLEEPS.ordinal()] = (IAllele)ForestryAlleles.FALSE_RECESSIVE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.HUMIDITY_TOLERANCE.ordinal()] = (IAllele)ForestryAlleles.TOLERANCE_NONE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.TOLERATES_RAIN.ordinal()] = (IAllele)ForestryAlleles.FALSE_RECESSIVE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.CAVE_DWELLING.ordinal()] = (IAllele)ForestryAlleles.FALSE_RECESSIVE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.FLOWER_PROVIDER.ordinal()] = (IAllele)ForestryAlleles.FLOWERS_VANILLA;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.FLOWERING.ordinal()] = (IAllele)ForestryAlleles.FLOWERING_SLOWEST;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.TERRITORY.ordinal()] = (IAllele)ForestryAlleles.TERRITORY_AVERAGE;
            BeeGenomeTemplate.defaultTemplate[EnumBeeChromosome.EFFECT.ordinal()] = (IAllele)ForestryAlleles.EFFECT_NONE;
        }
        return Arrays.copyOf(BeeGenomeTemplate.defaultTemplate, BeeGenomeTemplate.defaultTemplate.length);
    }
}
