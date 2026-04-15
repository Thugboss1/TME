// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees;

import forestry.core.ModuleCore;
import forestry.apiculture.items.EnumPropolis;
import forestry.apiculture.items.EnumPollenCluster;
import magicbees.item.types.EnumPropolisType;
import forestry.api.genetics.IAlleleFlowers;
import java.util.Set;
import java.util.Collection;
import net.minecraft.block.Block;
import java.util.HashSet;
import magicbees.bees.mutation.MoonPhaseMutationRestriction;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Items;
import forestry.api.genetics.IAlleleEffect;
import magicbees.init.AlleleRegister;
import magicbees.item.types.EnumResourceType;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import forestry.api.genetics.IMutationCondition;
import magicbees.bees.mutation.MoonPhaseMutationBonus;
import magicbees.elec332.corerepack.util.MoonPhase;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import magicbees.elec332.corerepack.compat.forestry.ForestryAlleles;
import magicbees.elec332.corerepack.compat.forestry.IGenomeTemplate;
import forestry.api.genetics.IAlleleSpeciesBuilder;
import forestry.api.genetics.AlleleManager;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IMutation;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeRoot;
import forestry.api.genetics.IAllele;
import com.google.common.base.Preconditions;
import forestry.api.apiculture.IAlleleBeeSpecies;
import magicbees.MagicBees;
import magicbees.util.MagicBeesMutationBuilder;
import magicbees.util.EnumOreResourceType;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import magicbees.util.Utils;
import forestry.apiculture.items.EnumHoneyComb;
import magicbees.item.types.EnumPollenType;
import magicbees.item.types.EnumDropType;
import magicbees.init.ItemRegister;
import net.minecraft.item.ItemStack;
import magicbees.item.types.EnumCombType;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import magicbees.elec332.corerepack.compat.forestry.bee.BeeGenomeTemplate;
import magicbees.elec332.corerepack.compat.forestry.IIndividualBranch;
import javax.annotation.Nonnull;
import org.apache.commons.lang3.text.WordUtils;
import java.util.Locale;
import java.awt.Color;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeGenome;
import magicbees.elec332.corerepack.compat.forestry.IIndividualDefinition;
import magicbees.util.IMagicBeesBranch;
import magicbees.elec332.corerepack.compat.forestry.bee.IBeeTemplate;

