// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers;

import java.util.Iterator;
import net.minecraft.item.Item;
import com.buuz135.industrial.proxy.ItemRegistry;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntrySieve;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntryFermenter;
import com.buuz135.industrial.api.recipe.ore.OreFluidEntryRaw;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraft.util.NonNullList;
import java.util.Comparator;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.api.IndustrialForegoingHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.buuz135.industrial.api.extractor.ExtractorEntry;
import com.buuz135.industrial.api.recipe.FluidDictionaryEntry;
import com.buuz135.industrial.api.recipe.ProteinReactorEntry;
import com.buuz135.industrial.api.recipe.SludgeEntry;
import com.buuz135.industrial.api.recipe.LaserDrillEntry;
import com.buuz135.industrial.api.recipe.BioReactorEntry;
import com.buuz135.industrial.utils.apihandlers.crafttweaker.CTAction;
import com.google.common.collect.LinkedListMultimap;

public class RecipeHandlers
{
    public static final LinkedListMultimap<CTAction, BioReactorEntry> BIOREACTOR_ENTRIES;
    public static final LinkedListMultimap<CTAction, LaserDrillEntry> LASER_ENTRIES;
    public static final LinkedListMultimap<CTAction, SludgeEntry> SLUDGE_ENTRIES;
    public static final LinkedListMultimap<CTAction, ProteinReactorEntry> PROTEIN_REACTOR_ENTRIES;
    public static final LinkedListMultimap<CTAction, FluidDictionaryEntry> FLUID_DICTIONARY_ENTRIES;
    public static final LinkedListMultimap<CTAction, ExtractorEntry> EXTRACTOR_ENTRIES;
    
