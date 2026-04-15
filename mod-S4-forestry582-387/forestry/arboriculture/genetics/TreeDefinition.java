// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.arboriculture.worldgen.WorldGenPoplar;
import forestry.arboriculture.worldgen.WorldGenDate;
import forestry.arboriculture.worldgen.WorldGenPapaya;
import forestry.arboriculture.worldgen.WorldGenGreenheart;
import forestry.arboriculture.worldgen.WorldGenWillow;
import forestry.arboriculture.worldgen.WorldGenMahoe;
import forestry.arboriculture.worldgen.WorldGenBaobab;
import forestry.arboriculture.worldgen.WorldGenWenge;
import forestry.arboriculture.worldgen.WorldGenCocobolo;
import forestry.arboriculture.worldgen.WorldGenBalsa;
import forestry.arboriculture.worldgen.WorldGenPadauk;
import forestry.arboriculture.worldgen.WorldGenAcacia;
import forestry.arboriculture.worldgen.WorldGenAcaciaVanilla;
import forestry.arboriculture.worldgen.WorldGenMahogany;
import forestry.arboriculture.worldgen.WorldGenZebrawood;
import forestry.arboriculture.worldgen.WorldGenEbony;
import forestry.arboriculture.worldgen.WorldGenKapok;
import forestry.arboriculture.worldgen.WorldGenIpe;
import forestry.arboriculture.worldgen.WorldGenTeak;
import forestry.arboriculture.worldgen.WorldGenJungle;
import forestry.arboriculture.worldgen.WorldGenGiganteum;
import forestry.arboriculture.worldgen.WorldGenSequoia;
import forestry.arboriculture.worldgen.WorldGenPine;
import forestry.arboriculture.worldgen.WorldGenLarch;
import forestry.arboriculture.worldgen.WorldGenSpruce;
import forestry.arboriculture.worldgen.WorldGenMaple;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.arboriculture.worldgen.WorldGenPlum;
import forestry.arboriculture.worldgen.WorldGenLemon;
import forestry.arboriculture.worldgen.WorldGenCherry;
import forestry.arboriculture.worldgen.WorldGenChestnut;
import forestry.arboriculture.worldgen.WorldGenWalnut;
import forestry.arboriculture.worldgen.WorldGenSilverLime;
import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.arboriculture.worldgen.WorldGenBirch;
import forestry.arboriculture.worldgen.WorldGenDarkOak;
import forestry.api.genetics.IFruitFamily;
import forestry.api.arboriculture.EnumFruitFamily;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.arboriculture.worldgen.WorldGenOak;
import net.minecraft.world.gen.feature.WorldGenerator;
import forestry.api.world.ITreeGenData;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.genetics.IGenome;
import java.util.Locale;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import net.minecraftforge.common.MinecraftForge;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.EnumGermlingType;
import java.util.Arrays;
import forestry.api.arboriculture.ITreeMutationBuilder;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.ITree;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileLeaves;
import forestry.arboriculture.ModuleArboriculture;
import java.util.Random;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLog;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.core.genetics.alleles.AlleleBoolean;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.IAlleleTreeSpeciesBuilder;
import forestry.api.arboriculture.ILeafProvider;
import forestry.api.arboriculture.IWoodProvider;
import forestry.api.arboriculture.IGermlingModelProvider;
import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.arboriculture.models.ModelProviderFactory;
import forestry.api.arboriculture.TreeManager;
import java.awt.Color;
import forestry.api.arboriculture.EnumLeafType;
import forestry.api.arboriculture.ITreeGenome;
import forestry.api.genetics.IAllele;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import net.minecraft.util.IStringSerializable;
import forestry.api.arboriculture.ITreeGenerator;