public enum EnumBeeSpecies implements IBeeTemplate
{
    MYSTICAL("mysticum", (IMagicBeesBranch)EnumBeeBranches.VEILED, true, new Color(11534263)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMundaneMutations();
        }
    }, 
    SORCEROUS("fascinatio", (IMagicBeesBranch)EnumBeeBranches.VEILED, true, new Color(15375002)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_HIGH);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_UP_1);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMundaneMutations();
        }
    }, 
    UNUSUAL("inusitatus", (IMagicBeesBranch)EnumBeeBranches.VEILED, true, new Color(7525217)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMundaneMutations();
        }
    }, 
    ATTUNED("similis", (IMagicBeesBranch)EnumBeeBranches.VEILED, true, new Color(34472)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_HIGH);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMundaneMutations();
        }
    }, 
    ELDRITCH("prodigiosus", (IMagicBeesBranch)EnumBeeBranches.VEILED, true, new Color(9270688)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOWER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    ESOTERIC("secretiore", (IMagicBeesBranch)EnumBeeBranches.ARCANE, true, new Color(4249)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Cultivated"), EnumBeeSpecies$6.ELDRITCH, 10);
        }
    }, 
    MYSTERIOUS("mysticus", (IMagicBeesBranch)EnumBeeBranches.ARCANE, true, new Color(7744450)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.2f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$7.ELDRITCH, EnumBeeSpecies$7.ESOTERIC, 8);
        }
    }, 
    ARCANE("arcanus", (IMagicBeesBranch)EnumBeeBranches.ARCANE, true, new Color(13779679)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
            template.setFertility(ForestryAlleles.FERTILITY_NORMAL);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_AVERAGE);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(getDrop(EnumDropType.ENCHANTED), Float.valueOf(0.09f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$8.ESOTERIC, EnumBeeSpecies$8.MYSTERIOUS, 8).addMutationCondition((IMutationCondition)new MoonPhaseMutationBonus(MoonPhase.WAXING_CRESCENT, MoonPhase.WAXING_GIBBOUS, 1.2f));
        }
    }, 
    CHARMED("larvatus", (IMagicBeesBranch)EnumBeeBranches.SUPERNATURAL, true, new Color(4779756)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OTHERWORLDLY), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Cultivated"), EnumBeeSpecies$9.ELDRITCH, 10);
        }
    }, 
    ENCHANTED("cantatus", (IMagicBeesBranch)EnumBeeBranches.SUPERNATURAL, true, new Color(1632038)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OTHERWORLDLY), Float.valueOf(0.2f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$10.ELDRITCH, EnumBeeSpecies$10.CHARMED, 8);
        }
    }, 
    SUPERNATURAL("coeleste", (IMagicBeesBranch)EnumBeeBranches.SUPERNATURAL, true, new Color(22036)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.OTHERWORLDLY), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(getPollen(EnumPollenType.UNUSUAL), Float.valueOf(0.08f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$11.CHARMED, EnumBeeSpecies$11.ENCHANTED, 8).addMutationCondition((IMutationCondition)new MoonPhaseMutationBonus(MoonPhase.WANING_GIBBOUS, MoonPhase.WANING_CRESCENT, 1.2f));
        }
    }, 
    ETHEREAL("diaphanum", (IMagicBeesBranch)EnumBeeBranches.MAGICAL, true, new Color(12204859), new Color(15726847)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTENED);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_AVERAGE);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.OTHERWORLDLY), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$12.ARCANE, EnumBeeSpecies$12.SUPERNATURAL, 7);
        }
    }, 
    WATERY("aquatilis", (IMagicBeesBranch)EnumBeeBranches.MAGICAL, true, new Color(3226718)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_UP_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setFlowerProvider(ForestryAlleles.FLOWERS_SNOW);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.WATERY), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(new ItemStack(Blocks.field_150432_aD), Float.valueOf(0.025f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$13.SUPERNATURAL, EnumBeeSpecies$13.ETHEREAL, 14).requireResource(new IBlockState[] { Blocks.field_150355_j.func_176223_P() });
        }
    }, 
    EARTHY("fictili", (IMagicBeesBranch)EnumBeeBranches.MAGICAL, true, new Color(7897645)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONG);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.EARTHY), Float.valueOf(0.25f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$14.SUPERNATURAL, EnumBeeSpecies$14.ETHEREAL, 14).requireResource((IBlockState[])Blocks.field_150336_V.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    FIREY("ardens", (IMagicBeesBranch)EnumBeeBranches.MAGICAL, true, new Color(13848857)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_DOWN_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_UP_2);
            template.setFlowerProvider(ForestryAlleles.FLOWERS_CACTI);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FIREY), Float.valueOf(0.25f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$15.SUPERNATURAL, EnumBeeSpecies$15.ETHEREAL, 14).requireResource(new IBlockState[] { Blocks.field_150353_l.func_176223_P() });
        }
    }, 
    WINDY("ventosum", (IMagicBeesBranch)EnumBeeBranches.MAGICAL, true, new Color(16776634)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
            template.setSpeed(ForestryAlleles.SPEED_FASTER);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_FASTER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.AIRY), Float.valueOf(0.25f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$16.SUPERNATURAL, EnumBeeSpecies$16.ETHEREAL, 14).requireResource("treeLeaves");
        }
    }, 
    PUPIL("disciplina", (IMagicBeesBranch)EnumBeeBranches.SCHOLARLY, true, new Color(16776960)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOWER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.PAPERY), Float.valueOf(0.2f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Monastic"), EnumBeeSpecies$17.ARCANE, 10);
        }
    }, 
    SCHOLARLY("studiosis", (IMagicBeesBranch)EnumBeeBranches.SCHOLARLY, false, new Color(7208960)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.PAPERY), Float.valueOf(0.25f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(ItemRegister.resourceItem.getStackFromType(EnumResourceType.LORE_FRAGMENT), Float.valueOf(0.15f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$18.ARCANE, EnumBeeSpecies$18.PUPIL, 8);
        }
    }, 
    SAVANT("philologus", (IMagicBeesBranch)EnumBeeBranches.SCHOLARLY, false, new Color(16752706)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_NORMAL);
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.PAPERY), Float.valueOf(0.4f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(ItemRegister.resourceItem.getStackFromType(EnumResourceType.LORE_FRAGMENT), Float.valueOf(0.4f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$19.PUPIL, EnumBeeSpecies$19.SCHOLARLY, 6);
        }
    }, 
    AWARE("sensibilis", (IMagicBeesBranch)EnumBeeBranches.SOUL, false, new Color(6198709)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$20.ETHEREAL, EnumBeeSpecies$20.ATTUNED, 10);
        }
    }, 
    SPIRIT("larva", (IMagicBeesBranch)EnumBeeBranches.SOUL, true, new Color(11703883)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTENED);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.22f));
            speciesBuilder.addSpecialty(getComb(EnumCombType.SOUL), Float.valueOf(0.16f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$21.ETHEREAL, EnumBeeSpecies$21.AWARE, 8);
            this.registerMutation(EnumBeeSpecies$21.ATTUNED, EnumBeeSpecies$21.AWARE, 8);
        }
    }, 
    SOUL("anima", (IMagicBeesBranch)EnumBeeBranches.SOUL, false, new Color(8214811)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_NORMAL);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.28f));
            speciesBuilder.addSpecialty(getComb(EnumCombType.SOUL), Float.valueOf(0.2f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$22.AWARE, EnumBeeSpecies$22.SPIRIT, 7);
        }
    }, 
    SKULKING("malevolens", (IMagicBeesBranch)EnumBeeBranches.SKULKING, true, new Color(5392423)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setIsSecret();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Modest"), EnumBeeSpecies$23.ELDRITCH, 12);
        }
    }, 
    GHASTLY("pallens", (IMagicBeesBranch)EnumBeeBranches.SKULKING, false, new Color(13421806), new Color(12552060)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnGhast);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setIsSecret();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.08f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151073_bk), Float.valueOf(0.099f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$24.BATTY, EnumBeeSpecies$24.ETHEREAL, 9);
        }
    }, 
    SPIDERY("araneolus", (IMagicBeesBranch)EnumBeeBranches.SKULKING, true, new Color(8947848), new Color(2236962)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGER);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnSpider);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setIsSecret();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.13f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151007_F), Float.valueOf(0.08f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151070_bp), Float.valueOf(0.08f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Tropical"), EnumBeeSpecies$25.SKULKING, 10);
        }
    }, 
    SMOULDERING("flagrantia", (IMagicBeesBranch)EnumBeeBranches.SKULKING, false, new Color(16762695), new Color(15369028)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnBlaze);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HELLISH);
            speciesBuilder.setIsSecret();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151072_bj), Float.valueOf(0.05f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$26.GHASTLY, EnumBeeSpecies$26.HATEFUL, 7).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    BRAINY("cerebrum", (IMagicBeesBranch)EnumBeeBranches.SKULKING, true, new Color(8650608)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnZombie);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setIsSecret();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151078_bh), Float.valueOf(0.06f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(BeeIntegrationInterface.zombieBrain, Float.valueOf(0.2f));
            }
        }
        
        @Override
        public void registerMutations() {
            EnumBeeSpecies second;
            int chance;
            if (EnumBeeBranches.THAUMIC.enabled()) {
                second = EnumBeeSpecies$27.PUPIL;
                chance = 9;
            }
            else {
                second = EnumBeeSpecies$27.MUTABLE;
                chance = 14;
            }
            this.registerMutation(EnumBeeSpecies$27.SKULKING, second, chance);
        }
    }, 
    BIGBAD("magnumalum", (IMagicBeesBranch)EnumBeeBranches.SKULKING, true, new Color(11088971), new Color(4535606)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnWolf);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setNocturnal();
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.18f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151082_bd), Float.valueOf(0.12f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151076_bf), Float.valueOf(0.12f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$28.SKULKING, EnumBeeSpecies$28.MYSTERIOUS, 7).addMutationCondition((IMutationCondition)new MoonPhaseMutationRestriction(MoonPhase.FULL));
        }
    }, 
    CHICKEN("pullus", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(16711680), new Color(13882323)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setEffect((IAlleleEffect)AlleleRegister.spawnChicken);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.23f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151008_G), Float.valueOf(0.08f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151110_aK), Float.valueOf(0.08f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(BeeIntegrationInterface.nuggetChicken, Float.valueOf(0.7f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Common"), EnumBeeSpecies$29.SKULKING, 12).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.FOREST });
        }
    }, 
    BEEF("bubulae", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(12040119), new Color(4141092)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setEffect((IAlleleEffect)AlleleRegister.spawnCow);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151116_aA), Float.valueOf(0.165f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(BeeIntegrationInterface.nuggetBeef, Float.valueOf(0.7f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Common"), EnumBeeSpecies$30.SKULKING, 12).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.PLAINS });
        }
    }, 
    PORK("porcina", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(15838892), new Color(14648443)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setEffect((IAlleleEffect)AlleleRegister.spawnPig);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151172_bF), Float.valueOf(0.165f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(BeeIntegrationInterface.nuggetPork, Float.valueOf(0.7f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Common"), EnumBeeSpecies$31.SKULKING, 12).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.MOUNTAIN, BiomeDictionary.Type.HILLS });
        }
    }, 
    BATTY("chiroptera", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(5982251), new Color(2562831)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTerritory(ForestryAlleles.TERRITORY_LARGE);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnBats);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151007_F), Float.valueOf(1.0E-5f));
            if (Loader.isModLoaded("thaumcraft")) {
                speciesBuilder.addSpecialty(new ItemStack(Items.field_151016_H), Float.valueOf(0.33f));
            }
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$32.SKULKING, EnumBeeSpecies$32.WINDY, 9);
        }
    }, 
    SHEEPISH("balans", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(16250871), new Color(13290186)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnSheep);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(new ItemStack(Blocks.field_150325_L), Float.valueOf(0.16f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151015_O), Float.valueOf(0.24f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$33.PORK, EnumBeeSpecies$33.SKULKING, 13).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.PLAINS });
        }
    }, 
    HORSE("equus", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(9462576), new Color(8080923)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_FASTEST);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnHorse);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151116_aA), Float.valueOf(0.24f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151034_e), Float.valueOf(0.38f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$34.BEEF, EnumBeeSpecies$34.SHEEPISH, 12).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.PLAINS });
        }
    }, 
    CATTY("feline", (IMagicBeesBranch)EnumBeeBranches.FLESHY, true, new Color(15525508), new Color(5651492)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_3);
            template.setEffect((IAlleleEffect)AlleleRegister.spawnCat);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.25f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151115_aP), Float.valueOf(0.24f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$35.CHICKEN, EnumBeeSpecies$35.SPIDERY, 15).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.JUNGLE });
        }
    }, 
    TIMELY("gallifreis", (IMagicBeesBranch)EnumBeeBranches.TIME, true, new Color(13021062)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_ELONGATED);
            template.setEffect((IAlleleEffect)AlleleRegister.effectSlowSpeed);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.TEMPORAL), Float.valueOf(0.16f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Imperial"), EnumBeeSpecies$36.ETHEREAL, 8);
        }
    }, 
    LORDLY("rassilonis", (IMagicBeesBranch)EnumBeeBranches.TIME, false, new Color(13021062), new Color(9306643)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONG);
            template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectDrunkard"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.TEMPORAL), Float.valueOf(0.19f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Imperial"), EnumBeeSpecies$37.TIMELY, 8);
        }
    }, 
    DOCTORAL("medicus qui", (IMagicBeesBranch)EnumBeeBranches.TIME, false, new Color(14542332), new Color(4943500)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_3);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGE);
            template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGEST);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectHeroic"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.TEMPORAL), Float.valueOf(0.24f));
            speciesBuilder.addSpecialty(new ItemStack((Item)ItemRegister.jellyBaby), Float.valueOf(0.078f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$38.TIMELY, EnumBeeSpecies$38.LORDLY, 7);
        }
    }, 
    INFERNAL("infernales", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, true, new Color(16718876)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.12f));
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    HATEFUL("odibilis", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(14352603)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_ELONGATED);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGER);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectMisanthrope"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$40.INFERNAL, EnumBeeSpecies$40.ELDRITCH, 9).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    SPITEFUL("maligna", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(6278144)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONG);
            template.setSpeed(ForestryAlleles.SPEED_NORMAL);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGER);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectMisanthrope"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.23f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$41.INFERNAL, EnumBeeSpecies$41.HATEFUL, 7).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    WITHERING("vietus", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(5987163)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTerritory(ForestryAlleles.TERRITORY_LARGEST);
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setEffect((IAlleleEffect)AlleleRegister.effectWithering);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addSpecialty(ItemRegister.resourceItem.getStackFromType(EnumResourceType.SKULL_CHIP), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Demonic"), EnumBeeSpecies$42.SPITEFUL, 6).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
    }, 
    OBLIVION("oblivioni", (IMagicBeesBranch)EnumBeeBranches.EXTRINSIC, false, new Color(14009317)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_MAXIMUM);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FORGOTTEN), Float.valueOf(0.14f));
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    NAMELESS("sine nomine", (IMagicBeesBranch)EnumBeeBranches.EXTRINSIC, true, new Color(9217995)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_HIGH);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FORGOTTEN), Float.valueOf(0.19f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$44.ETHEREAL, EnumBeeSpecies$44.OBLIVION, 10);
        }
    }, 
    ABANDONED("reliquit", (IMagicBeesBranch)EnumBeeBranches.EXTRINSIC, true, new Color(12962700)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_ELONGATED);
            template.setFertility(ForestryAlleles.FERTILITY_NORMAL);
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectRepulsion"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FORGOTTEN), Float.valueOf(0.24f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$45.OBLIVION, EnumBeeSpecies$45.NAMELESS, 8);
        }
    }, 
    FORLORN("perditus", (IMagicBeesBranch)EnumBeeBranches.EXTRINSIC, false, new Color(13346956)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGEST);
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectRepulsion"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.FORGOTTEN), Float.valueOf(0.3f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$46.NAMELESS, EnumBeeSpecies$46.ABANDONED, 6);
        }
    }, 
    DRACONIC("draconic", (IMagicBeesBranch)EnumBeeBranches.EXTRINSIC, false, new Color(10442413), new Color(5913442)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGEST);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectMisanthrope"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(ItemRegister.resourceItem.getStackFromType(EnumResourceType.DRAGON_DUST), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Imperial"), EnumBeeSpecies$47.ABANDONED, 6).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.END });
        }
    }, 
    MUTABLE("mutable", (IMagicBeesBranch)EnumBeeBranches.TRANSMUTING, false, new Color(14398028), new Color(14734758)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.PARCHED), Float.valueOf(0.3f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$48.UNUSUAL, EnumBeeSpecies$48.ELDRITCH, 12);
        }
    }, 
    TRANSMUTING("transmuting", (IMagicBeesBranch)EnumBeeBranches.TRANSMUTING, false, new Color(14398028), new Color(10670808)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setEffect((IAlleleEffect)AlleleRegister.effectTransmuting);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.PARCHED), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.3f));
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.SILKY), Float.valueOf(0.05f));
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.SIMMERING), Float.valueOf(0.05f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$49.UNUSUAL, EnumBeeSpecies$49.MUTABLE, 9);
        }
    }, 
    CRUMBLING("crumbling", (IMagicBeesBranch)EnumBeeBranches.TRANSMUTING, false, new Color(14398028), new Color(14394532)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setEffect((IAlleleEffect)AlleleRegister.effectCrumbling);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.PARCHED), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.3f));
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.POWDERY), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.COCOA), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$50.UNUSUAL, EnumBeeSpecies$50.MUTABLE, 9);
        }
    }, 
    INVISIBLE("invisible", (IMagicBeesBranch)EnumBeeBranches.VEILED, false, new Color(16764159), new Color(16764159)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTEST);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_UP_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setEffect((IAlleleEffect)AlleleRegister.effectInvisibility);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.35f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$51.MYSTICAL, EnumBeeSpecies$51.MUTABLE, 15);
        }
    }, 
    IRON("ferrus", (IMagicBeesBranch)EnumBeeBranches.METALLIC, true, new Color(6842472), new Color(15329769)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.IRON, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Common"), EnumBeeSpecies.getForestrySpecies("Industrious"), 12).requireResource(EnumOreResourceType.IRON);
        }
    }, 
    GOLD("aurum", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(6834945), new Color(16776971)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            this.addOreProduct(EnumOreResourceType.GOLD, speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            final EnumBeeSpecies bee1 = EnumBeeSpecies$53.LEAD.isActive() ? EnumBeeSpecies$53.LEAD : EnumBeeSpecies$53.IRON;
            final IAlleleBeeSpecies bee2 = EnumBeeSpecies.getForestrySpecies("Imperial");
            this.registerMutation(bee2, bee1, 8).requireResource(EnumOreResourceType.GOLD);
        }
    }, 
    COPPER("aercus", (IMagicBeesBranch)EnumBeeBranches.METALLIC, true, new Color(6834945), new Color(16762906)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.COPPER, speciesBuilder, 0.2f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Industrious"), EnumBeeSpecies.getForestrySpecies("Meadows"), 12).requireResource(EnumOreResourceType.COPPER);
        }
    }, 
    TIN("stannum", (IMagicBeesBranch)EnumBeeBranches.METALLIC, true, new Color(4086125), new Color(10926795)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.TIN, speciesBuilder, 0.2f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Industrious"), EnumBeeSpecies.getForestrySpecies("Forest"), 12).requireResource(EnumOreResourceType.TIN);
        }
    }, 
    SILVER("argenteus", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(7634049), new Color(9879492)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.SILVER, speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Imperial"), EnumBeeSpecies.getForestrySpecies("Modest"), 8).requireResource(EnumOreResourceType.SILVER);
        }
    }, 
    LEAD("plumbeus", (IMagicBeesBranch)EnumBeeBranches.METALLIC, true, new Color(9879492), new Color(9546227)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.LEAD, speciesBuilder, 0.17f);
        }
        
        @Override
        public void registerMutations() {
            final EnumBeeSpecies bee2 = EnumBeeSpecies$57.TIN.isActive() ? EnumBeeSpecies$57.TIN : (EnumBeeSpecies$57.COPPER.isActive() ? EnumBeeSpecies$57.COPPER : EnumBeeSpecies$57.IRON);
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Common"), bee2, 10).requireResource(EnumOreResourceType.LEAD);
        }
    }, 
    ALUMINIUM("aluminium", (IMagicBeesBranch)EnumBeeBranches.METALLIC, true, new Color(15592941), new Color(7763574)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.ALUMINIUM, speciesBuilder, 0.2f);
        }
        
        @Override
        public void registerMutations() {
            final Set<IBlockState> acceptedBlockStates = new HashSet<IBlockState>();
            for (final String oreDictName : new String[] { "blockAluminium", "blockAluminum" }) {
                for (final ItemStack ore : OreDictionary.getOres(oreDictName)) {
                    if (!ore.func_190926_b()) {
                        final Item oreItem = ore.func_77973_b();
                        final Block oreBlock = Block.func_149634_a(oreItem);
                        if (oreBlock == Blocks.field_150350_a) {
                            continue;
                        }
                        acceptedBlockStates.addAll((Collection<? extends IBlockState>)oreBlock.func_176194_O().func_177619_a());
                    }
                }
            }
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Industrious"), EnumBeeSpecies.getForestrySpecies("Cultivated"), 10).requireResource((IBlockState[])acceptedBlockStates.toArray(new IBlockState[0]));
        }
    }, 
    ARDITE("aurantiaco", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(7471104), new Color(16752128)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            this.addOreProduct(EnumOreResourceType.ARDITE, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Industrious"), EnumBeeSpecies$59.INFERNAL, 9).requireResource(EnumOreResourceType.ARDITE);
        }
    }, 
    COBALT("caeruleo", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(206431), new Color(5876463)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            this.addOreProduct(EnumOreResourceType.COBALT, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Imperial"), EnumBeeSpecies$60.INFERNAL, 11).requireResource(EnumOreResourceType.COBALT);
        }
    }, 
    MANYULLYN("manahmanah", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(4726125), new Color(12423921)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.setHasEffect();
            this.addOreProduct(EnumOreResourceType.MANYULLYN, speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$61.ARDITE, EnumBeeSpecies$61.COBALT, 9).requireResource(EnumOreResourceType.MANYULLYN);
        }
    }, 
    OSMIUM("hyacintho", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(3623771), new Color(7109513)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.OSMIUM, speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            final IAlleleBeeSpecies bee1 = EnumBeeSpecies$62.SILVER.isActive() ? EnumBeeSpecies$62.SILVER.getSpecies() : EnumBeeSpecies.getForestrySpecies("Imperial");
            final EnumBeeSpecies bee2 = EnumBeeSpecies$62.COBALT.isActive() ? EnumBeeSpecies$62.COBALT : EnumBeeSpecies$62.INFERNAL;
            this.registerMutation(bee1, bee2, 11).requireResource(EnumOreResourceType.OSMIUM);
        }
    }, 
    ELECTRUM("electrum", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(962425)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            this.addOreProduct(EnumOreResourceType.ELECTRUM, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$63.SILVER, EnumBeeSpecies$63.GOLD, 10).requireResource(EnumOreResourceType.ELECTRUM);
        }
    }, 
    PLATINUM("platinum", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(10414071)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTENether(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.PLATINUM, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$64.NICKEL, EnumBeeSpecies$64.INVAR, 10).requireResource(EnumOreResourceType.PLATINUM);
        }
    }, 
    NICKEL("nickel", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(11848073)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.NICKEL, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$65.IRON, EnumBeeSpecies$65.ESOTERIC, 14).requireResource(EnumOreResourceType.NICKEL);
        }
    }, 
    INVAR("invar", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(13493153)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTENether(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            this.addOreProduct(EnumOreResourceType.INVAR, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$66.IRON, EnumBeeSpecies$66.NICKEL, 14).requireResource(EnumOreResourceType.INVAR);
        }
    }, 
    BRONZE("bronze", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(11889927)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.BRONZE, speciesBuilder, 0.18f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$67.TIN, EnumBeeSpecies$67.COPPER, 12).requireResource(EnumOreResourceType.BRONZE);
        }
    }, 
    DIAMOND("diamond", (IMagicBeesBranch)EnumBeeBranches.GEM, false, new Color(2135425), new Color(9303523)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.DIAMOND, speciesBuilder, 0.06f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Austere"), EnumBeeSpecies$68.GOLD, 7).requireResource(EnumOreResourceType.DIAMOND);
        }
    }, 
    EMERALD("prasinus", (IMagicBeesBranch)EnumBeeBranches.GEM, false, new Color(21248), new Color(1564002)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.EMERALD, speciesBuilder, 0.04f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Austere"), EnumBeeSpecies$69.SILVER.isActive() ? EnumBeeSpecies$69.SILVER.getSpecies() : EnumBeeSpecies.getForestrySpecies("Imperial"), 6).requireResource(EnumOreResourceType.EMERALD);
        }
    }, 
    APATITE("apatite", (IMagicBeesBranch)EnumBeeBranches.GEM, false, new Color(3057644), new Color(7505)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_NORMAL);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_NORMAL);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.APATITE, speciesBuilder, 0.1f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Rural"), EnumBeeSpecies$70.COPPER, 12).requireResource(EnumOreResourceType.APATITE);
        }
    }, 
    SILICON("siliconisque", (IMagicBeesBranch)EnumBeeBranches.GEM, false, new Color(11379367), new Color(7562869)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGER);
            template.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.SILICON, speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$71.AE_SKYSTONE.isActive() ? EnumBeeSpecies$71.AE_SKYSTONE : EnumBeeSpecies$71.EARTHY, EnumBeeSpecies$71.IRON, 17);
        }
    }, 
    CERTUS("alia cristallum", (IMagicBeesBranch)EnumBeeBranches.GEM, true, new Color(9684991), new Color(10926279)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOWER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.CERTUS, speciesBuilder, 0.08f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$72.SILICON.isActive() ? EnumBeeSpecies$72.SILICON : EnumBeeSpecies$72.IRON, EnumBeeSpecies$72.AE_SKYSTONE.isActive() ? EnumBeeSpecies$72.AE_SKYSTONE : EnumBeeSpecies$72.EARTHY, 17);
        }
    }, 
    FLUIX("alia cristallum", (IMagicBeesBranch)EnumBeeBranches.GEM, true, new Color(16540574), new Color(5457815)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOWEST);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            this.addOreProduct(EnumOreResourceType.FLUIX, speciesBuilder, 0.06f);
        }
        
        @Override
        public void registerMutations() {
            final EnumBeeSpecies beeA = EnumBeeSpecies$73.CERTUS.isActive() ? EnumBeeSpecies$73.CERTUS : (EnumBeeSpecies$73.SILICON.isActive() ? EnumBeeSpecies$73.SILICON : EnumBeeSpecies$73.IRON);
            final EnumBeeSpecies beeB = EnumBeeSpecies$73.AE_SKYSTONE.isActive() ? EnumBeeSpecies$73.AE_SKYSTONE : EnumBeeSpecies$73.EARTHY;
            this.registerMutation(beeA, beeB, 17);
        }
    }, 
    TE_BLIZZY("blizzard", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(29636), new Color(16743462)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTEEnd(template);
            template.setFlowerProvider(ForestryAlleles.FLOWERS_SNOW);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectGlacial"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.COLD);
            speciesBuilder.setHumidity(EnumHumidity.NORMAL);
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.FROZEN), Float.valueOf(0.1f));
            this.addRequiredOreDictSpeciality("dustBlizz", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Wintry"), EnumBeeSpecies$74.SKULKING, 12);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_GELID("cyro", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, true, new Color(4894711), new Color(16743462)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$75.TE_BLIZZY.modifyGenomeTemplate(template);
            template.setEffect(BeeIntegrationInterface.effectSpawnBlizz);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setTemperature(EnumTemperature.COLD);
            speciesBuilder.setHumidity(EnumHumidity.NORMAL);
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.FROZEN), Float.valueOf(0.1f));
            this.addRequiredOreDictSpeciality("dustCryotheum", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Icy"), EnumBeeSpecies$75.TE_BLIZZY, 8);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_DANTE("inferno", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(16231498), new Color(16743462)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTENether(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HELLISH);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151065_br), Float.valueOf(0.05f));
            this.addRequiredOreDictSpeciality("dustSulfur", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Austere"), EnumBeeSpecies$76.SMOULDERING, 12).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_PYRO("pyromania", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, true, new Color(16421644), new Color(16743462)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTEEnd(template);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectIgnition"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setTemperature(EnumTemperature.HELLISH);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.MOLTEN), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151065_br), Float.valueOf(0.05f));
            this.addRequiredOreDictSpeciality("dustPyrotheum", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$77.TE_DANTE, EnumBeeSpecies$77.TE_COAL, 8).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.NETHER });
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_SHOCKING("horrendum", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(12975910), new Color(16313856)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTEEnd(template);
            template.setSpeed(ForestryAlleles.SPEED_FAST);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.NORMAL);
            speciesBuilder.setHumidity(EnumHumidity.NORMAL);
            speciesBuilder.addProduct(getComb(EnumCombType.AIRY), Float.valueOf(0.16f));
            this.addRequiredOreDictSpeciality("dustBlitz", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$78.SMOULDERING, EnumBeeSpecies$78.WINDY, 12);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_AMPED("concitatus", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, false, new Color(9109503), new Color(15525488)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$79.TE_SHOCKING.modifyGenomeTemplate(template);
            template.setEffect(BeeIntegrationInterface.effectSpawnBlitz);
            template.setSpeed(AlleleRegister.speedBlinding);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setTemperature(EnumTemperature.NORMAL);
            speciesBuilder.setHumidity(EnumHumidity.NORMAL);
            speciesBuilder.addProduct(getComb(EnumCombType.AIRY), Float.valueOf(0.29f));
            this.addRequiredOreDictSpeciality("dustAerotheum", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$79.TE_SHOCKING, EnumBeeSpecies$79.WINDY, 8);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_GROUNDED("tellus", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, true, new Color(13550017), new Color(8546151)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTEEnd(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.EARTHY), Float.valueOf(0.16f));
            this.addRequiredOreDictSpeciality("dustBasalz", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$80.SMOULDERING, EnumBeeSpecies$80.EARTHY, 12);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_ROCKING("saxsous", (IMagicBeesBranch)EnumBeeBranches.ABOMINABLE, true, new Color(9961472), new Color(11247003)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$81.TE_GROUNDED.modifyGenomeTemplate(template);
            template.setSpeed(ForestryAlleles.SPEED_FASTER);
            template.setEffect(BeeIntegrationInterface.effectSpawnBasalz);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.EARTHY), Float.valueOf(0.29f));
            this.addRequiredOreDictSpeciality("dustPetrotheum", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$81.TE_GROUNDED, EnumBeeSpecies$81.EARTHY, 9);
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thermalfoundation");
        }
    }, 
    TE_COAL("carbonis", (IMagicBeesBranch)EnumBeeBranches.THERMAL, false, new Color(3026221)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.HONEY), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TE_CARBON), Float.valueOf(0.5f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151044_h), Float.valueOf(0.05f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$82.SPITEFUL, EnumBeeSpecies$82.TIN, 12).requireResource(new IBlockState[] { Blocks.field_150365_q.func_176223_P() });
        }
    }, 
    TE_DESTABILIZED("electric", (IMagicBeesBranch)EnumBeeBranches.THERMAL, false, new Color(6160899)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TE_DESTABILIZED), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151137_ax), Float.valueOf(0.05f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Industrious"), EnumBeeSpecies$83.SPITEFUL, 12).requireResource(new IBlockState[] { Blocks.field_150450_ax.func_176223_P() });
        }
    }, 
    TE_LUX("lux", (IMagicBeesBranch)EnumBeeBranches.THERMAL, false, new Color(15858313)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTENether(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.OCCULT), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TE_LUX), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$84.SMOULDERING, EnumBeeSpecies$84.INFERNAL, 12).requireResource(new IBlockState[] { Blocks.field_150426_aN.func_176223_P() });
        }
    }, 
    TE_WINSOME("cuniculus", (IMagicBeesBranch)EnumBeeBranches.THERMAL, false, new Color(617319)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.FURTIVE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TE_ENDEARING), Float.valueOf(0.1f));
            this.addRequiredOreDictSpeciality("dustPlatinum", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$85.PLATINUM, EnumBeeSpecies$85.OBLIVION, 12);
        }
    }, 
    TE_ENDEARING("cognito", (IMagicBeesBranch)EnumBeeBranches.THERMAL, true, new Color(433815)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTEEnd(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.MYSTERIOUS), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TE_ENDEARING), Float.valueOf(0.05f));
            speciesBuilder.addSpecialty(new ItemStack(Items.field_151079_bi), Float.valueOf(0.05f));
            this.addRequiredOreDictSpeciality("nuggetEnderium", speciesBuilder, 0.09f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$86.TE_WINSOME, EnumBeeSpecies$86.TE_COAL, 8).requireResource("blockEnderium");
        }
    }, 
    RSA_FLUXED("Thermametallic electroflux", (IMagicBeesBranch)EnumBeeBranches.THERMAL, false, new Color(10356237)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            BeeIntegrationInterface.getTemplateTENether(template);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.HONEY), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(BeeIntegrationInterface.itemRSAFluxedElectrumNugget.func_77946_l(), Float.valueOf(0.09f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$87.ELECTRUM, EnumBeeSpecies$87.TE_DESTABILIZED, 10).requireResource("blockElectrumFlux");
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("redstonearsenal");
        }
    }, 
    BOT_ROOTED("truncus", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, true, new Color(43008)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies.getForestrySpecies("Forest"), EnumBeeSpecies$88.ELDRITCH, 15).requireResource(new IBlockState[] { BeeIntegrationInterface.livingWood });
        }
    }, 
    BOT_BOTANIC("botanica", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, true, new Color(9750113)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowersBotania);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.1f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.05f));
            BeeIntegrationInterface.addPetals(speciesBuilder, 0.01f);
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    BOT_BLOSSOM("viridis", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, false, new Color(10797459)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$90.BOT_BOTANIC.modifyGenomeTemplate(template);
            template.setFertility(ForestryAlleles.FERTILITY_MAXIMUM);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_FASTER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.2f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.05f));
            BeeIntegrationInterface.addPetals(speciesBuilder, 0.04f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$90.BOT_BOTANIC, EnumBeeSpecies$90.EARTHY, 12);
        }
    }, 
    BOT_FLORAL("florens", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, true, new Color(2742298)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$91.BOT_BLOSSOM.modifyGenomeTemplate(template);
            template.setFertility(ForestryAlleles.FERTILITY_HIGH);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_MAXIMUM);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.MUNDANE), Float.valueOf(0.25f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.05f));
            BeeIntegrationInterface.addPetals(speciesBuilder, 0.16f);
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$91.BOT_BOTANIC, EnumBeeSpecies$91.BOT_BLOSSOM, 8);
        }
    }, 
    BOT_VAZBEE("vazbii", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, false, new Color(16739228)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$92.BOT_FLORAL.modifyGenomeTemplate(template);
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.SOUL), Float.valueOf(0.05f));
            speciesBuilder.addProduct(new ItemStack(Items.field_151100_aR, 1, 9), Float.valueOf(0.2f));
            speciesBuilder.addProduct(new ItemStack(Blocks.field_150325_L, 1, 9), Float.valueOf(0.02f));
            speciesBuilder.addProduct(new ItemStack((Block)Blocks.field_150328_O), Float.valueOf(0.06f));
            speciesBuilder.addProduct(getComb(EnumCombType.TRANSMUTED), Float.valueOf(0.15f));
            if (BeeIntegrationInterface.itemPastureSeed == null) {
                return;
            }
            for (int i = 0; i < BeeIntegrationInterface.seedTypes; ++i) {
                speciesBuilder.addSpecialty(new ItemStack(BeeIntegrationInterface.itemPastureSeed, 1, i), Float.valueOf(0.04f));
            }
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    BOT_SOMNOLENT("soporatus", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, true, new Color(2717894)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowersBotania);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_UP_2);
            template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setSpeed(ForestryAlleles.SPEED_SLOWEST);
            template.setEffect((IAlleleEffect)AlleleRegister.effectSlowSpeed);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setNocturnal();
            speciesBuilder.addProduct(getComb(EnumCombType.WATERY), Float.valueOf(0.08f));
            speciesBuilder.addProduct(getComb(EnumCombType.SOUL), Float.valueOf(0.15f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$93.BOT_ROOTED, EnumBeeSpecies$93.WATERY, 16).requireNight();
        }
    }, 
    BOT_DREAMING("somnior", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, true, new Color(1193046)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$94.BOT_SOMNOLENT.modifyGenomeTemplate(template);
            template.setSpeed(ForestryAlleles.SPEED_NORMAL);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setNocturnal();
            speciesBuilder.addProduct(getComb(EnumCombType.WATERY), Float.valueOf(0.16f));
            speciesBuilder.addProduct(getComb(EnumCombType.SOUL), Float.valueOf(0.33f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$94.WINDY, EnumBeeSpecies$94.BOT_SOMNOLENT, 8).requireNight();
        }
    }, 
    BOT_ALFHEIM("alfheimis", (IMagicBeesBranch)EnumBeeBranches.BOTANICAL, false, new Color(-1), new Color(-1)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            EnumBeeSpecies$95.BOT_DREAMING.modifyGenomeTemplate(template);
            template.setEffect(BeeIntegrationInterface.effectDreaming);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            Utils.setSecret((IAlleleSpeciesBuilder)speciesBuilder);
            speciesBuilder.addProduct(getComb(EnumCombType.OTHERWORLDLY), Float.valueOf(0.28f));
        }
        
        @Override
        public void registerMutations() {
        }
    }, 
    TC_AIR("aether", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(14276150)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_FASTEST);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTENED);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGEST);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_MAXIMUM);
            template.setEffect((IAlleleEffect)AlleleRegister.effectMoveSpeed);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.TC_AIR), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.AIR), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$96.WINDY, EnumBeeSpecies$96.WINDY, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCAirShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_FIRE("praefervidus", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(15010571)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_FASTER);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_NORMAL);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_DOWN_3);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_UP_2);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectIgnition"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.TC_FIRE), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.FIRE), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$97.FIREY, EnumBeeSpecies$97.FIREY, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCFireShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_WATER("umidus", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(3592153)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_FAST);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONG);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_DOWN_2);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGE);
            template.setEffect((IAlleleEffect)AlleleRegister.effectCleansing);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.setHumidity(EnumHumidity.DAMP);
            speciesBuilder.addProduct(getComb(EnumCombType.TC_WATER), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.WATER), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$98.WATERY, EnumBeeSpecies$98.WATERY, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCWaterShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_EARTH("sordida", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(20736)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGER);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_DOWN_1);
            template.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_FASTEST);
            template.setEffect((IAlleleEffect)AlleleRegister.effectDigSpeed);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.TC_EARTH), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.EARTH), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$99.EARTHY, EnumBeeSpecies$99.EARTHY, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCEarthShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_ORDER("ordinatus", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(11154172)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_NORMAL);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_NORMAL);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.TC_ORDER), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.ORDER), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$100.ETHEREAL, EnumBeeSpecies$100.ARCANE, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCOrderShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_ENTROPY("tenebrarum", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(13421772)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFertility(ForestryAlleles.FERTILITY_NORMAL);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.TC_ENTROPY), Float.valueOf(0.2f));
            speciesBuilder.addSpecialty(ItemRegister.propolisItem.getStackFromType(EnumPropolisType.ENTROPY), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$101.ARCANE, EnumBeeSpecies$101.SUPERNATURAL, 8).requireResource((IBlockState[])BeeIntegrationInterface.blockTCEntropyShard.func_176194_O().func_177619_a().toArray((Object[])new IBlockState[0]));
        }
    }, 
    TC_VIS("arcanus saecula", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(19609), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setSpeed(ForestryAlleles.SPEED_SLOW);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_SLOWER);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.1f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$102.ETHEREAL, EnumBeeSpecies$102.INFERNAL, 9).addMutationCondition((IMutationCondition)new MoonPhaseMutationRestriction(MoonPhase.WAXING_HALF, MoonPhase.WANING_HALF));
        }
    }, 
    TC_REJUVENATING("arcanus vitae", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(9556185), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setEffect(BeeIntegrationInterface.effectVisRecharge);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.18f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$103.ATTUNED, EnumBeeSpecies$103.TC_VIS, 8);
        }
    }, 
    TC_EMPOWERING("tractus", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, true, new Color(9895868), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setEffect(BeeIntegrationInterface.effectNodeEmpower);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.14f));
            speciesBuilder.addProduct(new ItemStack((Item)Utils.getApicultureItems().pollenCluster, 1, EnumPollenCluster.CRYSTALLINE.ordinal()), Float.valueOf(0.2f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$104.TC_VIS, EnumBeeSpecies$104.TC_REJUVENATING, 5).addMutationCondition((IMutationCondition)new MoonPhaseMutationBonus(MoonPhase.FULL, MoonPhase.FULL, 1.322f));
        }
    }, 
    TC_NEXUS("nexi", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(1421231), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_1);
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setEffect(BeeIntegrationInterface.effectNodeRepair);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setHasEffect();
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.25f));
            speciesBuilder.addProduct(new ItemStack((Item)Utils.getApicultureItems().pollenCluster, 1, EnumPollenCluster.CRYSTALLINE.ordinal()), Float.valueOf(0.2f));
            speciesBuilder.addProduct(getComb(EnumCombType.TEMPORAL), Float.valueOf(0.12f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$105.TC_REJUVENATING, EnumBeeSpecies$105.TC_EMPOWERING, 9).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.MAGICAL }).addMutationCondition((IMutationCondition)BeeIntegrationInterface.TCVisMutationRequirement.apply(350));
        }
    }, 
    TC_TAINT("arcanus labe", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(9516906), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setEffect(BeeIntegrationInterface.effectNodeConversionTaint);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.14f));
            speciesBuilder.addProduct(new ItemStack((Item)Utils.getApicultureItems().propolis, 1, EnumPropolis.STICKY.ordinal()), Float.valueOf(0.213f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$106.TRANSMUTING, EnumBeeSpecies$106.TC_EMPOWERING, 11).addMutationCondition((IMutationCondition)new MoonPhaseMutationRestriction(MoonPhase.NEW, MoonPhase.NEW));
        }
    }, 
    TC_PURE("arcanus puritatem", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(14827365), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_AVERAGE);
            template.setEffect(BeeIntegrationInterface.effectNodeConversionPure);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.16f));
            speciesBuilder.addProduct(getComb(EnumCombType.SOUL), Float.valueOf(0.19f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$107.TRANSMUTING, EnumBeeSpecies$107.TC_REJUVENATING, 8).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.MAGICAL }).addMutationCondition((IMutationCondition)new MoonPhaseMutationRestriction(MoonPhase.NEW, MoonPhase.NEW));
        }
    }, 
    TC_HUNGRY("omnique", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(14460386), new Color(6774481)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowerAuraNode);
            template.setTerritory(ForestryAlleles.TERRITORY_LARGEST);
            template.setEffect(BeeIntegrationInterface.effectNodeConversionHungry);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getComb(EnumCombType.INTELLECT), Float.valueOf(0.28f));
            speciesBuilder.addProduct(getComb(EnumCombType.TEMPORAL), Float.valueOf(0.195f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$108.BIGBAD, EnumBeeSpecies$108.TC_TAINT, 15);
        }
    }, 
    TC_WISPY("umbrabilis", (IMagicBeesBranch)EnumBeeBranches.THAUMIC, false, new Color(10270933), new Color(14766646)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_FAST);
            template.setFloweringSpeed(ForestryAlleles.FLOWERING_FASTER);
            template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            template.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
            template.setFlowerProvider((IAlleleFlowers)BeeIntegrationInterface.flowersThaumcraft);
            template.setEffect(BeeIntegrationInterface.effectSpawnWhisp);
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.SILKY), Float.valueOf(0.22f));
            speciesBuilder.addSpecialty(ModuleCore.getItems().craftingMaterial.getSilkWisp().func_77946_l(), Float.valueOf(0.4f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$109.ETHEREAL, EnumBeeSpecies$109.GHASTLY, 9).addMutationCondition((IMutationCondition)new MoonPhaseMutationRestriction(MoonPhase.WANING_CRESCENT, MoonPhase.WAXING_CRESCENT));
        }
    }, 
    TC_VOID("obscurus", (IMagicBeesBranch)EnumBeeBranches.METALLIC, false, new Color(1575465), new Color(4926068)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setSpeed(ForestryAlleles.SPEED_SLOWEST);
            template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_UP_1);
            template.setFlowerProvider(ForestryAlleles.FLOWERS_VANILLA);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectGlacial"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.ICY);
            speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.HONEY), Float.valueOf(0.1f));
            speciesBuilder.addSpecialty(BeeIntegrationInterface.voidMetalNugget, Float.valueOf(0.155f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$110.IRON, EnumBeeSpecies$110.TC_TAINT, 4).restrictBiomeType(new BiomeDictionary.Type[] { BiomeDictionary.Type.MAGICAL }).requireNight();
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("thaumcraft");
        }
    }, 
    AE_SKYSTONE("terra astris", (IMagicBeesBranch)EnumBeeBranches.TRANSMUTING, true, new Color(4948865), new Color(2435369)) {
        @Override
        public void modifyGenomeTemplate(final BeeGenomeTemplate template) {
            template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
            template.setFertility(ForestryAlleles.FERTILITY_LOW);
            template.setLifeSpan(ForestryAlleles.LIFESPAN_SHORTER);
            template.setHumidityTolerance(ForestryAlleles.TOLERANCE_NONE);
            template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_NONE);
            template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectIgnition"));
        }
        
        @Override
        public void setSpeciesProperties(final IAlleleBeeSpeciesBuilder speciesBuilder) {
            speciesBuilder.setTemperature(EnumTemperature.HOT);
            speciesBuilder.setHumidity(EnumHumidity.ARID);
            speciesBuilder.addProduct(getComb(EnumCombType.EARTHY), Float.valueOf(0.19f));
            speciesBuilder.addSpecialty(new ItemStack(BeeIntegrationInterface.aeSkyStone.func_177230_c()), Float.valueOf(0.02f));
        }
        
        @Override
        public void registerMutations() {
            this.registerMutation(EnumBeeSpecies$111.EARTHY, EnumBeeSpecies$111.WINDY, 20).requireResource(new IBlockState[] { BeeIntegrationInterface.aeSkyStone });
        }
        
        @Override
        public boolean isActive() {
            return super.isActive() && Loader.isModLoaded("appliedenergistics2");
        }
    };
    
    private final IMagicBeesBranch branch;
    private final int primaryColor;
    private final int secondaryColor;
    private final String binominalName;
    private final String uid;
    private final String unlocalisedName;
    private final boolean dominant;
    private boolean enabledOverride;
    private IIndividualDefinition<IBeeGenome, IBee, EnumBeeType> individual;
    
    private EnumBeeSpecies(final String binominalName, final IMagicBeesBranch branch, final boolean dominant, final Color primaryColor) {
        this(binominalName, branch, dominant, primaryColor, branch.getSecondaryColor());
    }
    
    private EnumBeeSpecies(final String binomialName, final IMagicBeesBranch branch, final boolean dominant, final Color primaryColor, final Color secondaryColor) {
        this.branch = branch;
        this.primaryColor = primaryColor.getRGB();
        this.secondaryColor = secondaryColor.getRGB();
        this.binominalName = binomialName;
        this.dominant = dominant;
        final String[] spl = this.name().split("_");
        String nme;
        if (spl.length == 1) {
            nme = WordUtils.capitalize(spl[0].toLowerCase(Locale.ENGLISH));
        }
        else {
            if (spl.length != 2) {
                throw new RuntimeException();
            }
            nme = spl[0] + WordUtils.capitalize(spl[1].toLowerCase(Locale.ENGLISH));
        }
        this.uid = "magicbees.species" + nme;
        this.unlocalisedName = this.uid;
        this.enabledOverride = true;
    }
    
    @Override
    public int getPrimaryColor() {
        return this.primaryColor;
    }
    
    @Override
    public int getSecondaryColor() {
        return this.secondaryColor;
    }
    
    @Nonnull
    @Override
    public String getUid() {
        return this.uid;
    }
    
    @Override
    public boolean isDominant() {
        return this.dominant;
    }
    
    @Nonnull
    @Override
    public String getUnlocalizedName() {
        return this.unlocalisedName;
    }
    
    @Nonnull
    @Override
    public String getBinominalName() {
        return this.binominalName;
    }
    
    @Nonnull
    @Override
    public IIndividualBranch<BeeGenomeTemplate> getIndividualBranch() {
        return this.branch;
    }
    
    @Override
    public abstract void modifyGenomeTemplate(final BeeGenomeTemplate p0);
    
    @Override
    public abstract void setSpeciesProperties(final IAlleleBeeSpeciesBuilder p0);
    
    @Override
    public abstract void registerMutations();
    
    private static ItemStack getComb(final EnumCombType combType) {
        return ItemRegister.combItem.getStackFromType(combType);
    }
    
    private static ItemStack getDrop(final EnumDropType drop) {
        return ItemRegister.dropItem.getStackFromType(drop);
    }
    
    private static ItemStack getPollen(final EnumPollenType pollen) {
        return ItemRegister.pollenItem.getStackFromType(pollen);
    }
    
    private static ItemStack getForestryComb(final EnumHoneyComb type) {
        return new ItemStack((Item)Utils.getApicultureItems().beeComb, 1, type.ordinal());
    }
    
    protected final void addRequiredOreDictSpeciality(final String resource, final IAlleleBeeSpeciesBuilder speciesBuilder, final float speciality) {
        final List<ItemStack> l = (List<ItemStack>)OreDictionary.getOres(resource);
        for (final ItemStack stack : l) {
            if (!stack.func_190926_b()) {
                speciesBuilder.addSpecialty(stack, Float.valueOf(speciality));
                return;
            }
        }
        this.enabledOverride = false;
    }
    
    protected final void addOreProduct(final EnumOreResourceType resource, final IAlleleBeeSpeciesBuilder speciesBuilder, final float speciality) {
        speciesBuilder.addProduct(getForestryComb(EnumHoneyComb.HONEY), Float.valueOf(0.1f));
        final boolean enabled = resource.enabled();
        this.enabledOverride = enabled;
        if (enabled) {
            speciesBuilder.addSpecialty(resource.getStack(), Float.valueOf(speciality));
        }
    }
    
    protected final MagicBeesMutationBuilder registerMutation(final EnumBeeSpecies bee1, final EnumBeeSpecies bee2, final int chance) {
        if (!bee1.isActive()) {
            MagicBees.logger.info("Species " + bee1 + " is not active, not registering mutation for bee: " + this);
        }
        return this.registerMutation(bee1.getSpecies(), bee2, chance);
    }
    
    protected final MagicBeesMutationBuilder registerMutation(final IAlleleBeeSpecies bee1, final EnumBeeSpecies bee2, final int chance) {
        if (!bee2.isActive()) {
            MagicBees.logger.info("Species " + bee2 + " is not active, not registering mutation for bee: " + this);
        }
        return this.registerMutation(bee1, bee2.getSpecies(), chance);
    }
    
    protected final MagicBeesMutationBuilder registerMutation(final IAlleleBeeSpecies bee1, final IAlleleBeeSpecies bee2, final int chance) {
        Preconditions.checkNotNull((Object)bee1);
        Preconditions.checkNotNull((Object)bee2);
        final MagicBeesMutationBuilder beeMutation = new MagicBeesMutationBuilder(bee1, bee2, this.getIndividualDefinition().getAlleles(), chance) {
            @Override
            public MagicBeesMutationBuilder requireResource(final EnumOreResourceType ore) {
                if (!ore.blockExists()) {
                    EnumBeeSpecies.this.enabledOverride = false;
                }
                return super.requireResource(ore);
            }
        };
        ((IBeeRoot)Preconditions.checkNotNull((Object)BeeManager.beeRoot)).registerMutation((IMutation)beeMutation);
        return beeMutation;
    }
    
    public IAlleleBeeSpecies getSpecies() {
        return (IAlleleBeeSpecies)this.getIndividualDefinition().getAlleles()[EnumBeeChromosome.SPECIES.ordinal()];
    }
    
    @Override
    public boolean isActive() {
        return this.branch.enabled() && this.enabledOverride;
    }
    
    @Override
    public void setIndividualDefinition(final IIndividualDefinition<IBeeGenome, IBee, EnumBeeType> iIndividualDefinition) {
        this.individual = iIndividualDefinition;
    }
    
    @Override
    public IIndividualDefinition<IBeeGenome, IBee, EnumBeeType> getIndividualDefinition() {
        return this.individual;
    }
    
    protected void registerMundaneMutations() {
        final String[] array;
        final String[] forestryMundane = array = new String[] { "Forest", "Meadows", "Modest", "Wintry", "Tropical", "Marshy" };
        for (final String s : array) {
            BeeManager.beeMutationFactory.createMutation(this.getSpecies(), getForestrySpecies(s), getForestrySpeciesTemplate("Common"), 15);
        }
        BeeManager.beeMutationFactory.createMutation(this.getSpecies(), getForestrySpecies("Common"), getForestrySpeciesTemplate("Cultivated"), 12);
        BeeManager.beeMutationFactory.createMutation(this.getSpecies(), getForestrySpecies("Cultivated"), EnumBeeSpecies.ELDRITCH.getAlleles(), 12);
    }
    
    public static IAllele[] getForestrySpeciesTemplate(final String speciesName) {
        return BeeManager.beeRoot.getTemplate("forestry.species" + speciesName);
    }
    
    public static IAlleleBeeSpecies getForestrySpecies(final String name) {
        return (IAlleleBeeSpecies)AlleleManager.alleleRegistry.getAllele("forestry.species" + name);
    }
    
    public static IAllele getForestryAllele(final String name) {
        return AlleleManager.alleleRegistry.getAllele("forestry." + name);
    }
}