    public static void loadBioReactorEntries() {
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151014_N)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151080_bb)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151081_bc)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_185163_cU)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151172_bF)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151174_bG)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Items.field_151075_bm)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack((Block)Blocks.field_150338_P)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack((Block)Blocks.field_150337_Q)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack(Blocks.field_185766_cS)));
        IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(new ItemStack((Block)Blocks.field_150436_aH)));
        getRealOredictedItems("dye").forEach(stack -> IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(stack)));
        getRealOredictedItems("treeSapling").stream().filter(stack -> !stack.func_77973_b().getRegistryName().func_110623_a().equals("forestry")).forEach(stack -> IndustrialForegoingHelper.addBioReactorEntry(new BioReactorEntry(stack)));
    }
    
    public static void executeCraftweakerActions() {
        RecipeHandlers.BIOREACTOR_ENTRIES.forEach((ctAction, entry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addBioReactorEntry(entry);
            }
            else {
                IndustrialForegoingHelper.removeBioReactorEntry(entry.getStack());
            }
            return;
        });
        RecipeHandlers.LASER_ENTRIES.forEach((ctAction, entry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addLaserDrillEntry(entry);
            }
            else {
                IndustrialForegoingHelper.removeLaserDrillEntry(entry.getStack());
            }
            return;
        });
        RecipeHandlers.SLUDGE_ENTRIES.forEach((ctAction, entry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addSludgeRefinerEntry(entry);
            }
            else {
                IndustrialForegoingHelper.removeSludgeRefinerEntry(entry.getStack());
            }
            return;
        });
        RecipeHandlers.PROTEIN_REACTOR_ENTRIES.forEach((ctAction, entry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addProteinReactorEntry(entry);
            }
            else {
                IndustrialForegoingHelper.removeProteinReactorEntry(entry.getStack());
            }
            return;
        });
        RecipeHandlers.FLUID_DICTIONARY_ENTRIES.forEach((ctAction, entry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addFluidDictionaryEntry(entry);
            }
            else {
                IndustrialForegoingHelper.removeFluidDictionaryEntry(entry);
            }
            return;
        });
        RecipeHandlers.EXTRACTOR_ENTRIES.forEach((ctAction, extractorEntry) -> {
            if (ctAction == CTAction.ADD) {
                IndustrialForegoingHelper.addWoodToLatex(extractorEntry);
            }
            else {
                IndustrialForegoingHelper.removeWoodToLatex(extractorEntry.getItemStack());
            }
            return;
        });
        ExtractorEntry.EXTRACTOR_ENTRIES.sort(Comparator.comparingInt(o -> ((ExtractorEntry)o).getFluidStack().amount).reversed());
    }
    
    public static void loadSludgeRefinerEntries() {
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Items.field_151119_aD), 4));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Blocks.field_150435_aG), 1));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Blocks.field_150346_d), 4));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Blocks.field_150351_n), 4));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack((Block)Blocks.field_150391_bh), 1));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Blocks.field_150346_d, 1, 2), 1));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack((Block)Blocks.field_150354_m), 4));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack((Block)Blocks.field_150354_m, 1, 1), 4));
        IndustrialForegoingHelper.addSludgeRefinerEntry(new SludgeEntry(new ItemStack(Blocks.field_150425_aM), 4));
    }
    
    public static void loadProteinReactorEntries() {
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151147_al)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151082_bd)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151076_bf)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_179558_bo)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_179561_bm)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_179556_br)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151078_bh)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151110_aK)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151070_bp)));
        IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(new ItemStack(Items.field_151147_al)));
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        getSubItems(stacks, new ItemStack(Items.field_151115_aP));
        getSubItems(stacks, new ItemStack(Items.field_151144_bL));
        stacks.forEach(stack -> IndustrialForegoingHelper.addProteinReactorEntry(new ProteinReactorEntry(stack)));
    }
    
    public static void loadFluidDictionaryEntries() {
        addFluidEntryDoubleDirectional("essence", "xpjuice", 1.0);
        addFluidEntryDoubleDirectional("essence", "experience", 1.0);
        addFluidEntryDoubleDirectional("xpjuice", "experience", 1.0);
    }
    
    public static void loadWoodToLatexEntries() {
        tryToAddWoodToLatex("ic2:rubber_wood", new FluidStack((Fluid)FluidsRegistry.LATEX, 4));
        tryToAddWoodToLatex("techreborn:rubber_log", new FluidStack((Fluid)FluidsRegistry.LATEX, 4));
        IndustrialForegoingHelper.addWoodToLatex(new ExtractorEntry(new ItemStack(Blocks.field_150363_s), new FluidStack((Fluid)FluidsRegistry.LATEX, 3)));
        IndustrialForegoingHelper.addWoodToLatex(new ExtractorEntry(new ItemStack(Blocks.field_150363_s, 1, 1), new FluidStack((Fluid)FluidsRegistry.LATEX, 2)));
        getRealOredictedItems("logWood").forEach(stack -> {
            new ExtractorEntry(stack, new FluidStack((Fluid)FluidsRegistry.LATEX, 1));
            final ExtractorEntry entry;
            IndustrialForegoingHelper.addWoodToLatex(entry);
        });
    }
    
    public static void loadOreEntries() {
        for (final String s : OreDictionary.getOreNames()) {
            if (s.startsWith("ore") && !OreDictionary.getOres(s).isEmpty() && OreDictionary.doesOreNameExist("dust" + s.replace("ore", "")) && !OreDictionary.getOres("dust" + s.replace("ore", "")).isEmpty()) {
                IndustrialForegoingHelper.addOreFluidEntryRaw(new OreFluidEntryRaw(s, new FluidStack((Fluid)FluidsRegistry.MEAT, 200), FluidsRegistry.ORE_FLUID_RAW.getWithOre(s, 150)));
                IndustrialForegoingHelper.addOreFluidEntryFermenter(new OreFluidEntryFermenter(FluidsRegistry.ORE_FLUID_RAW.getWithOre(s, 1), FluidsRegistry.ORE_FLUID_FERMENTED.getWithOre(s, 2)));
                IndustrialForegoingHelper.addOreFluidEntrySieve(new OreFluidEntrySieve(FluidsRegistry.ORE_FLUID_FERMENTED.getWithOre(s, 100), ((ItemStack)OreDictionary.getOres("dust" + s.replace("ore", "")).get(0)).func_77946_l(), new ItemStack((Block)Blocks.field_150354_m)));
            }
        }
        IndustrialForegoingHelper.addOreFluidEntrySieve(new OreFluidEntrySieve(new FluidStack((Fluid)FluidsRegistry.PINK_SLIME, 2000), new ItemStack((Item)ItemRegistry.pinkSlimeIngot), new ItemStack(Items.field_151042_j)));
    }
    
    public static void addFluidEntryDoubleDirectional(final String fluidInput, final String fluidOutput, final double ratio) {
        IndustrialForegoingHelper.addFluidDictionaryEntry(new FluidDictionaryEntry(fluidInput, fluidOutput, ratio));
        IndustrialForegoingHelper.addFluidDictionaryEntry(new FluidDictionaryEntry(fluidOutput, fluidInput, 1.0 / ratio));
    }
    
    public static NonNullList<ItemStack> getRealOredictedItems(final String oredit) {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack ore : OreDictionary.getOres(oredit)) {
            if (ore.func_77960_j() != 32767 || ore.func_77973_b().func_77640_w() == null) {
                stacks.add((Object)ore);
                break;
            }
            ore.func_77973_b().func_150895_a(ore.func_77973_b().func_77640_w(), (NonNullList)stacks);
        }
        return stacks;
    }
    
    public static void getSubItems(final NonNullList<ItemStack> list, final ItemStack stack) {
        if (stack.func_77973_b().func_77640_w() != null) {
            stack.func_77973_b().func_150895_a(stack.func_77973_b().func_77640_w(), (NonNullList)list);
        }
    }
    
    public static void tryToAddWoodToLatex(final String string, final FluidStack stack) {
        final Block block = Block.func_149684_b(string);
        if (block != null) {
            IndustrialForegoingHelper.addWoodToLatex(new ExtractorEntry(new ItemStack(block), stack));
        }
    }
    
    static {
        BIOREACTOR_ENTRIES = LinkedListMultimap.create();
        LASER_ENTRIES = LinkedListMultimap.create();
        SLUDGE_ENTRIES = LinkedListMultimap.create();
        PROTEIN_REACTOR_ENTRIES = LinkedListMultimap.create();
        FLUID_DICTIONARY_ENTRIES = LinkedListMultimap.create();
        EXTRACTOR_ENTRIES = LinkedListMultimap.create();
    }
}
