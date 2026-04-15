// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics;

import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.IGenome;
import binnie.botany.api.genetics.IFlowerMutationBuilder;
import forestry.core.genetics.alleles.IAlleleValue;
import forestry.core.genetics.alleles.EnumAllele;
import forestry.core.genetics.alleles.AlleleHelper;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import binnie.botany.api.genetics.EnumFlowerStage;
import binnie.botany.api.genetics.IFlower;
import java.util.Arrays;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.genetics.IAlleleRegistry;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IChromosomeType;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import net.minecraftforge.common.MinecraftForge;
import binnie.botany.api.genetics.IFlowerRoot;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import binnie.botany.core.BotanyCore;
import binnie.botany.api.genetics.IAlleleFlowerSpeciesBuilder;
import forestry.api.genetics.IAlleleSpecies;
import binnie.botany.api.BotanyAPI;
import java.util.ArrayList;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.api.genetics.EnumFlowerColor;
import javax.annotation.Nullable;
import forestry.api.genetics.IClassification;
import forestry.api.genetics.IAllele;
import java.util.List;
import binnie.botany.api.genetics.IFlowerType;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.botany.api.genetics.IFlowerDefinition;

public enum FlowerDefinition implements IFlowerDefinition
{
    Dandelion("Dandelion", "taraxacum", "officinale", (IFlowerType)EnumFlowerType.DANDELION, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Poppy("Poppy", "papaver", "rhoeas", (IFlowerType)EnumFlowerType.POPPY, EnumFlowerColor.Red) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Orchid("Orchid", "vanda", "coerulea", (IFlowerType)EnumFlowerType.ORCHID, EnumFlowerColor.DeepSkyBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Allium("Allium", "allium", "giganteum", (IFlowerType)EnumFlowerType.ALLIUM, EnumFlowerColor.MediumPurple) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Bluet("Bluet", "houstonia", "caerulea", (IFlowerType)EnumFlowerType.BLUET, EnumFlowerColor.Lavender, EnumFlowerColor.Khaki) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setMoisture(EnumMoisture.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Tulip("Tulip", "tulipa", "agenensis", (IFlowerType)EnumFlowerType.TULIP, EnumFlowerColor.Violet) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Daisy("Daisy", "leucanthemum", "vulgare", (IFlowerType)EnumFlowerType.DAISY, EnumFlowerColor.White, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Cornflower("Cornflower", "centaurea", "cyanus", (IFlowerType)EnumFlowerType.CORNFLOWER, EnumFlowerColor.SkyBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$8.Dandelion, FlowerDefinition$8.Tulip, 10);
        }
    }, 
    Pansy("Pansy", "viola", "tricolor", (IFlowerType)EnumFlowerType.PANSY, EnumFlowerColor.Pink, EnumFlowerColor.Purple) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.SeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$9.Tulip, FlowerDefinition$9.Viola, 5);
        }
    }, 
    Iris("Iris", "iris", "germanica", (IFlowerType)EnumFlowerType.IRIS, EnumFlowerColor.LightGray, EnumFlowerColor.Purple) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.SeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$10.Orchid, FlowerDefinition$10.Viola, 10);
        }
    }, 
    Lavender("Lavender", "Lavandula", "angustifolia", (IFlowerType)EnumFlowerType.LAVENDER, EnumFlowerColor.MediumOrchid) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$11.Allium, FlowerDefinition$11.Viola, 10);
        }
    }, 
    Viola("Viola", "viola", "odorata", (IFlowerType)EnumFlowerType.VIOLA, EnumFlowerColor.MediumPurple, EnumFlowerColor.SlateBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$12.Orchid, FlowerDefinition$12.Poppy, 15);
        }
    }, 
    Daffodil("Daffodil", "narcissus", "pseudonarcissus", (IFlowerType)EnumFlowerType.DAFFODIL, EnumFlowerColor.Yellow, EnumFlowerColor.Gold) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.ELONGATED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$13.Dandelion, FlowerDefinition$13.Poppy, 10);
        }
    }, 
    Dahlia("Dahlia", "dahlia", "variabilis", (IFlowerType)EnumFlowerType.DAHLIA, EnumFlowerColor.HotPink, EnumFlowerColor.DeepPink) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$14.Daisy, FlowerDefinition$14.Allium, 15);
        }
    }, 
    Peony("Peony", "paeonia", "suffruticosa", (IFlowerType)EnumFlowerType.PEONY, EnumFlowerColor.Thistle) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Rose("Rose", "rosa", "rubiginosa", (IFlowerType)EnumFlowerType.ROSE, EnumFlowerColor.Red) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Lilac("Lilac", "syringa", "vulgaris", (IFlowerType)EnumFlowerType.LILAC, EnumFlowerColor.Plum) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
        }
    }, 
    Hydrangea("Hydrangea", "hydrangea", "macrophylla", (IFlowerType)EnumFlowerType.HYDRANGEA, EnumFlowerColor.DeepSkyBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setMoisture(EnumMoisture.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$18.Peony, FlowerDefinition$18.Bluet, 10);
        }
    }, 
    Foxglove("Foxglove", "digitalis", "purpurea", (IFlowerType)EnumFlowerType.FOXGLOVE, EnumFlowerColor.HotPink) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$19.Lilac, FlowerDefinition$19.Zinnia, 5);
        }
    }, 
    Zinnia("Zinnia", "zinnia", "elegans", (IFlowerType)EnumFlowerType.ZINNIA, EnumFlowerColor.MediumVioletRed, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.MediumSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            FlowerDefinition$20.Zinnia.registerMutation(FlowerDefinition$20.Dahlia, FlowerDefinition$20.Marigold, 5);
        }
    }, 
    Chrysanthemum("Chrysanthemum", "chrysanthemum", "\u00ef?? grandiflorum", (IFlowerType)EnumFlowerType.CHRYSANTHEMUM, EnumFlowerColor.Violet) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.MediumSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$21.Geranium, FlowerDefinition$21.Rose, 10);
        }
    }, 
    Marigold("Marigold", "calendula", "officinalis", (IFlowerType)EnumFlowerType.MARIGOLD, EnumFlowerColor.Gold, EnumFlowerColor.DarkOrange) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$22.Daisy, FlowerDefinition$22.Dandelion, 10);
        }
    }, 
    Geranium("Geranium", "geranium", "maderense", (IFlowerType)EnumFlowerType.GERANIUM, EnumFlowerColor.DeepPink) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.MediumSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$23.Tulip, FlowerDefinition$23.Orchid, 15);
        }
    }, 
    Azalea("Azalea", "rhododendrons", "aurigeranum", (IFlowerType)EnumFlowerType.AZALEA, EnumFlowerColor.HotPink) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$24.Orchid, FlowerDefinition$24.Geranium, 5);
        }
    }, 
    Primrose("Primrose", "primula", "vulgaris", (IFlowerType)EnumFlowerType.PRIMROSE, EnumFlowerColor.Red, EnumFlowerColor.Gold) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$25.Chrysanthemum, FlowerDefinition$25.Auricula, 5);
        }
    }, 
    Aster("Aster", "aster", "amellus", (IFlowerType)EnumFlowerType.ASTER, EnumFlowerColor.MediumPurple, EnumFlowerColor.Goldenrod) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGHER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$26.Daisy, FlowerDefinition$26.Tulip, 10);
        }
    }, 
    Carnation("Carnation", "dianthus", "caryophyllus", (IFlowerType)EnumFlowerType.CARNATION, EnumFlowerColor.Crimson, EnumFlowerColor.White) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.SeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$27.Dianthus, FlowerDefinition$27.Rose, 5);
        }
    }, 
    Lily("Lily", "lilium", "auratum", (IFlowerType)EnumFlowerType.LILY, EnumFlowerColor.Pink, EnumFlowerColor.Gold) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$28.Tulip, FlowerDefinition$28.Chrysanthemum, 5);
        }
    }, 
    Yarrow("Yarrow", "achillea", "millefolium", (IFlowerType)EnumFlowerType.YARROW, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$29.Dandelion, FlowerDefinition$29.Orchid, 10);
        }
    }, 
    Petunia("Petunia", "petunia", "\u00ef?? atkinsiana", (IFlowerType)EnumFlowerType.Petunia, EnumFlowerColor.MediumVioletRed, EnumFlowerColor.Thistle) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$30.Tulip, FlowerDefinition$30.Dahlia, 5);
        }
    }, 
    Agapanthus("Agapanthus", "agapanthus", "praecox", (IFlowerType)EnumFlowerType.AGAPANTHUS, EnumFlowerColor.DeepSkyBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$31.Allium, FlowerDefinition$31.Geranium, 5);
        }
    }, 
    Fuchsia("Fuchsia", "fuchsia", "magellanica", (IFlowerType)EnumFlowerType.FUCHSIA, EnumFlowerColor.DeepPink, EnumFlowerColor.MediumOrchid) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.SeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$32.Foxglove, FlowerDefinition$32.Dahlia, 5);
        }
    }, 
    Dianthus("Dianthus", "dianthus", "barbatus", (IFlowerType)EnumFlowerType.DIANTHUS, EnumFlowerColor.Crimson, EnumFlowerColor.HotPink) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$33.Tulip, FlowerDefinition$33.Poppy, 15);
        }
    }, 
    Forget("Forget-me-nots", "myosotis", "arvensis", (IFlowerType)EnumFlowerType.FORGET, EnumFlowerColor.LightSteelBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOWER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORT);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$34.Orchid, FlowerDefinition$34.Bluet, 10);
        }
    }, 
    Anemone("Anemone", "anemone", "coronaria", (IFlowerType)EnumFlowerType.ANEMONE, EnumFlowerColor.Red, EnumFlowerColor.MistyRose) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            FlowerDefinition.Anemone.registerMutation(FlowerDefinition.Aquilegia, FlowerDefinition.Rose, 5);
        }
    }, 
    Aquilegia("Aquilegia", "aquilegia", "vulgaris", (IFlowerType)EnumFlowerType.AQUILEGIA, EnumFlowerColor.SlateBlue, EnumFlowerColor.Thistle) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.MediumSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$36.Iris, FlowerDefinition$36.Poppy, 5);
        }
    }, 
    Edelweiss("Edelweiss", "leontopodium", "alpinum", (IFlowerType)EnumFlowerType.EDELWEISS, EnumFlowerColor.White, EnumFlowerColor.Khaki) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ALKALINE);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOWEST);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            FlowerDefinition.Edelweiss.registerMutation(FlowerDefinition.Peony, FlowerDefinition.Bluet, 5);
        }
    }, 
    Scabious("Scabious", "scabiosa", "columbaria", (IFlowerType)EnumFlowerType.SCABIOUS, EnumFlowerColor.RoyalBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.SHORTENED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$38.Allium, FlowerDefinition$38.Cornflower, 5);
        }
    }, 
    Coneflower("Coneflower", "echinacea", "purpurea", (IFlowerType)EnumFlowerType.CONEFLOWER, EnumFlowerColor.Violet, EnumFlowerColor.DarkOrange) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGHER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$39.Tulip, FlowerDefinition$39.Cornflower, 5);
        }
    }, 
    Gaillardia("Gaillardia", "gaillardia", "aristata", (IFlowerType)EnumFlowerType.GAILLARDIA, EnumFlowerColor.DarkOrange, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setMoisture(EnumMoisture.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGHER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_2);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$40.Dandelion, FlowerDefinition$40.Marigold, 5);
        }
    }, 
    Auricula("Auricula", "primula", "auricula", (IFlowerType)EnumFlowerType.AURICULA, EnumFlowerColor.Red, EnumFlowerColor.Yellow) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.ELONGATED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$41.Poppy, FlowerDefinition$41.Geranium, 10);
        }
    }, 
    Camellia("Camellia", "camellia", "japonica", (IFlowerType)EnumFlowerType.CAMELLIA, EnumFlowerColor.Crimson) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setPH(EnumAcidity.ACID);
            flowerSpecies.setMoisture(EnumMoisture.DAMP);
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkOliveGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$42.Hydrangea, FlowerDefinition$42.Rose, 5);
        }
    }, 
    Goldenrod("Goldenrod", "solidago", "canadensis", (IFlowerType)EnumFlowerType.GOLDENROD, EnumFlowerColor.Gold) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGHER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.MediumSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$43.Lilac, FlowerDefinition$43.Marigold, 10);
        }
    }, 
    Althea("Althea", "althaea", "officinalis", (IFlowerType)EnumFlowerType.ALTHEA, EnumFlowerColor.Thistle, EnumFlowerColor.MediumOrchid) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.ELONGATED);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.HIGH);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$44.Hydrangea, FlowerDefinition$44.Iris, 5);
        }
    }, 
    Penstemon("Penstemon", "penstemon", "digitalis", (IFlowerType)EnumFlowerType.PENSTEMON, EnumFlowerColor.MediumOrchid, EnumFlowerColor.Thistle) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setMoisture(EnumMoisture.DRY);
            flowerSpecies.setTemperature(EnumTemperature.WARM);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.OliveDrab.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$45.Peony, FlowerDefinition$45.Lilac, 5);
        }
    }, 
    Delphinium("Delphinium", "delphinium", "staphisagria", (IFlowerType)EnumFlowerType.DELPHINIUM, EnumFlowerColor.DarkSlateBlue) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
            flowerSpecies.setMoisture(EnumMoisture.DAMP);
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONGER);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.HUMIDITY_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.DOWN_1);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.STEM, (IAllele)EnumFlowerColor.DarkSeaGreen.getFlowerColorAllele());
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$46.Lilac, FlowerDefinition$46.Bluet, 5);
        }
    }, 
    Hollyhock("Hollyhock", "Alcea", "rosea", (IFlowerType)EnumFlowerType.HOLLYHOCK, EnumFlowerColor.Black, EnumFlowerColor.Gold) {
        @Override
        protected void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder flowerSpecies) {
        }
        
        @Override
        protected void setAlleles(final IAllele[] alleles) {
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.SAPPINESS, (IAlleleValue)EnumAllele.Sappiness.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.FERTILITY, (IAlleleValue)EnumAllele.Fertility.LOW);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.LIFESPAN, (IAlleleValue)EnumAllele.Lifespan.LONG);
            AlleleHelper.getInstance().set(alleles, (Enum)EnumFlowerChromosome.PH_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.UP_1);
        }
        
        @Override
        protected void registerMutations() {
            this.registerMutation(FlowerDefinition$47.Delphinium, FlowerDefinition$47.Lavender, 5);
        }
    };
    
    public static FlowerDefinition[] VALUES;
    private final IAlleleFlowerSpecies species;
    private final IFlowerType<EnumFlowerType> type;
    private final String name;
    private final String binomial;
    private final String branchName;
    private final List<IAllele[]> variantTemplates;
    @Nullable
    private IClassification branch;
    private final EnumFlowerColor primaryColor;
    private final EnumFlowerColor secondaryColor;
    private IAllele[] template;
    private IFlowerGenome genome;
    
    private FlowerDefinition(final String name, final String branch, final String binomial, final IFlowerType<EnumFlowerType> type, final EnumFlowerColor colour) {
        this(name, branch, binomial, type, false, colour, colour);
    }
    
    private FlowerDefinition(final String name, final String branch, final String binomial, final IFlowerType<EnumFlowerType> type, final EnumFlowerColor primaryColor, final EnumFlowerColor secondaryColor) {
        this(name, branch, binomial, type, true, primaryColor, secondaryColor);
    }
    
    private FlowerDefinition(final String name, final String branch, final String binomial, final IFlowerType<EnumFlowerType> flowerType, final boolean isDominant, final EnumFlowerColor primaryColor, final EnumFlowerColor secondaryColor) {
        final String modId = "botany";
        final String uid = modId + ".flower" + this;
        final String unlocalizedDescription = "botany.description.flower" + this;
        final String unlocalizedName = "botany.flowers.species." + name;
        this.variantTemplates = new ArrayList<IAllele[]>();
        this.name = name;
        this.binomial = binomial;
        this.branchName = branch;
        this.type = flowerType;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        final IAlleleFlowerSpeciesBuilder speciesBuilder = BotanyAPI.flowerFactory.createSpecies(modId, uid, unlocalizedName, "Binnie's Mod Team", unlocalizedDescription, isDominant, this.getBranch(), binomial, flowerType);
        this.setSpeciesProperties(speciesBuilder);
        this.species = speciesBuilder.build();
        if (this.branch != null) {
            this.branch.addMemberSpecies((IAlleleSpecies)this.species);
        }
    }
    
    private static void setupVariants() {
        final IFlowerRoot flowerRood = BotanyCore.getFlowerRoot();
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150327_N, 1, 0), FlowerDefinition.Dandelion.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 0), FlowerDefinition.Poppy.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 1), FlowerDefinition.Orchid.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 2), FlowerDefinition.Allium.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 3), FlowerDefinition.Bluet.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 7), FlowerDefinition.Tulip.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 8), FlowerDefinition.Daisy.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150398_cm, 1, 1), FlowerDefinition.Lilac.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150398_cm, 1, 4), FlowerDefinition.Rose.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150398_cm, 1, 5), FlowerDefinition.Peony.getTemplate());
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 6), FlowerDefinition.Tulip.addVariant(EnumFlowerColor.White));
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 4), FlowerDefinition.Tulip.addVariant(EnumFlowerColor.Crimson));
        flowerRood.addConversion(new ItemStack((Block)Blocks.field_150328_O, 1, 5), FlowerDefinition.Tulip.addVariant(EnumFlowerColor.DarkOrange));
    }
    
    public static void preInitFlowers() {
        MinecraftForge.EVENT_BUS.post((Event)new AlleleSpeciesRegisterEvent((ISpeciesRoot)BotanyAPI.flowerRoot, (Class)IAlleleFlowerSpecies.class));
        for (final FlowerDefinition def : values()) {
            final IFlowerType<EnumFlowerType> type = def.species.getType();
            if (EnumFlowerType.highestSection < type.getSections()) {
                EnumFlowerType.highestSection = type.getSections();
            }
        }
    }
    
    public static void initFlowers() {
        for (final FlowerDefinition flower : values()) {
            flower.init();
        }
        setupVariants();
        for (final FlowerDefinition flower : values()) {
            flower.registerMutations();
        }
    }
    
    private static void markAllelesAsValid(final IChromosomeType existingType, final IChromosomeType newType) {
        final IAlleleRegistry alleleRegistry = AlleleManager.alleleRegistry;
        final Collection<IAllele> alleles = alleleRegistry.getRegisteredAlleles(existingType);
        for (final IAllele allele : alleles) {
            alleleRegistry.addValidAlleleTypes(allele, new IChromosomeType[] { newType });
        }
    }
    
    protected abstract void setSpeciesProperties(final IAlleleFlowerSpeciesBuilder p0);
    
    protected abstract void setAlleles(final IAllele[] p0);
    
    protected abstract void registerMutations();
    
    private IAllele[] addVariant(final EnumFlowerColor a, final EnumFlowerColor b) {
        final IAllele[] template = this.getTemplate();
        template[EnumFlowerChromosome.PRIMARY.ordinal()] = (IAllele)a.getFlowerColorAllele();
        template[EnumFlowerChromosome.SECONDARY.ordinal()] = (IAllele)b.getFlowerColorAllele();
        this.variantTemplates.add(template);
        return template;
    }
    
    private IAllele[] addVariant(final EnumFlowerColor a) {
        return this.addVariant(a, a);
    }
    
    public List<IAllele[]> getVariants() {
        return this.variantTemplates;
    }
    
    public IClassification getBranch() {
        if (this.branch == null) {
            final String scientific = this.branchName.substring(0, 1).toUpperCase() + this.branchName.substring(1).toLowerCase();
            final String uid = "flowers." + this.branchName.toLowerCase();
            IClassification branch = AlleleManager.alleleRegistry.getClassification("genus." + uid);
            if (branch == null) {
                branch = AlleleManager.alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.GENUS, uid, scientific);
            }
            this.branch = branch;
        }
        return this.branch;
    }
    
    public void setBranch(final IClassification branch) {
        this.branch = branch;
    }
    
    public final IAllele[] getTemplate() {
        return Arrays.copyOf(this.template, this.template.length);
    }
    
    public IAlleleFlowerSpecies getSpecies() {
        return this.species;
    }
    
    @Override
    public IFlowerGenome getGenome() {
        return this.genome;
    }
    
    @Override
    public IFlower getIndividual() {
        return new Flower(this.genome, 0);
    }
    
    @Override
    public ItemStack getMemberStack(final EnumFlowerStage flowerStage) {
        final IFlower flower = this.getIndividual();
        return BotanyCore.getFlowerRoot().getMemberStack((IIndividual)flower, (ISpeciesType)flowerStage);
    }
    
    private void init() {
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.FERTILITY, (IChromosomeType)EnumFlowerChromosome.FERTILITY);
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.TERRITORY, (IChromosomeType)EnumFlowerChromosome.TERRITORY);
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.LIFESPAN, (IChromosomeType)EnumFlowerChromosome.LIFESPAN);
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.TEMPERATURE_TOLERANCE, (IChromosomeType)EnumFlowerChromosome.TEMPERATURE_TOLERANCE);
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.HUMIDITY_TOLERANCE, (IChromosomeType)EnumFlowerChromosome.HUMIDITY_TOLERANCE);
        markAllelesAsValid((IChromosomeType)EnumBeeChromosome.HUMIDITY_TOLERANCE, (IChromosomeType)EnumFlowerChromosome.PH_TOLERANCE);
        markAllelesAsValid((IChromosomeType)EnumTreeChromosome.SAPPINESS, (IChromosomeType)EnumFlowerChromosome.SAPPINESS);
        this.template = Arrays.copyOf(BotanyAPI.flowerRoot.getDefaultTemplate(), EnumFlowerChromosome.values().length);
        AlleleHelper.getInstance().set(this.template, (Enum)EnumFlowerChromosome.SPECIES, (IAllele)this.species);
        AlleleHelper.getInstance().set(this.template, (Enum)EnumFlowerChromosome.TEMPERATURE_TOLERANCE, (IAlleleValue)EnumAllele.Tolerance.BOTH_1);
        AlleleHelper.getInstance().set(this.template, (Enum)EnumFlowerChromosome.PRIMARY, (IAllele)this.primaryColor.getFlowerColorAllele());
        AlleleHelper.getInstance().set(this.template, (Enum)EnumFlowerChromosome.SECONDARY, (IAllele)this.secondaryColor.getFlowerColorAllele());
        this.setAlleles(this.template);
        this.genome = BotanyCore.getFlowerRoot().templateAsGenome(this.template);
        BotanyCore.getFlowerRoot().registerTemplate(this.template);
        for (final IAllele[] template : this.variantTemplates) {
            BotanyCore.getFlowerRoot().registerTemplate(template);
        }
    }
    
    protected final IFlowerMutationBuilder registerMutation(final FlowerDefinition parent1, final FlowerDefinition parent2, final int chance) {
        return BotanyAPI.flowerFactory.createMutation(parent1.species, parent2.species, this.getTemplate(), chance);
    }
    
    static {
        FlowerDefinition.VALUES = values();
    }
}
