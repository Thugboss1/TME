// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.apiculture.IJubilanceProvider;
import forestry.core.ModuleCore;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Items;
import forestry.apiculture.items.EnumPollenCluster;
import forestry.apiculture.genetics.alleles.AlleleEffects;
import java.util.Iterator;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.apiculture.ModuleApiculture;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBee;
import java.util.Arrays;
import forestry.api.apiculture.IBeeMutationBuilder;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.core.genetics.alleles.AlleleHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import net.minecraftforge.common.MinecraftForge;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import forestry.api.apiculture.BeeManager;
import org.apache.commons.lang3.text.WordUtils;
import java.util.Locale;
import java.awt.Color;
import forestry.api.apiculture.IBeeGenome;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.EnumSet;

public enum BeeDefinition implements IBeeDefinition
{
    FOREST(BeeBranchDefinition.HONEY, "nigrocincta", true, new Color(1691884), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1), 0.3f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FERTILITY, EnumAllele.Fertility.HIGH);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    MEADOWS(BeeBranchDefinition.HONEY, "florea", true, new Color(15667998), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1), 0.3f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.SLOWER);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    COMMON(BeeBranchDefinition.HONEY, "cerana", true, new Color(11711154), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1), 0.35f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
        }
        
        @Override
        protected void registerMutations() {
            for (final BeeDefinition hiveBee0 : BeeDefinition.overworldHiveBees) {
                for (final BeeDefinition hiveBee2 : BeeDefinition.overworldHiveBees) {
                    if (hiveBee0.ordinal() < hiveBee2.ordinal()) {
                        this.registerMutation(hiveBee0, hiveBee2, 15);
                    }
                }
            }
        }
    }, 
    CULTIVATED(BeeBranchDefinition.HONEY, "mellifera", true, new Color(5715180), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1), 0.4f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.FAST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORTEST);
        }
        
        @Override
        protected void registerMutations() {
            for (final BeeDefinition hiveBee : BeeDefinition.overworldHiveBees) {
                this.registerMutation(BeeDefinition$4.COMMON, hiveBee, 12);
            }
        }
    }, 
    NOBLE(BeeBranchDefinition.NOBLE, "nobilis", false, new Color(15505945), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.DRIPPING, 1), 0.2f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.SLOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$5.COMMON, BeeDefinition$5.CULTIVATED, 10);
        }
    }, 
    MAJESTIC(BeeBranchDefinition.NOBLE, "regalis", true, new Color(8323072), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.DRIPPING, 1), 0.3f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FERTILITY, EnumAllele.Fertility.MAXIMUM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$6.NOBLE, BeeDefinition$6.CULTIVATED, 8);
        }
    }, 
    IMPERIAL(BeeBranchDefinition.NOBLE, "imperatorius", false, new Color(10739759), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.DRIPPING, 1), 0.2f).addProduct(ModuleApiculture.getItems().royalJelly.getItemStack(), 0.15f).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectBeatific);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$7.NOBLE, BeeDefinition$7.MAJESTIC, 8);
        }
    }, 
    DILIGENT(BeeBranchDefinition.INDUSTRIOUS, "sedulus", false, new Color(12720620), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.STRINGY, 1), 0.2f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.SLOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$8.COMMON, BeeDefinition$8.CULTIVATED, 10);
        }
    }, 
    UNWEARY(BeeBranchDefinition.INDUSTRIOUS, "assiduus", true, new Color(1698906), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.STRINGY, 1), 0.3f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORTENED);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$9.DILIGENT, BeeDefinition$9.CULTIVATED, 8);
        }
    }, 
    INDUSTRIOUS(BeeBranchDefinition.INDUSTRIOUS, "industria", false, new Color(16777215), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.STRINGY, 1), 0.2f).addProduct(ModuleApiculture.getItems().pollenCluster.get(EnumPollenCluster.NORMAL, 1), 0.15f).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.FAST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$10.DILIGENT, BeeDefinition$10.UNWEARY, 8);
        }
    }, 
    STEADFAST(BeeBranchDefinition.HEROIC, "legio", false, new Color(5057301), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.COCOA, 1), 0.2f).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.CAVE_DWELLING, true);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    VALIANT(BeeBranchDefinition.HEROIC, "centurio", true, new Color(6450141), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.COCOA, 1), 0.3f).addSpecialty(new ItemStack(Items.field_151102_aT), 0.15f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOW);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.CAVE_DWELLING, true);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    HEROIC(BeeBranchDefinition.HEROIC, "kraphti", false, new Color(11785700), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.COCOA, 1), 0.4f).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOW);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.CAVE_DWELLING, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectHeroic);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$13.STEADFAST, BeeDefinition$13.VALIANT, 6).restrictBiomeType(BiomeDictionary.Type.FOREST);
        }
    }, 
    SINISTER(BeeBranchDefinition.INFERNAL, "caecus", false, new Color(11785700), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SIMMERING, 1), 0.45f).setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectAggressive);
        }
        
        @Override
        protected void registerMutations() {
            for (final BeeDefinition parent2 : EnumSet.of(BeeDefinition$14.MODEST, BeeDefinition$14.TROPICAL)) {
                this.registerMutation(BeeDefinition$14.CULTIVATED, parent2, 60).restrictBiomeType(BiomeDictionary.Type.NETHER);
            }
        }
    }, 
    FIENDISH(BeeBranchDefinition.INFERNAL, "diabolus", true, new Color(14139109), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SIMMERING, 1), 0.55f).addProduct(ModuleCore.getItems().ash.getItemStack(), 0.15f).setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectAggressive);
        }
        
        @Override
        protected void registerMutations() {
            for (final BeeDefinition parent2 : EnumSet.of(BeeDefinition$15.CULTIVATED, BeeDefinition$15.MODEST, BeeDefinition$15.TROPICAL)) {
                this.registerMutation(BeeDefinition$15.SINISTER, parent2, 40).restrictBiomeType(BiomeDictionary.Type.NETHER);
            }
        }
    }, 
    DEMONIC(BeeBranchDefinition.INFERNAL, "draco", false, new Color(16049152), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SIMMERING, 1), 0.45f).setHasEffect().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectIgnition);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$16.SINISTER, BeeDefinition$16.FIENDISH, 25).restrictBiomeType(BiomeDictionary.Type.NETHER);
        }
    }, 
    MODEST(BeeBranchDefinition.AUSTERE, "modicus", false, new Color(12959366), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.PARCHED, 1), 0.2f).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    FRUGAL(BeeBranchDefinition.AUSTERE, "permodestus", true, new Color(15260849), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.PARCHED, 1), 0.3f).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONG);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$18.MODEST, BeeDefinition$18.SINISTER, 16).restrictTemperature(EnumTemperature.HOT, EnumTemperature.HELLISH).restrictHumidity(EnumHumidity.ARID);
            this.registerMutation(BeeDefinition$18.MODEST, BeeDefinition$18.FIENDISH, 10).restrictTemperature(EnumTemperature.HOT, EnumTemperature.HELLISH).restrictHumidity(EnumHumidity.ARID);
        }
    }, 
    AUSTERE(BeeBranchDefinition.AUSTERE, "correpere", false, new Color(16775874), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.PARCHED, 1), 0.2f).addSpecialty(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.POWDERY, 1), 0.5f).setHasEffect().setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TEMPERATURE_TOLERANCE, EnumAllele.Tolerance.DOWN_2);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectCreeper);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$19.MODEST, BeeDefinition$19.FRUGAL, 8).restrictTemperature(EnumTemperature.HOT, EnumTemperature.HELLISH).restrictHumidity(EnumHumidity.ARID);
        }
    }, 
    TROPICAL(BeeBranchDefinition.TROPICAL, "mendelia", false, new Color(3637280), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SILKY, 1), 0.2f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    EXOTIC(BeeBranchDefinition.TROPICAL, "darwini", true, new Color(3164419), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SILKY, 1), 0.3f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONG);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$21.AUSTERE, BeeDefinition$21.TROPICAL, 12);
        }
    }, 
    EDENIC(BeeBranchDefinition.TROPICAL, "humboldti", false, new Color(3751181), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SILKY, 1), 0.2f).setHasEffect().setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TEMPERATURE_TOLERANCE, EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectExploration);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$22.EXOTIC, BeeDefinition$22.TROPICAL, 8);
        }
    }, 
    ENDED(BeeBranchDefinition.END, "notchi", false, new Color(14711290), new Color(14278302)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MYSTERIOUS, 1), 0.3f).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    SPECTRAL(BeeBranchDefinition.END, "idolum", true, new Color(11111405), new Color(14278302)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MYSTERIOUS, 1), 0.5f).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectReanimation);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$24.HERMITIC, BeeDefinition$24.ENDED, 4);
        }
    }, 
    PHANTASMAL(BeeBranchDefinition.END, "lemur", false, new Color(13369594), new Color(14278302)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MYSTERIOUS, 1), 0.4f).setHasEffect().setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectResurrection);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$25.SPECTRAL, BeeDefinition$25.ENDED, 2);
        }
    }, 
    WINTRY(BeeBranchDefinition.FROZEN, "brumalis", false, new Color(10551240), new Color(14349811)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.FROZEN, 1), 0.3f).setTemperature(EnumTemperature.ICY);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FERTILITY, EnumAllele.Fertility.MAXIMUM);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    ICY(BeeBranchDefinition.FROZEN, "coagulis", true, new Color(10551295), new Color(14349811)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.FROZEN, 1), 0.2f).addProduct(ModuleCore.getItems().craftingMaterial.getIceShard(1), 0.2f).setTemperature(EnumTemperature.ICY);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOW);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$27.INDUSTRIOUS, BeeDefinition$27.WINTRY, 12).restrictTemperature(EnumTemperature.ICY, EnumTemperature.COLD);
        }
    }, 
    GLACIAL(BeeBranchDefinition.FROZEN, "glacialis", false, new Color(15728639), new Color(14349811)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.FROZEN, 1), 0.2f).addProduct(ModuleCore.getItems().craftingMaterial.getIceShard(1), 0.4f).setTemperature(EnumTemperature.ICY).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.SHORT);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$28.ICY, BeeDefinition$28.WINTRY, 8).restrictTemperature(EnumTemperature.ICY, EnumTemperature.COLD);
        }
    }, 
    VINDICTIVE(BeeBranchDefinition.VENGEFUL, "ultio", false, new Color(15400947), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.IRRADIATED, 1), 0.25f).setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.NORMAL);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$29.MONASTIC, BeeDefinition$29.DEMONIC, 4).setIsSecret();
        }
    }, 
    VENGEFUL(BeeBranchDefinition.VENGEFUL, "punire", false, new Color(12770816), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.IRRADIATED, 1), 0.4f).setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.NORMAL);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$30.DEMONIC, BeeDefinition$30.VINDICTIVE, 8).setIsSecret();
            this.registerMutation(BeeDefinition$30.MONASTIC, BeeDefinition$30.VINDICTIVE, 8).setIsSecret();
        }
    }, 
    AVENGING(BeeBranchDefinition.VENGEFUL, "hostimentum", false, new Color(14548736), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.IRRADIATED, 1), 0.4f).setHasEffect().setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.LIFESPAN, EnumAllele.Lifespan.LONGEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$31.VENGEFUL, BeeDefinition$31.VINDICTIVE, 4);
        }
    }, 
    LEPORINE(BeeBranchDefinition.FESTIVE, "lepus", false, new Color(16711567), new Color(3987287)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.SILKY, 1), 0.3f).addProduct(new ItemStack(Items.field_151110_aK), 0.1f).setHasEffect().setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectFestiveEaster);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$32.MEADOWS, BeeDefinition$32.FOREST, 10).restrictDateRange(3, 29, 4, 15).setIsSecret();
        }
        
        @Override
        protected boolean isSecret() {
            return true;
        }
    }, 
    MERRY(BeeBranchDefinition.FESTIVE, "feliciter", false, new Color(16777215), new Color(13893632)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.FROZEN, 1), 0.3f).addProduct(ModuleCore.getItems().craftingMaterial.getIceShard(1), 0.2f).setTemperature(EnumTemperature.ICY).setHasEffect().setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectSnowing);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$33.WINTRY, BeeDefinition$33.FOREST, 10).restrictDateRange(12, 21, 12, 27).setIsSecret();
        }
        
        @Override
        protected boolean isSecret() {
            return true;
        }
    }, 
    TIPSY(BeeBranchDefinition.FESTIVE, "ebrius", false, new Color(16777215), new Color(12720620)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.FROZEN, 1), 0.3f).addProduct(ModuleCore.getItems().craftingMaterial.getIceShard(1), 0.2f).setTemperature(EnumTemperature.ICY).setHasEffect().setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectDrunkard);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$34.WINTRY, BeeDefinition$34.MEADOWS, 10).restrictDateRange(12, 27, 1, 2).setIsSecret();
        }
        
        @Override
        protected boolean isSecret() {
            return true;
        }
    }, 
    TRICKY(BeeBranchDefinition.FESTIVE, "libita", false, new Color(4800827), new Color(16738816)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.HONEY, 1), 0.4f).addProduct(new ItemStack(Items.field_151106_aX), 0.15f).addSpecialty(new ItemStack(Items.field_151144_bL, 1, 0), 0.02f).addSpecialty(new ItemStack(Items.field_151144_bL, 1, 2), 0.02f).addSpecialty(new ItemStack(Items.field_151144_bL, 1, 3), 0.02f).addSpecialty(new ItemStack(Items.field_151144_bL, 1, 4), 0.02f).setHasEffect().setIsNotCounted();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TOLERATES_RAIN, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWER_PROVIDER, EnumAllele.Flowers.GOURD);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$35.SINISTER, BeeDefinition$35.COMMON, 10).restrictDateRange(10, 15, 11, 3).setIsSecret();
        }
        
        @Override
        protected boolean isSecret() {
            return true;
        }
    }, 
    RURAL(BeeBranchDefinition.AGRARIAN, "rustico", false, new Color(16711567), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.WHEATEN, 1), 0.2f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$36.MEADOWS, BeeDefinition$36.DILIGENT, 12).restrictBiomeType(BiomeDictionary.Type.PLAINS);
        }
    }, 
    FARMERLY(BeeBranchDefinition.AGRARIAN, "arator", true, new Color(13866792), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.WHEATEN, 1), 0.27f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOW);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TERRITORY, EnumAllele.Territory.LARGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$37.RURAL, BeeDefinition$37.UNWEARY, 10).restrictBiomeType(BiomeDictionary.Type.PLAINS);
        }
    }, 
    AGRARIAN(BeeBranchDefinition.AGRARIAN, "arator", true, new Color(16763509), new Color(16769095)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.WHEATEN, 1), 0.35f).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.SPEED, EnumAllele.Speed.SLOW);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.HUMIDITY_TOLERANCE, EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectFertile);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TERRITORY, EnumAllele.Territory.LARGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$38.FARMERLY, BeeDefinition$38.INDUSTRIOUS, 6).restrictBiomeType(BiomeDictionary.Type.PLAINS);
        }
    }, 
    MARSHY(BeeBranchDefinition.BOGGY, "adorasti", true, new Color(5531174), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MOSSY, 1), 0.3f).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    MIRY(BeeBranchDefinition.BOGGY, "humidium", true, new Color(9613122), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MOSSY, 1), 0.36f).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FERTILITY, EnumAllele.Fertility.MAXIMUM);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TOLERATES_RAIN, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$40.MARSHY, BeeDefinition$40.NOBLE, 15).restrictTemperature(EnumTemperature.WARM).restrictHumidity(EnumHumidity.DAMP);
        }
    }, 
    BOGGY(BeeBranchDefinition.BOGGY, "paluster", true, new Color(6916424), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MOSSY, 1), 0.39f).addSpecialty(ModuleCore.getItems().peat.getItemStack(), 0.08f).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TOLERATES_RAIN, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectMycophilic);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.TERRITORY, EnumAllele.Territory.LARGER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$41.MARSHY, BeeDefinition$41.MIRY, 9).restrictTemperature(EnumTemperature.WARM).restrictHumidity(EnumHumidity.DAMP);
        }
    }, 
    MONASTIC(BeeBranchDefinition.MONASTIC, "monachus", false, new Color(4339484), new Color(16775094)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.WHEATEN, 1), 0.3f).addSpecialty(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MELLOW, 1), 0.1f).setJubilanceProvider(new JubilanceProviderHermit());
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    SECLUDED(BeeBranchDefinition.MONASTIC, "contractus", true, new Color(8087092), new Color(16775094)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addSpecialty(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MELLOW, 1), 0.2f).setJubilanceProvider(new JubilanceProviderHermit());
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.FASTEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$43.MONASTIC, BeeDefinition$43.AUSTERE, 12);
        }
    }, 
    HERMITIC(BeeBranchDefinition.MONASTIC, "anachoreta", false, new Color(16766060), new Color(16775094)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addSpecialty(ModuleApiculture.getItems().beeComb.get(EnumHoneyComb.MELLOW, 1), 0.2f).setJubilanceProvider(new JubilanceProviderHermit()).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.FLOWERING, EnumAllele.Flowering.FASTEST);
            AlleleHelper.getInstance().set(template, EnumBeeChromosome.EFFECT, AlleleEffects.effectRepulsion);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(BeeDefinition$44.MONASTIC, BeeDefinition$44.SECLUDED, 8);
        }
    };
    
    private static final EnumSet<BeeDefinition> overworldHiveBees;
    private final BeeBranchDefinition branch;
    private final IAlleleBeeSpecies species;
    @Nullable
    private IAllele[] template;
    @Nullable
    private IBeeGenome genome;
    
    private BeeDefinition(final BeeBranchDefinition branch, final String binomial, final boolean dominant, final Color primary, final Color secondary) {
        final String lowercaseName = this.toString().toLowerCase(Locale.ENGLISH);
        final String species = "species" + WordUtils.capitalize(lowercaseName);
        final String modId = "forestry";
        final String uid = modId + '.' + species;
        final String description = "for.description." + species;
        final String name = "for.bees.species." + lowercaseName;
        this.branch = branch;
        final IAlleleBeeSpeciesBuilder speciesBuilder = BeeManager.beeFactory.createSpecies(modId, uid, dominant, "Sengir", name, description, branch.getBranch(), binomial, primary.getRGB(), secondary.getRGB());
        if (this.isSecret()) {
            speciesBuilder.setIsSecret();
        }
        this.setSpeciesProperties(speciesBuilder);
        this.species = speciesBuilder.build();
    }
    
    protected abstract void setSpeciesProperties(final IAlleleBeeSpeciesBuilder p0);
    
    protected abstract void setAlleles(final IAllele[] p0);
    
    protected abstract void registerMutations();
    
    protected boolean isSecret() {
        return false;
    }
    
    public static void initBees() {
        for (final BeeDefinition bee : values()) {
            bee.init();
        }
        for (final BeeDefinition bee : values()) {
            bee.registerMutations();
        }
    }
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.post((Event)new AlleleSpeciesRegisterEvent<Object>(BeeManager.beeRoot, IAlleleBeeSpecies.class));
    }
    
    private void init() {
        this.template = this.branch.getTemplate();
        AlleleHelper.getInstance().set(this.template, EnumBeeChromosome.SPECIES, this.species);
        this.setAlleles(this.template);
        this.genome = BeeManager.beeRoot.templateAsGenome(this.template);
        BeeManager.beeRoot.registerTemplate(this.template);
    }
    
    protected final IBeeMutationBuilder registerMutation(final BeeDefinition parent1, final BeeDefinition parent2, final int chance) {
        return BeeManager.beeMutationFactory.createMutation(parent1.species, parent2.species, this.getTemplate(), chance);
    }
    
    @Override
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    @Override
    public final IBeeGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public final IBee getIndividual() {
        return new Bee(this.genome);
    }
    
    @Override
    public final ItemStack getMemberStack(final EnumBeeType beeType) {
        final IBee bee = this.getIndividual();
        return BeeManager.beeRoot.getMemberStack(bee, beeType);
    }
    
    public final IBeeDefinition getRainResist() {
        return new BeeVariation.RainResist(this);
    }
    
    static {
        overworldHiveBees = EnumSet.of(BeeDefinition.FOREST, BeeDefinition.MARSHY, BeeDefinition.MEADOWS, BeeDefinition.MODEST, BeeDefinition.TROPICAL, BeeDefinition.WINTRY);
    }
}