public enum TreeDefinition implements ITreeDefinition, ITreeGenerator, IStringSerializable
{
    Oak(TreeBranchDefinition.QUERCUS, "appleOak", "robur", false, EnumLeafType.DECIDUOUS, new Color(4764952), new Color(4764952).brighter(), (IWoodType)EnumVanillaWoodType.OAK) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenOak(tree);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitApple);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FASTER);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void registerMutations() {
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    DarkOak(TreeBranchDefinition.QUERCUS, "darkOak", "velutina", false, EnumLeafType.DECIDUOUS, new Color(4764952), new Color(4764952).brighter(), (IWoodType)EnumVanillaWoodType.DARK_OAK) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenDarkOak(tree);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FASTER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Birch(TreeBranchDefinition.BETULA, "silverBirch", "pendula", false, EnumLeafType.DECIDUOUS, new Color(8431445), new Color(11585096), (IWoodType)EnumVanillaWoodType.BIRCH) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenBirch(tree);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FASTER);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Lime(TreeBranchDefinition.TILIA, "silverLime", "pendula", true, EnumLeafType.DECIDUOUS, new Color(6201607), new Color(6201607).brighter(), (IWoodType)EnumForestryWoodType.LIME) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenSilverLime(tree);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.LOWER);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.NUX).addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES).setRarity(0.005f);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$4.Birch, TreeDefinition$4.Oak, 15);
        }
    }, 
    Walnut(TreeBranchDefinition.JUGLANS, "commonWalnut", "regia", true, EnumLeafType.DECIDUOUS, new Color(7965781), new Color(11585096), (IWoodType)EnumForestryWoodType.WALNUT) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenWalnut(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.NUX).addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitWalnut);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$5.Lime, TreeDefinition$5.Cherry, 10);
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    Chestnut(TreeBranchDefinition.CASTANEA, "sweetChestnut", "sativa", true, EnumLeafType.DECIDUOUS, new Color(6201607), new Color(11585096), (IWoodType)EnumForestryWoodType.CHESTNUT) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenChestnut(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.NUX).addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitChestnut);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$6.Walnut, TreeDefinition$6.Lime, 10);
            this.registerMutation(TreeDefinition$6.Walnut, TreeDefinition$6.Cherry, 10);
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    Cherry(TreeBranchDefinition.PRUNUS, "hillCherry", "serrulata", true, EnumLeafType.DECIDUOUS, new Color(15110618), new Color(15089241), (IWoodType)EnumForestryWoodType.CHERRY) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenCherry(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES).setRarity(0.0015f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitCherry);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALLER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$7.Lime, TreeDefinition$7.Oak, 10);
            this.registerMutation(TreeDefinition$7.Lime, TreeDefinition$7.Birch, 10);
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    Lemon(TreeBranchDefinition.CITRUS, "lemon", "limon", true, EnumLeafType.DECIDUOUS, new Color(8957780), new Color(10729552), (IWoodType)EnumForestryWoodType.CITRUS) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenLemon(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitLemon);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALLEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$8.Lime, TreeDefinition$8.Cherry, 5);
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    Plum(TreeBranchDefinition.PRUNUS, "plum", "domestica", true, EnumLeafType.DECIDUOUS, new Color(5804614), new Color(10729552), (IWoodType)EnumForestryWoodType.PLUM) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenPlum(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES).setRarity(0.005f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitPlum);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.HIGH);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALLEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$9.Lemon, TreeDefinition$9.Cherry, 5);
        }
        
        @Override
        public boolean hasFruitLeaves() {
            return true;
        }
    }, 
    Maple(TreeBranchDefinition.ACER, "sugarMaple", "saccharum", true, EnumLeafType.MAPLE, new Color(13956133), new Color(6396476), (IWoodType)EnumForestryWoodType.MAPLE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenMaple(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES).setRarity(0.0025f);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$10.Spruce, TreeDefinition$10.Larch, 5);
        }
    }, 
    Spruce(TreeBranchDefinition.PICEA, "redSpruce", "abies", false, EnumLeafType.CONIFERS, new Color(6396257), new Color(5479698), (IWoodType)EnumVanillaWoodType.SPRUCE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenSpruce(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FASTER);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Larch(TreeBranchDefinition.LARIX, "mundaneLarch", "decidua", true, EnumLeafType.CONIFERS, new Color(6918032), new Color(5675158), (IWoodType)EnumForestryWoodType.LARCH) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenLarch(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.setRarity(0.0025f).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$12.Spruce, TreeDefinition$12.Birch, 10);
            this.registerMutation(TreeDefinition$12.Spruce, TreeDefinition$12.Oak, 10);
        }
    }, 
    Pine(TreeBranchDefinition.PINUS, "bullPine", "sabiniana", true, EnumLeafType.CONIFERS, new Color(16711567), new Color(16767375), (IWoodType)EnumForestryWoodType.PINE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenPine(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.setRarity(0.0025f).setTemperature(EnumTemperature.COLD);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$13.Spruce, TreeDefinition$13.Larch, 10);
        }
    }, 
    Sequoia(TreeBranchDefinition.SEQUOIA, "coastSequoia", "sempervirens", false, EnumLeafType.CONIFERS, new Color(4296305), new Color(5675158), (IWoodType)EnumForestryWoodType.SEQUOIA) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenSequoia(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGEST);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 3);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FIREPROOF, EnumAllele.Fireproof.TRUE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$14.Larch, TreeDefinition$14.Pine, 5);
        }
    }, 
    Gigant(TreeBranchDefinition.SEQUOIADENDRON, "giantSequoia", "giganteum", false, EnumLeafType.CONIFERS, new Color(7570484), new Color(7570484).brighter(), (IWoodType)EnumForestryWoodType.GIGANTEUM) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenGiganteum(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.setComplexity(10);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.GIGANTIC);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWEST);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOWEST);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 4);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FIREPROOF, EnumAllele.Fireproof.TRUE);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Jungle(TreeBranchDefinition.TROPICAL, "jungle", "tectona", false, EnumLeafType.JUNGLE, new Color(4764952), new Color(6654231), (IWoodType)EnumVanillaWoodType.JUNGLE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenJungle(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitCocoa);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FAST);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Teak(TreeBranchDefinition.TECTONA, "teak", "grandis", true, EnumLeafType.JUNGLE, new Color(16711567), new Color(16767375), (IWoodType)EnumForestryWoodType.TEAK) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenTeak(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).setRarity(0.0025f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$17.DarkOak, TreeDefinition$17.Jungle, 10);
        }
    }, 
    Ipe(TreeBranchDefinition.TABEBUIA, "ipe", "serratifolia", true, EnumLeafType.JUNGLE, new Color(16634375), new Color(11374340), (IWoodType)EnumForestryWoodType.IPE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenIpe(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$18.Teak, TreeDefinition$18.DarkOak, 10);
        }
    }, 
    Kapok(TreeBranchDefinition.CEIBA, "kapok", "pentandra", true, EnumLeafType.JUNGLE, new Color(9017467), new Color(9022110), (IWoodType)EnumForestryWoodType.KAPOK) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenKapok(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.PRUNES);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$19.Jungle, TreeDefinition$19.Teak, 10);
        }
    }, 
    Ebony(TreeBranchDefinition.EBONY, "myrtleEbony", "pentamera", true, EnumLeafType.JUNGLE, new Color(10670666), new Color(12898890), (IWoodType)EnumForestryWoodType.EBONY) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenEbony(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.PRUNES).setRarity(5.0E-4f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 3);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$20.DarkOak, TreeDefinition$20.Kapok, 10);
        }
    }, 
    Zebrawood(TreeBranchDefinition.ASTRONIUM, "zebrawood", "graveolens", false, EnumLeafType.JUNGLE, new Color(10670666), new Color(12898890), (IWoodType)EnumForestryWoodType.ZEBRAWOOD) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenZebrawood(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.NUX).setRarity(5.0E-4f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$21.Ebony, TreeDefinition$21.Poplar, 5);
        }
    }, 
    Mahogony(TreeBranchDefinition.MAHOGANY, "yellowMeranti", "gibbosa", true, EnumLeafType.JUNGLE, new Color(9089364), new Color(11120980), (IWoodType)EnumForestryWoodType.MAHOGANY) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenMahogany(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).setRarity(5.0E-4f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$22.Kapok, TreeDefinition$22.Ebony, 10);
        }
    }, 
    AcaciaVanilla(TreeBranchDefinition.ACACIA, "acacia", "aneura", true, EnumLeafType.DECIDUOUS, new Color(6381825), new Color(11776770), (IWoodType)EnumVanillaWoodType.ACACIA) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenAcaciaVanilla(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Acacia(TreeBranchDefinition.ACACIA, "desertAcacia", "erioloba", true, EnumLeafType.DECIDUOUS, new Color(7638044), new Color(11776770), (IWoodType)EnumForestryWoodType.ACACIA) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenAcacia(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(0.005f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.ARID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$24.Teak, TreeDefinition$24.Balsa, 10);
        }
    }, 
    Padauk(TreeBranchDefinition.PTEROCARPUS, "padauk", "soyauxii", true, EnumLeafType.DECIDUOUS, new Color(13688716), new Color(4414514), (IWoodType)EnumForestryWoodType.PADAUK) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenPadauk(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).setRarity(0.005f).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$25.AcaciaVanilla, TreeDefinition$25.Jungle, 10);
        }
    }, 
    Balsa(TreeBranchDefinition.OCHROMA, "balsa", "pyramidale", true, EnumLeafType.DECIDUOUS, new Color(5876736), new Color(16711567), (IWoodType)EnumForestryWoodType.BALSA) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenBalsa(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(5.0E-4f).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.HIGH);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$26.Teak, TreeDefinition$26.AcaciaVanilla, 10);
        }
    }, 
    Cocobolo(TreeBranchDefinition.DALBERGIA, "cocobolo", "retusa", false, EnumLeafType.DECIDUOUS, new Color(6988154), new Color(4750668), (IWoodType)EnumForestryWoodType.COCOBOLO) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenCocobolo(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).setRarity(5.0E-4f).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$27.Acacia, TreeDefinition$27.DarkOak, 10);
        }
    }, 
    Wenge(TreeBranchDefinition.MILLETTIA, "wenge", "laurentii", true, EnumLeafType.DECIDUOUS, new Color(11379031), new Color(11373143), (IWoodType)EnumForestryWoodType.WENGE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenWenge(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(5.0E-4f).setHumidity(EnumHumidity.DAMP).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOWEST);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 2);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$28.Cocobolo, TreeDefinition$28.Balsa, 10);
        }
    }, 
    Baobab(TreeBranchDefinition.ADANSONIA, "grandidierBaobab", "digitata", true, EnumLeafType.DECIDUOUS, new Color(16711567), new Color(16767375), (IWoodType)EnumForestryWoodType.BAOBAB) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenBaobab(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(0.005f).setTemperature(EnumTemperature.HOT).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.GIRTH, 3);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$29.Balsa, TreeDefinition$29.Wenge, 10);
        }
    }, 
    Mahoe(TreeBranchDefinition.TALIPARITI, "blueMahoe", "elatum", true, EnumLeafType.DECIDUOUS, new Color(10533403), new Color(7971189), (IWoodType)EnumForestryWoodType.MAHOE) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenMahoe(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.POMES).addFruitFamily(EnumFruitFamily.PRUNES).setRarity(5.0E-6f).setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALL);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOWEST);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$30.Balsa, TreeDefinition$30.Acacia, 5);
        }
    }, 
    Willow(TreeBranchDefinition.SALIX, "whiteWillow", "alba", true, EnumLeafType.WILLOW, new Color(10729637), new Color(10729552), (IWoodType)EnumForestryWoodType.WILLOW) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenWillow(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.NUX).addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES).setRarity(0.0025f).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.FASTER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$31.Oak, TreeDefinition$31.Birch, 10).restrictTemperature(EnumTemperature.WARM, EnumTemperature.HOT).restrictHumidity(EnumHumidity.DAMP);
            this.registerMutation(TreeDefinition$31.Oak, TreeDefinition$31.Lime, 10).restrictTemperature(EnumTemperature.WARM, EnumTemperature.HOT).restrictHumidity(EnumHumidity.DAMP);
            this.registerMutation(TreeDefinition$31.Lime, TreeDefinition$31.Birch, 10).restrictTemperature(EnumTemperature.WARM, EnumTemperature.HOT).restrictHumidity(EnumHumidity.DAMP);
        }
    }, 
    Sipiri(TreeBranchDefinition.CHLOROCARDIUM, "sipiri", "rodiei", true, EnumLeafType.DECIDUOUS, new Color(6785297), new Color(7971189), (IWoodType)EnumForestryWoodType.GREENHEART) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenGreenheart(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).setRarity(0.0025f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.LARGE);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOW);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$32.Kapok, TreeDefinition$32.Mahogony, 10).restrictTemperature(EnumTemperature.WARM, EnumTemperature.HOT).restrictHumidity(EnumHumidity.DAMP);
        }
    }, 
    Papaya(TreeBranchDefinition.CARICA, "papaya", "papaya", true, EnumLeafType.PALM, new Color(7184216), new Color(7726709), (IWoodType)EnumForestryWoodType.PAPAYA) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenPapaya(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(0.005f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitPapaya);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$33.Jungle, TreeDefinition$33.Cherry, 5);
        }
    }, 
    Date(TreeBranchDefinition.PHOENIX, "datePalm", "dactylifera", true, EnumLeafType.PALM, new Color(13356409), new Color(11793264), (IWoodType)EnumForestryWoodType.PALM) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenDate(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.JUNGLE).addFruitFamily(EnumFruitFamily.NUX).setRarity(0.005f).setTemperature(EnumTemperature.WARM).setHumidity(EnumHumidity.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FRUITS, AlleleFruits.fruitDates);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.FERTILITY, EnumAllele.Saplings.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.YIELD, EnumAllele.Yield.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.AVERAGE);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$34.Jungle, TreeDefinition$34.Papaya, 5);
        }
    }, 
    Poplar(TreeBranchDefinition.POPULUS, "whitePoplar", "alba", true, EnumLeafType.DECIDUOUS, new Color(10729637), new Color(5479698), (IWoodType)EnumForestryWoodType.POPLAR) {
        @Override
        public WorldGenerator getWorldGenerator(final ITreeGenData tree) {
            return new WorldGenPoplar(tree);
        }
        
        @Override
        protected void setSpeciesProperties(final IAlleleTreeSpeciesBuilder treeSpecies) {
            treeSpecies.addFruitFamily(EnumFruitFamily.PRUNES).addFruitFamily(EnumFruitFamily.POMES);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.HEIGHT, EnumAllele.Height.SMALL);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.SAPPINESS, EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, EnumTreeChromosome.MATURATION, EnumAllele.Maturation.SLOWER);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(TreeDefinition$35.Birch, TreeDefinition$35.Willow, 5);
            this.registerMutation(TreeDefinition$35.Oak, TreeDefinition$35.Willow, 5);
            this.registerMutation(TreeDefinition$35.Lime, TreeDefinition$35.Willow, 5);
        }
    };
    
    public static final TreeDefinition[] VALUES;
    private final TreeBranchDefinition branch;
    private final IAlleleTreeSpecies species;
    private final IWoodType woodType;
    private IAllele[] template;
    private ITreeGenome genome;
    
    private TreeDefinition(final TreeBranchDefinition branch, final String speciesName, final String binomial, final boolean dominant, final EnumLeafType leafType, final Color primary, final Color secondary, final IWoodType woodType) {
        final String uid = "forestry.tree" + this;
        final String unlocalizedDescription = "for.description.tree" + this;
        final String unlocalizedName = "for.trees.species." + speciesName;
        this.branch = branch;
        final ILeafSpriteProvider leafIconProvider = TreeManager.treeFactory.getLeafIconProvider(leafType, primary, secondary);
        final IGermlingModelProvider germlingIconProvider = ModelProviderFactory.create(woodType, uid, leafIconProvider);
        final IWoodProvider woodProvider = WoodProviderFactory.create(woodType);
        final ILeafProvider leafProvider = new LeafProvider();
        final IAlleleTreeSpeciesBuilder speciesBuilder = TreeManager.treeFactory.createSpecies(uid, unlocalizedName, "Sengir", unlocalizedDescription, dominant, branch.getBranch(), binomial, "forestry", leafIconProvider, germlingIconProvider, woodProvider, this, leafProvider);
        this.setSpeciesProperties(speciesBuilder);
        this.species = speciesBuilder.build();
        this.woodType = woodType;
    }
    
    protected abstract void setSpeciesProperties(final IAlleleTreeSpeciesBuilder p0);
    
    protected abstract void setAlleles(final IAllele[] p0);
    
    protected abstract void registerMutations();
    
    public boolean hasFruitLeaves() {
        return false;
    }
    
    @Override
    public boolean setLogBlock(final ITreeGenome genome, final World world, final BlockPos pos, final EnumFacing facing) {
        final AlleleBoolean fireproofAllele = (AlleleBoolean)genome.getActiveAllele(EnumTreeChromosome.FIREPROOF);
        final boolean fireproof = fireproofAllele.getValue();
        final IBlockState logBlock = TreeManager.woodAccess.getBlock(this.woodType, WoodBlockKind.LOG, fireproof);
        final BlockLog.EnumAxis axis = BlockLog.EnumAxis.func_176870_a(facing.func_176740_k());
        return world.func_175656_a(pos, logBlock.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)axis));
    }
    
    @Override
    public boolean setLeaves(final ITreeGenome genome, final World world, @Nullable final GameProfile owner, final BlockPos pos) {
        return this.setLeaves(genome, world, owner, pos, world.field_73012_v);
    }
    
    @Override
    public boolean setLeaves(final ITreeGenome genome, final World world, @Nullable final GameProfile owner, final BlockPos pos, final Random rand) {
        if (owner == null && genome.matchesTemplateGenome()) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            final String speciesUid = genome.getPrimary().getUID();
            IBlockState defaultLeaves;
            if (fruitProvider.isFruitLeaf(genome, world, pos) && rand.nextFloat() <= fruitProvider.getFruitChance(genome, world, pos)) {
                defaultLeaves = ModuleArboriculture.getBlocks().getDefaultLeavesFruit(speciesUid);
            }
            else {
                defaultLeaves = ModuleArboriculture.getBlocks().getDefaultLeaves(speciesUid);
            }
            return world.func_175656_a(pos, defaultLeaves);
        }
        final IBlockState leaves = ModuleArboriculture.getBlocks().leaves.func_176223_P();
        final boolean placed = world.func_175656_a(pos, leaves);
        if (!placed) {
            return false;
        }
        final TileLeaves tileLeaves = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        if (tileLeaves == null) {
            world.func_175698_g(pos);
            return false;
        }
        if (owner != null) {
            tileLeaves.getOwnerHandler().setOwner(owner);
        }
        tileLeaves.setTree(new Tree(genome));
        world.func_175704_b(pos, pos);
        return true;
    }
    
    public static void initTrees() {
        for (final TreeDefinition tree : values()) {
            tree.init();
        }
        for (final TreeDefinition tree : values()) {
            tree.registerMutations();
        }
    }
    
    private void init() {
        this.template = this.branch.getTemplate();
        AlleleHelper.getInstance().set(this.template, EnumTreeChromosome.SPECIES, this.species);
        this.setAlleles(this.template);
        this.genome = TreeManager.treeRoot.templateAsGenome(this.template);
        TreeManager.treeRoot.registerTemplate(this.template);
    }
    
    protected final ITreeMutationBuilder registerMutation(final TreeDefinition parent1, final TreeDefinition parent2, final int chance) {
        return TreeManager.treeMutationFactory.createMutation(parent1.species, parent2.species, this.getTemplate(), chance);
    }
    
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    public final String getUID() {
        return this.species.getUID();
    }
    
    public final String getUnlocalizedName() {
        return this.species.getUnlocalizedName();
    }
    
    @Override
    public final ITreeGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public final ITree getIndividual() {
        return new Tree(this.genome);
    }
    
    @Override
    public final ItemStack getMemberStack(final EnumGermlingType treeType) {
        final ITree tree = this.getIndividual();
        return TreeManager.treeRoot.getMemberStack(tree, treeType);
    }
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.post((Event)new AlleleSpeciesRegisterEvent<Object>(TreeManager.treeRoot, IAlleleTreeSpecies.class));
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMetadata() {
        return this.ordinal();
    }
    
    public static TreeDefinition byMetadata(int meta) {
        if (meta < 0 || meta >= TreeDefinition.VALUES.length) {
            meta = 0;
        }
        return TreeDefinition.VALUES[meta];
    }
    
    static {
        VALUES = values();
    }
}
