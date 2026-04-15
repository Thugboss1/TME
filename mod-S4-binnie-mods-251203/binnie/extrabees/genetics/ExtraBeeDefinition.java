// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics;

import java.util.Iterator;
import java.util.Map;
import forestry.api.genetics.IMutationCondition;
import forestry.apiculture.genetics.alleles.AlleleEffects;
import binnie.core.Mods;
import forestry.apiculture.genetics.BeeBranchDefinition;
import net.minecraft.init.Items;
import binnie.extrabees.items.ItemHoneyComb;
import binnie.extrabees.genetics.effect.ExtraBeesEffect;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import binnie.extrabees.items.types.EnumHoneyComb;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import forestry.apiculture.genetics.Bee;
import forestry.api.apiculture.IBee;
import java.util.Arrays;
import com.google.common.base.Preconditions;
import forestry.api.apiculture.IBeeMutationBuilder;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.EnumBeeChromosome;
import binnie.core.genetics.AlleleHelper;
import net.minecraftforge.common.BiomeDictionary;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import java.util.Locale;
import java.awt.Color;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.core.genetics.IBranchDefinition;
import forestry.apiculture.genetics.IBeeDefinition;

public enum ExtraBeeDefinition implements IBeeDefinition
{
    ARID((IBranchDefinition)ExtraBeeBranchDefinition.BARREN, "aridus", true, new Color(12511316), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.NORMAL);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)BeeDefinition.FRUGAL, 10);
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)BeeDefinition.FRUGAL, 10);
        }
    }, 
    BARREN((IBranchDefinition)ExtraBeeBranchDefinition.BARREN, "infelix", true, new Color(14733923), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)ExtraBeeDefinition$2.ARID, 10);
        }
    }, 
    DESOLATE((IBranchDefinition)ExtraBeeBranchDefinition.BARREN, "desolo", false, new Color(13744272), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.HUNGER.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$3.ARID, (IBeeDefinition)ExtraBeeDefinition$3.BARREN, 10);
        }
    }, 
    DECOMPOSING((IBranchDefinition)ExtraBeeBranchDefinition.BARREN, "aegrus", true, new Color(5388049), new Color(16777215)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.COMPOST.get(1), Float.valueOf(0.08f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition$4.BARREN, 15);
        }
    }, 
    GNAWING((IBranchDefinition)ExtraBeeBranchDefinition.BARREN, "apica", true, new Color(15234224), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.SAWDUST.get(1), Float.valueOf(0.25f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, AlleleHelper.getAllele(ExtraBeesFlowers.WOOD.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition$5.BARREN, 15);
        }
    }, 
    ROTTEN((IBranchDefinition)ExtraBeeBranchDefinition.HOSTILE, "caries", true, new Color(12574902), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.ROTTEN.get(1), Float.valueOf(0.1f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.SPAWN_ZOMBIE.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition$6.DESOLATE, 15);
        }
    }, 
    BONE((IBranchDefinition)ExtraBeeBranchDefinition.HOSTILE, "os", true, new Color(15330792), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.BONE.get(1), Float.valueOf(0.1f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.SPAWN_SKELETON.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition$7.DESOLATE, 15);
        }
    }, 
    CREEPER((IBranchDefinition)ExtraBeeBranchDefinition.HOSTILE, "erepo", true, new Color(2942485), new Color(13362036)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.3f)).addSpecialty(ItemHoneyComb.VanillaComb.POWDERY.get(), Float.valueOf(0.08f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.SPAWN_CREEPER.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition$8.DESOLATE, 15);
        }
    }, 
    ROCK((IBranchDefinition)ExtraBeeBranchDefinition.ROCKY, "saxum", true, new Color(11053224), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected boolean isSecret() {
            return false;
        }
    }, 
    STONE((IBranchDefinition)ExtraBeeBranchDefinition.ROCKY, "lapis", false, new Color(7697781), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.DILIGENT, (IBeeDefinition)ExtraBeeDefinition$10.ROCK, 12);
        }
    }, 
    GRANITE((IBranchDefinition)ExtraBeeBranchDefinition.ROCKY, "granum", true, new Color(6903125), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.UNWEARY, (IBeeDefinition)ExtraBeeDefinition$11.STONE, 10);
        }
    }, 
    MINERAL((IBranchDefinition)ExtraBeeBranchDefinition.ROCKY, "minerale", true, new Color(7239037), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.INDUSTRIOUS, (IBeeDefinition)ExtraBeeDefinition$12.GRANITE, 6);
        }
    }, 
    COPPER((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC, "cuprous", true, new Color(13722376), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.COPPER.get(1), Float.valueOf(0.06f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)ExtraBeeDefinition$13.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition$13.MINERAL, 5);
        }
    }, 
    TIN((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC, "stannus", true, new Color(12431805), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.TIN.get(1), Float.valueOf(0.06f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition$14.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition$14.MINERAL, 5);
        }
    }, 
    IRON((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC, "ferrous", false, new Color(11038808), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.IRON.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition$15.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition$15.MINERAL, 5);
        }
    }, 
    LEAD((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC, "plumbous", true, new Color(11373483), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.LEAD.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition$16.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition$16.MINERAL, 5);
        }
    }, 
    ZINC((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC2, "spelta", true, new Color(15592447), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.ZINC.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)ExtraBeeDefinition$17.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition$17.MINERAL, 5);
        }
    }, 
    TITANIUM((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC2, "titania", true, new Color(11578083), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.TITANIUM.get(1), Float.valueOf(0.02f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.CULTIVATED, (IBeeDefinition)ExtraBeeDefinition$18.MINERAL, 3);
        }
    }, 
    TUNGSTATE((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC2, "wolfram", true, new Color(1249812), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.TUNGSTEN.get(1), Float.valueOf(0.01f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)ExtraBeeDefinition$19.MINERAL, 3);
        }
    }, 
    NICKEL((IBranchDefinition)ExtraBeeBranchDefinition.METALLIC2, "claro", true, new Color(16768764), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.NICKEL.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition$20.MINERAL, 5);
            this.registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition$20.MINERAL, 5);
        }
    }, 
    GOLD((IBranchDefinition)ExtraBeeBranchDefinition.PRECIOUS, "aureus", true, new Color(15125515), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.GOLD.get(1), Float.valueOf(0.02f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$21.IRON, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$21.COPPER, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$21.NICKEL, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$21.TUNGSTATE, 2);
        }
    }, 
    SILVER((IBranchDefinition)ExtraBeeBranchDefinition.PRECIOUS, "argentus", false, new Color(4408667), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.SILVER.get(1), Float.valueOf(0.02f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$22.ZINC, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$22.TIN, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$22.LEAD, 2);
            this.registerMutation((IBeeDefinition)BeeDefinition.MAJESTIC, (IBeeDefinition)ExtraBeeDefinition$22.TITANIUM, 2);
        }
    }, 
    PLATINUM((IBranchDefinition)ExtraBeeBranchDefinition.PRECIOUS, "platina", false, new Color(14408667), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.PLATINUM.get(1), Float.valueOf(0.01f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$23.GOLD, (IBeeDefinition)ExtraBeeDefinition$23.SILVER, 2);
        }
    }, 
    LAPIS((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "lazuli", true, new Color(4009179), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.LAPIS.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$24.WATER, (IBeeDefinition)ExtraBeeDefinition$24.MINERAL, 5);
        }
    }, 
    SODALITE((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "soda", false, new Color(1396717), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.SODALITE.get(1), Float.valueOf(0.04f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$25.LAPIS, (IBeeDefinition)BeeDefinition.DILIGENT, 5);
        }
    }, 
    PYRITE((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "pyrus", false, new Color(14919481), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.PYRITE.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$26.IRON, (IBeeDefinition)BeeDefinition.SINISTER, 5);
        }
    }, 
    BAUXITE((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "bauxus", false, new Color(10249472), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.BAUXITE.get(1), Float.valueOf(0.04f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$27.MINERAL, (IBeeDefinition)BeeDefinition.DILIGENT, 5);
        }
    }, 
    CINNABAR((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "cinna", false, new Color(4665867), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.CINNABAR.get(1), Float.valueOf(0.04f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$28.MINERAL, (IBeeDefinition)BeeDefinition.SINISTER, 5);
        }
    }, 
    SPHALERITE((IBranchDefinition)ExtraBeeBranchDefinition.MINERAL, "spahleri", false, new Color(14406941), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.SPHALERITE.get(1), Float.valueOf(0.04f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$29.TIN, (IBeeDefinition)BeeDefinition.SINISTER, 5);
        }
    }, 
    EMERALD((IBranchDefinition)ExtraBeeBranchDefinition.GEMSTONE, "emerala", true, new Color(1900291), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.EMERALD.get(1), Float.valueOf(0.04f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition$30.LAPIS, 5);
        }
    }, 
    RUBY((IBranchDefinition)ExtraBeeBranchDefinition.GEMSTONE, "ruba", true, new Color(14024704), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.RUBY.get(1), Float.valueOf(0.03f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition$31.LAPIS, 5);
        }
    }, 
    SAPPHIRE((IBranchDefinition)ExtraBeeBranchDefinition.GEMSTONE, "saphhira", true, new Color(673791), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.SAPPHIRE.get(1), Float.valueOf(0.03f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$32.WATER, (IBeeDefinition)ExtraBeeDefinition$32.LAPIS, 5);
        }
    }, 
    DIAMOND((IBranchDefinition)ExtraBeeBranchDefinition.GEMSTONE, "diama", true, new Color(8371706), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.STONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.DIAMOND.get(1), Float.valueOf(0.01f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.CULTIVATED, (IBeeDefinition)ExtraBeeDefinition$33.LAPIS, 5);
        }
    }, 
    UNSTABLE((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "levis", false, new Color(4099124), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$34.PREHISTORIC, (IBeeDefinition)ExtraBeeDefinition$34.MINERAL, 5);
        }
    }, 
    NUCLEAR((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "nucleus", false, new Color(4312111), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.IRON, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.COPPER, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.TIN, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.ZINC, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.NICKEL, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$35.UNSTABLE, (IBeeDefinition)ExtraBeeDefinition$35.LEAD, 5);
        }
    }, 
    RADIOACTIVE((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "fervens", false, new Color(2031360), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.URANIUM.get(1), Float.valueOf(0.02f)).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$36.NUCLEAR, (IBeeDefinition)ExtraBeeDefinition$36.GOLD, 5);
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$36.NUCLEAR, (IBeeDefinition)ExtraBeeDefinition$36.SILVER, 5);
        }
    }, 
    YELLORIUM((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "yellori", true, new Color(14019840), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.YELLORIUM.get(1), Float.valueOf(0.02f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.RADIOACTIVE.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FRUGAL, (IBeeDefinition)ExtraBeeDefinition$37.NUCLEAR, 5);
        }
    }, 
    CYANITE((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "cyanita", true, new Color(34541), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.CYANITE.get(1), Float.valueOf(0.01f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.RADIOACTIVE.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$38.NUCLEAR, (IBeeDefinition)ExtraBeeDefinition$38.YELLORIUM, 5);
        }
    }, 
    BLUTONIUM((IBranchDefinition)ExtraBeeBranchDefinition.NUCLEAR, "caruthus", true, new Color(1769702), new Color(10066329)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.BARREN.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.BLUTONIUM.get(1), Float.valueOf(0.01f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.RADIOACTIVE.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$39.CYANITE, (IBeeDefinition)ExtraBeeDefinition$39.YELLORIUM, 5);
        }
    }, 
    ANCIENT((IBranchDefinition)ExtraBeeBranchDefinition.HISTORIC, "antiquus", true, new Color(15915919), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.NOBLE, (IBeeDefinition)BeeDefinition.DILIGENT, 10);
        }
    }, 
    PRIMEVAL((IBranchDefinition)ExtraBeeBranchDefinition.HISTORIC, "priscus", true, new Color(11773563), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.SECLUDED, (IBeeDefinition)ExtraBeeDefinition$41.ANCIENT, 8);
        }
    }, 
    PREHISTORIC((IBranchDefinition)ExtraBeeBranchDefinition.HISTORIC, "pristinus", false, new Color(7232064), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.3f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$42.PRIMEVAL, (IBeeDefinition)ExtraBeeDefinition$42.ANCIENT, 8);
        }
    }, 
    RELIC((IBranchDefinition)ExtraBeeBranchDefinition.HISTORIC, "sapiens", true, new Color(5062166), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.3f)).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.IMPERIAL, (IBeeDefinition)ExtraBeeDefinition$43.PREHISTORIC, 8);
        }
    }, 
    COAL((IBranchDefinition)ExtraBeeBranchDefinition.FOSSILIZED, "carbo", true, new Color(8025672), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.COAL.get(1), Float.valueOf(0.08f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$44.PRIMEVAL, (IBeeDefinition)ExtraBeeDefinition$44.GROWING, 8);
            this.registerMutation((IBeeDefinition)BeeDefinition.RURAL, (IBeeDefinition)ExtraBeeDefinition$44.PRIMEVAL, 8);
        }
    }, 
    RESIN((IBranchDefinition)ExtraBeeBranchDefinition.FOSSILIZED, "lacrima", false, new Color(10908443), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.RESIN.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MIRY, (IBeeDefinition)ExtraBeeDefinition$45.PRIMEVAL, 8);
        }
    }, 
    OIL((IBranchDefinition)ExtraBeeBranchDefinition.FOSSILIZED, "lubricus", true, new Color(5719920), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.OIL.get(1), Float.valueOf(0.05f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$46.OCEAN, (IBeeDefinition)ExtraBeeDefinition$46.PRIMEVAL, 8);
            this.registerMutation((IBeeDefinition)BeeDefinition.FRUGAL, (IBeeDefinition)ExtraBeeDefinition$46.PRIMEVAL, 8);
        }
    }, 
    DISTILLED((IBranchDefinition)ExtraBeeBranchDefinition.REFINED, "distilli", false, new Color(3498838), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OLD.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.INDUSTRIOUS, (IBeeDefinition)ExtraBeeDefinition$47.OIL, 8);
        }
    }, 
    FUEL((IBranchDefinition)ExtraBeeBranchDefinition.REFINED, "refina", true, new Color(16760835), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.OIL.get(1), Float.valueOf(0.1f)).addSpecialty(EnumHoneyComb.FUEL.get(1), Float.valueOf(0.04f)).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$48.DISTILLED, (IBeeDefinition)ExtraBeeDefinition$48.OIL, 8);
        }
    }, 
    CREOSOTE((IBranchDefinition)ExtraBeeBranchDefinition.REFINED, "creosota", true, new Color(9936403), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.COAL.get(1), Float.valueOf(0.1f)).addSpecialty(EnumHoneyComb.CREOSOTE.get(1), Float.valueOf(0.07f)).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$49.DISTILLED, (IBeeDefinition)ExtraBeeDefinition$49.COAL, 8);
        }
    }, 
    LATEX((IBranchDefinition)ExtraBeeBranchDefinition.REFINED, "latex", true, new Color(4803134), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.RESIN.get(1), Float.valueOf(0.1f)).addSpecialty(EnumHoneyComb.LATEX.get(1), Float.valueOf(0.05f)).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$50.DISTILLED, (IBeeDefinition)ExtraBeeDefinition$50.RESIN, 8);
        }
    }, 
    WATER((IBranchDefinition)ExtraBeeBranchDefinition.AQUATIC, "aqua", true, new Color(9741055), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.WATER.get(1), Float.valueOf(0.3f)).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected boolean isSecret() {
            return false;
        }
    }, 
    RIVER((IBranchDefinition)ExtraBeeBranchDefinition.AQUATIC, "flumen", true, new Color(8631252), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.WATER.get(1), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.CLAY.get(1), Float.valueOf(0.2f)).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.DILIGENT, (IBeeDefinition)ExtraBeeDefinition$52.WATER, 10).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.RIVER });
        }
    }, 
    OCEAN((IBranchDefinition)ExtraBeeBranchDefinition.AQUATIC, "mare", false, new Color(1912493), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.WATER.get(1), Float.valueOf(0.3f)).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.DILIGENT, (IBeeDefinition)ExtraBeeDefinition$53.WATER, 10).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.OCEAN });
        }
    }, 
    INK((IBranchDefinition)ExtraBeeBranchDefinition.AQUATIC, "atramentum", true, new Color(922695), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.WATER.get(1), Float.valueOf(0.3f)).addSpecialty(new ItemStack(Items.field_151100_aR, 1, 0), Float.valueOf(0.1f)).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$54.BLACK, (IBeeDefinition)ExtraBeeDefinition$54.OCEAN, 8);
        }
    }, 
    GROWING((IBranchDefinition)BeeBranchDefinition.AGRARIAN, "tyrelli", true, new Color(6024152), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.35f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWERING, (IAlleleValue)EnumAllele.Flowering.AVERAGE);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, AlleleHelper.getAllele(ExtraBeesFlowers.LEAVES.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)BeeDefinition.DILIGENT, 10);
        }
    }, 
    FARM((IBranchDefinition)BeeBranchDefinition.AGRARIAN, "ager", true, new Color(7723872), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.WHEATEN.get(), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.SEED.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FARMERLY, (IBeeDefinition)BeeDefinition.MEADOWS, 10);
        }
    }, 
    THRIVING((IBranchDefinition)BeeBranchDefinition.AGRARIAN, "thriva", true, new Color(3466109), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.35f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWERING, (IAlleleValue)EnumAllele.Flowering.FAST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, AlleleHelper.getAllele(ExtraBeesFlowers.LEAVES.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.UNWEARY, (IBeeDefinition)ExtraBeeDefinition$57.GROWING, 10);
        }
    }, 
    BLOOMING((IBranchDefinition)BeeBranchDefinition.AGRARIAN, "blooma", true, new Color(704308), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.35f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWERING, (IAlleleValue)EnumAllele.Flowering.FASTEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, AlleleHelper.getAllele(ExtraBeesFlowers.SAPLING.getUID()));
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.BONEMEAL_SAPLING.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.INDUSTRIOUS, (IBeeDefinition)ExtraBeeDefinition$58.THRIVING, 8);
        }
    }, 
    SWEET((IBranchDefinition)ExtraBeeBranchDefinition.SACCHARINE, "mellitus", true, new Color(16536049), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.4f)).addProduct(new ItemStack(Items.field_151102_aT, 1, 0), Float.valueOf(0.1f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.VALIANT, (IBeeDefinition)BeeDefinition.DILIGENT, 15);
        }
    }, 
    SUGAR((IBranchDefinition)ExtraBeeBranchDefinition.SACCHARINE, "dulcis", true, new Color(15127520), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.4f)).addProduct(new ItemStack(Items.field_151102_aT, 1, 0), Float.valueOf(0.2f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.RURAL, (IBeeDefinition)ExtraBeeDefinition$60.SWEET, 15);
        }
    }, 
    RIPENING((IBranchDefinition)ExtraBeeBranchDefinition.SACCHARINE, "ripa", true, new Color(11716445), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f)).addProduct(new ItemStack(Items.field_151102_aT, 1, 0), Float.valueOf(0.1f)).addSpecialty(EnumHoneyComb.FRUIT.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, AlleleHelper.getAllele(ExtraBeesFlowers.FRUIT.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$61.SWEET, (IBeeDefinition)ExtraBeeDefinition$61.GROWING, 5);
        }
    }, 
    FRUIT((IBranchDefinition)ExtraBeeBranchDefinition.SACCHARINE, "pomum", true, new Color(14375030), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f)).addProduct(new ItemStack(Items.field_151102_aT, 1, 0), Float.valueOf(0.15f)).addSpecialty(EnumHoneyComb.FRUIT.get(1), Float.valueOf(0.2f)).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.BONEMEAL_FRUIT.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$62.SWEET, (IBeeDefinition)ExtraBeeDefinition$62.THRIVING, 5);
        }
    }, 
    ALCOHOL((IBranchDefinition)ExtraBeeBranchDefinition.FARMING, "vinum", false, new Color(15239777), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.WHEATEN.get(), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.ALCOHOL.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele("forestry.effectDrunkard"));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FARMERLY, (IBeeDefinition)BeeDefinition.MEADOWS, 10);
        }
    }, 
    MILK((IBranchDefinition)ExtraBeeBranchDefinition.FARMING, "lacteus", true, new Color(14936296), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.WHEATEN.get(), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.MILK.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FARMERLY, (IBeeDefinition)ExtraBeeDefinition.WATER, 10);
        }
    }, 
    COFFEE((IBranchDefinition)ExtraBeeBranchDefinition.FARMING, "arabica", true, new Color(9199152), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.WHEATEN.get(), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.COFFEE.get(1), Float.valueOf(0.08f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FARMERLY, (IBeeDefinition)BeeDefinition.TROPICAL, 10);
        }
    }, 
    SWAMP((IBranchDefinition)BeeBranchDefinition.BOGGY, "paludis", true, new Color(3500339), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.MOSSY.get(), Float.valueOf(0.3f)).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.SLOW.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MIRY, (IBeeDefinition)ExtraBeeDefinition$66.WATER, 10);
        }
    }, 
    BOGGY((IBranchDefinition)BeeBranchDefinition.BOGGY, "lama", false, new Color(7887913), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.MOSSY.get(), Float.valueOf(0.3f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.SLOW.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.BOGGY, (IBeeDefinition)ExtraBeeDefinition$67.SWAMP, 8);
        }
    }, 
    FUNGAL((IBranchDefinition)BeeBranchDefinition.BOGGY, "boletus", true, new Color(13722112), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.MOSSY.get(), Float.valueOf(0.3f)).addSpecialty(EnumHoneyComb.FUNGAL.get(1), Float.valueOf(0.15f)).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.BONEMEAL_MUSHROOM.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.BOGGY, (IBeeDefinition)BeeDefinition.MIRY, 8);
            this.registerMutation((IBeeDefinition)BeeDefinition.BOGGY, (IBeeDefinition)ExtraBeeDefinition.SWAMP, 8);
        }
    }, 
    MARBLE((IBranchDefinition)ExtraBeeBranchDefinition.CLASSICAL, "marbla", true, new Color(14076367), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f));
        }
        
        @Override
        protected boolean isSecret() {
            return false;
        }
    }, 
    ROMAN((IBranchDefinition)ExtraBeeBranchDefinition.CLASSICAL, "roman", true, new Color(11373488), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.HEROIC, 10);
        }
    }, 
    GREEK((IBranchDefinition)ExtraBeeBranchDefinition.CLASSICAL, "greco", false, new Color(8735882), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.ROMAN, (IBeeDefinition)ExtraBeeDefinition.MARBLE, 8);
        }
    }, 
    CLASSICAL((IBranchDefinition)ExtraBeeBranchDefinition.CLASSICAL, "classica", false, new Color(8592780), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f)).addSpecialty(Mods.Forestry.stack("royal_jelly"), Float.valueOf(0.25f)).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.GREEK, (IBeeDefinition)ExtraBeeDefinition.ROMAN, 8);
        }
    }, 
    BASALT((IBranchDefinition)ExtraBeeBranchDefinition.VOLCANIC, "aceri", true, new Color(9202025), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SIMMERING.get(), Float.valueOf(0.25f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, (IAllele)AlleleEffects.effectAggressive);
        }
        
        @Override
        protected boolean isSecret() {
            return false;
        }
    }, 
    TEMPERED((IBranchDefinition)ExtraBeeBranchDefinition.VOLCANIC, "iratus", false, new Color(9062472), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SIMMERING.get(), Float.valueOf(0.25f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FIENDISH, (IBeeDefinition)ExtraBeeDefinition.BASALT, 30).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    VOLCANIC((IBranchDefinition)ExtraBeeBranchDefinition.VOLCANIC, "volcano", true, new Color(5049356), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SIMMERING.get(), Float.valueOf(0.25f)).setNocturnal().addSpecialty(EnumHoneyComb.BLAZE.get(1), Float.valueOf(0.1f)).setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.DEMONIC, (IBeeDefinition)ExtraBeeDefinition.TEMPERED, 20).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    GLOWSTONE((IBranchDefinition)ExtraBeeBranchDefinition.VOLCANIC, "glowia", true, new Color(14730779), new Color(10101539)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.GLOWSTONE.get(1), Float.valueOf(0.15f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, (IAllele)AlleleEffects.effectAggressive);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.TEMPERED, (IBeeDefinition)ExtraBeeDefinition.EXCITED, 5);
        }
    }, 
    MALICIOUS((IBranchDefinition)ExtraBeeBranchDefinition.VIRULENT, "acerbus", true, new Color(7875191), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.SINISTER, (IBeeDefinition)BeeDefinition.TROPICAL, 10);
        }
    }, 
    INFECTIOUS((IBranchDefinition)ExtraBeeBranchDefinition.VIRULENT, "contagio", true, new Color(12070581), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWERING, (IAlleleValue)EnumAllele.Flowering.SLOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition.MALICIOUS, 8);
        }
    }, 
    VIRULENT((IBranchDefinition)ExtraBeeBranchDefinition.VIRULENT, "morbus", false, new Color(15733740), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.VENOMOUS.get(1), Float.valueOf(0.12f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWERING, (IAlleleValue)EnumAllele.Flowering.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.MALICIOUS, (IBeeDefinition)ExtraBeeDefinition.INFECTIOUS, 8);
        }
    }, 
    VISCOUS((IBranchDefinition)ExtraBeeBranchDefinition.VISCOUS, "liquidus", true, new Color(608014), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.EXOTIC, (IBeeDefinition)ExtraBeeDefinition.WATER, 10);
        }
    }, 
    GLUTINOUS((IBranchDefinition)ExtraBeeBranchDefinition.VISCOUS, "glutina", true, new Color(1936423), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.NORMAL);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.EXOTIC, (IBeeDefinition)ExtraBeeDefinition.VISCOUS, 8);
        }
    }, 
    STICKY((IBranchDefinition)ExtraBeeBranchDefinition.VISCOUS, "lentesco", true, new Color(1565480), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.SLIME.get(1), Float.valueOf(0.12f)).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.FAST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.VISCOUS, (IBeeDefinition)ExtraBeeDefinition.GLUTINOUS, 8);
        }
    }, 
    CORROSIVE((IBranchDefinition)ExtraBeeBranchDefinition.CAUSTIC, "corrumpo", false, new Color(4873227), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.2f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.MALICIOUS, (IBeeDefinition)ExtraBeeDefinition.VISCOUS, 10);
        }
    }, 
    CAUSTIC((IBranchDefinition)ExtraBeeBranchDefinition.CAUSTIC, "torrens", true, new Color(8691997), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.ACIDIC.get(1), Float.valueOf(0.03f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FIENDISH, (IBeeDefinition)ExtraBeeDefinition.CORROSIVE, 8);
        }
    }, 
    ACIDIC((IBranchDefinition)ExtraBeeBranchDefinition.CAUSTIC, "acidus", true, new Color(12644374), new Color(431972)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.SILKY.get(), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.ACIDIC.get(1), Float.valueOf(0.16f)).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM).setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.CORROSIVE, (IBeeDefinition)ExtraBeeDefinition.CAUSTIC, 4);
        }
    }, 
    EXCITED((IBranchDefinition)ExtraBeeBranchDefinition.ENERGETIC, "excita", true, new Color(16729413), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.REDSTONE.get(1), Float.valueOf(0.1f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.VALIANT, (IBeeDefinition)BeeDefinition.CULTIVATED, 10);
        }
    }, 
    ENERGETIC((IBranchDefinition)ExtraBeeBranchDefinition.ENERGETIC, "energia", false, new Color(15218119), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.REDSTONE.get(1), Float.valueOf(0.12f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.DILIGENT, (IBeeDefinition)ExtraBeeDefinition.EXCITED, 8);
        }
    }, 
    ECSTATIC((IBranchDefinition)ExtraBeeBranchDefinition.ENERGETIC, "ecstatica", true, new Color(11482600), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.REDSTONE.get(1), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.IC2ENERGY.get(1), Float.valueOf(0.08f)).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.POWER.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.EXCITED, (IBeeDefinition)ExtraBeeDefinition.ENERGETIC, 8);
        }
    }, 
    ARTIC((IBranchDefinition)BeeBranchDefinition.FROZEN, "artica", true, new Color(11395296), new Color(14349811)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.FROZEN.get(), Float.valueOf(0.25f)).setTemperature(EnumTemperature.ICY);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.MAXIMUM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)BeeDefinition.DILIGENT, 10);
        }
    }, 
    FREEZING((IBranchDefinition)BeeBranchDefinition.FROZEN, "glacia", true, new Color(8119267), new Color(14349811)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.FROZEN.get(), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.GLACIAL.get(1), Float.valueOf(0.1f)).setTemperature(EnumTemperature.ICY);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.SLOWER);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.MAXIMUM);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.OCEAN, (IBeeDefinition)ExtraBeeDefinition.ARTIC, 10);
        }
    }, 
    SHADOW((IBranchDefinition)ExtraBeeBranchDefinition.SHADOW, "shadowa", false, new Color(5855577), new Color(3355443)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.SHADOW.get(1), Float.valueOf(0.05f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.SINISTER, (IBeeDefinition)ExtraBeeDefinition.ROCK, 10);
        }
    }, 
    DARKENED((IBranchDefinition)ExtraBeeBranchDefinition.SHADOW, "darka", true, new Color(3354163), new Color(3355443)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.SHADOW.get(1), Float.valueOf(0.1f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.SHADOW, (IBeeDefinition)ExtraBeeDefinition.ROCK, 8);
        }
    }, 
    ABYSS((IBranchDefinition)ExtraBeeBranchDefinition.SHADOW, "abyssba", true, new Color(2164769), new Color(3355443)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.SHADOW.get(1), Float.valueOf(0.25f)).setNocturnal().setTemperature(EnumTemperature.HELLISH).setHumidity(EnumHumidity.ARID).setHasEffect();
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.WITHER.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition.SHADOW, (IBeeDefinition)ExtraBeeDefinition.DARKENED, 8);
        }
    }, 
    RED((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "rubra", true, new Color(16711680), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.RED.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)BeeDefinition.VALIANT, 5);
        }
    }, 
    YELLOW((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "fulvus", true, new Color(16768256), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.YELLOW.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)BeeDefinition.VALIANT, 5);
        }
    }, 
    BLUE((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "caeruleus", true, new Color(8959), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.BLUE.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.VALIANT, (IBeeDefinition)ExtraBeeDefinition.WATER, 5);
        }
    }, 
    GREEN((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "prasinus", true, new Color(39168), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.GREEN.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)BeeDefinition.VALIANT, 5);
        }
    }, 
    BLACK((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "niger", true, new Color(5723991), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.BLACK.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.VALIANT, (IBeeDefinition)ExtraBeeDefinition.ROCK, 5);
        }
    }, 
    WHITE((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "albus", true, new Color(16777215), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.WHITE.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)BeeDefinition.VALIANT, 5);
        }
    }, 
    BROWN((IBranchDefinition)ExtraBeeBranchDefinition.PRIMARY, "fuscus", true, new Color(6042895), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.BROWN.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)BeeDefinition.VALIANT, 5);
        }
    }, 
    ORANGE((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "flammeus", true, new Color(16751872), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.ORANGE.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$101.RED, (IBeeDefinition)ExtraBeeDefinition$101.YELLOW, 5);
        }
    }, 
    CYAN((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "cyana", true, new Color(65509), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.CYAN.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$102.GREEN, (IBeeDefinition)ExtraBeeDefinition$102.BLUE, 5);
        }
    }, 
    PURPLE((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "purpureus", true, new Color(11403519), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.PURPLE.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$103.RED, (IBeeDefinition)ExtraBeeDefinition$103.BLUE, 5);
        }
    }, 
    GRAY((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "ravus", true, new Color(12237498), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.GRAY.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$104.BLACK, (IBeeDefinition)ExtraBeeDefinition$104.WHITE, 5);
        }
    }, 
    LIGHTBLUE((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "aqua", true, new Color(40447), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.LIGHTBLUE.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$105.BLUE, (IBeeDefinition)ExtraBeeDefinition$105.WHITE, 5);
        }
    }, 
    PINK((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "rosaceus", true, new Color(16744671), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.PINK.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$106.RED, (IBeeDefinition)ExtraBeeDefinition$106.WHITE, 5);
        }
    }, 
    LIMEGREEN((IBranchDefinition)ExtraBeeBranchDefinition.SECONDARY, "lima", true, new Color(65288), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.LIMEGREEN.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$107.GREEN, (IBeeDefinition)ExtraBeeDefinition$107.WHITE, 5);
        }
    }, 
    MAGENTA((IBranchDefinition)ExtraBeeBranchDefinition.TERTIARY, "fuchsia", true, new Color(16711884), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.MAGENTA.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$108.PURPLE, (IBeeDefinition)ExtraBeeDefinition$108.PINK, 5);
        }
    }, 
    LIGHTGRAY((IBranchDefinition)ExtraBeeBranchDefinition.TERTIARY, "canus", true, new Color(13224393), new Color(9240320)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.75f)).addSpecialty(EnumHoneyComb.LIGHTGRAY.get(1), Float.valueOf(0.25f));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)ExtraBeeDefinition$109.GRAY, (IBeeDefinition)ExtraBeeDefinition$109.WHITE, 5);
        }
    }, 
    CELEBRATORY((IBranchDefinition)BeeBranchDefinition.FESTIVE, "celeba", true, new Color(16386666), new Color(13893632)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.setTemperature(EnumTemperature.ICY);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.NEVER_SLEEPS, true);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, AlleleHelper.getAllele(ExtraBeesEffect.FIREWORKS.getUID()));
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.AUSTERE, (IBeeDefinition)ExtraBeeDefinition$110.EXCITED, 5);
        }
    }, 
    JADED((IBranchDefinition)ExtraBeeBranchDefinition.FTB, "jadeca", true, new Color(16386666), new Color(14453483)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.HONEY.get(), Float.valueOf(0.3f)).addSpecialty(Mods.Forestry.stack("pollen"), Float.valueOf(0.2f)).addSpecialty(EnumHoneyComb.PURPLE.get(1), Float.valueOf(0.15f)).setIsNotCounted().setHasEffect();
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.ENDED, (IBeeDefinition)ExtraBeeDefinition$111.RELIC, 2).addMutationCondition((IMutationCondition)new ConditionPerson("jadedcat"));
        }
    }, 
    HAZARDOUS((IBranchDefinition)BeeBranchDefinition.AUSTERE, "infensus", true, new Color(11562024), new Color(16768022)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(EnumHoneyComb.SALTPETER.get(1), Float.valueOf(0.12f)).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_2);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, (IAllele)AlleleEffects.effectCreeper);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.AUSTERE, (IBeeDefinition)ExtraBeeDefinition$112.DESOLATE, 5);
        }
    }, 
    QUANTUM((IBranchDefinition)ExtraBeeBranchDefinition.QUANTUM, "quanta", true, new Color(3655131), new Color(13963227)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.QUARTZ.get(), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.CERTUS.get(1), Float.valueOf(0.15f)).addSpecialty(EnumHoneyComb.ENDERPEARL.get(1), Float.valueOf(0.15f));
        }
        
        @Override
        protected void setAlleles(final IAllele[] template) {
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.NORMAL);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.SPEED, (IAlleleValue)EnumAllele.Speed.SLOWEST);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.NONE);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.FLOWER_PROVIDER, (IAlleleValue)EnumAllele.Flowers.VANILLA);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.NEVER_SLEEPS, false);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.TERRITORY, (IAlleleValue)EnumAllele.Territory.AVERAGE);
            AlleleHelper.getInstance().set(template, (Enum)EnumBeeChromosome.EFFECT, (IAllele)AlleleEffects.effectNone);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.SPECTRAL, (IBeeDefinition)ExtraBeeDefinition$113.SPATIAL, 5);
        }
    }, 
    UNUSUAL((IBranchDefinition)ExtraBeeBranchDefinition.QUANTUM, "daniella", true, new Color(5874874), new Color(12231403)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.QUARTZ.get(), Float.valueOf(0.25f)).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.SECLUDED, (IBeeDefinition)BeeDefinition.ENDED, 5);
        }
    }, 
    SPATIAL((IBranchDefinition)ExtraBeeBranchDefinition.QUANTUM, "spatia", true, new Color(4987872), new Color(10768076)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            beeSpecies.addProduct(ItemHoneyComb.VanillaComb.QUARTZ.get(), Float.valueOf(0.25f)).addSpecialty(EnumHoneyComb.CERTUS.get(1), Float.valueOf(0.05f)).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.HERMITIC, (IBeeDefinition)ExtraBeeDefinition$115.UNUSUAL, 5);
        }
    }, 
    MYSTICAL((IBranchDefinition)ExtraBeeBranchDefinition.BOTANIA, "mystica", true, new Color(4630306), new Color(16777215)) {
        @Override
        protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
            final Map<ItemStack, Float> products = BeeDefinition.NOBLE.getGenome().getPrimary().getProductChances();
            for (final Map.Entry<ItemStack, Float> entry : products.entrySet()) {
                beeSpecies.addProduct((ItemStack)entry.getKey(), Float.valueOf(entry.getValue()));
            }
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation((IBeeDefinition)BeeDefinition.NOBLE, (IBeeDefinition)BeeDefinition.MONASTIC, 5);
        }
    };
    
    private final IBranchDefinition branch;
    private final ExtraBeeSpecies speciesBuilder;
    private IAlleleBeeSpecies species;
    private IAllele[] template;
    private IBeeGenome genome;
    
    private ExtraBeeDefinition(final IBranchDefinition branch, final String binomial, final boolean dominant, final Color primary, final Color secondary) {
        final String species = this.toString().toLowerCase(Locale.ENGLISH);
        final String modId = "extrabees";
        final String uid = modId + ".species." + species;
        final String description = modId + ".species." + species + ".desc";
        final String name = modId + ".species." + species + ".name";
        this.branch = branch;
        if (branch != null) {
            this.speciesBuilder = new ExtraBeeSpecies(modId, uid, name, "Binnie", description, dominant, branch.getBranch(), binomial, primary.getRGB(), secondary.getRGB());
        }
        else {
            this.speciesBuilder = null;
        }
    }
    
    protected void setSpeciesProperties(final IAlleleBeeSpeciesBuilder beeSpecies) {
    }
    
    protected void setAlleles(final IAllele[] template) {
    }
    
    protected void registerMutations() {
    }
    
    protected boolean isNeedRegister() {
        return this.branch != null;
    }
    
    public static void doInit() {
        for (final ExtraBeeDefinition bee : values()) {
            if (bee.isNeedRegister()) {
                bee.init();
            }
        }
        for (final ExtraBeeDefinition bee : values()) {
            if (bee.isNeedRegister()) {
                bee.registerMutations();
            }
        }
        registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.WINTRY, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)BeeDefinition.CULTIVATED, 12);
        registerMutation((IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)BeeDefinition.CULTIVATED, 12);
        registerMutation((IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.CULTIVATED, 12);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.WATER, (IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.ROCK, (IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.FOREST, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.MEADOWS, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.MODEST, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.TROPICAL, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.MARSHY, (IBeeDefinition)BeeDefinition.COMMON, 15);
        registerMutation((IBeeDefinition)ExtraBeeDefinition.MARBLE, (IBeeDefinition)BeeDefinition.COMMON, (IBeeDefinition)BeeDefinition.CULTIVATED, 12);
        registerMutation((IBeeDefinition)BeeDefinition.CULTIVATED, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.SINISTER, 60).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        registerMutation((IBeeDefinition)BeeDefinition.SINISTER, (IBeeDefinition)ExtraBeeDefinition.BASALT, (IBeeDefinition)BeeDefinition.FIENDISH, 40).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
    }
    
    protected boolean isSecret() {
        return false;
    }
    
    public static void doPreInit() {
    }
    
    private void init() {
        if (this.speciesBuilder == null) {
            return;
        }
        if (this.isSecret()) {
            this.speciesBuilder.setIsSecret();
        }
        this.setSpeciesProperties((IAlleleBeeSpeciesBuilder)this.speciesBuilder);
        this.species = this.speciesBuilder.build();
        this.template = this.branch.getTemplate();
        AlleleHelper.getInstance().set(this.template, (Enum)EnumBeeChromosome.SPECIES, (IAllele)this.species);
        this.setAlleles(this.template);
        this.genome = BeeManager.beeRoot.templateAsGenome(this.template);
        BeeManager.beeRoot.registerTemplate(this.template);
    }
    
    public IBeeMutationBuilder registerMutation(final IBeeDefinition allele0, final IBeeDefinition allele1, final int chance) {
        return registerMutation(allele0.getGenome().getPrimary(), allele1.getGenome().getPrimary(), this.getTemplate(), chance);
    }
    
    public static IBeeMutationBuilder registerMutation(final IBeeDefinition allele0, final IBeeDefinition allele1, final IBeeDefinition mutation, final int chance) {
        return registerMutation(allele0.getGenome().getPrimary(), allele1.getGenome().getPrimary(), mutation.getTemplate(), chance);
    }
    
    public static IBeeMutationBuilder registerMutation(final IAlleleBeeSpecies allele0, final IAlleleBeeSpecies allele1, final IAllele[] template, final int chance) {
        Preconditions.checkNotNull((Object)allele0);
        Preconditions.checkNotNull((Object)allele1);
        Preconditions.checkNotNull((Object)template);
        return BeeManager.beeMutationFactory.createMutation(allele0, allele1, template, chance);
    }
    
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    public final IBeeGenome getGenome() {
        return this.genome;
    }
    
    public final IBee getIndividual() {
        return (IBee)new Bee(this.genome);
    }
    
    public final ItemStack getMemberStack(final EnumBeeType beeType) {
        final IBee bee = this.getIndividual();
        return BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)beeType);
    }
}
