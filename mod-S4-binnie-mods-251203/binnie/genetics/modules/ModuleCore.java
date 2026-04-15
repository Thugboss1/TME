// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.modules;

import net.minecraft.item.crafting.IRecipe;
import binnie.genetics.recipes.RegistryRecipe;
import net.minecraftforge.fml.common.registry.GameRegistry;
import forestry.api.recipes.RecipeManagers;
import binnie.core.liquid.FluidContainerType;
import net.minecraft.init.Blocks;
import binnie.core.Mods;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.core.util.RecipeUtil;
import binnie.core.liquid.IFluidDefinition;
import binnie.genetics.item.GeneticLiquid;
import binnie.core.Binnie;
import binnie.core.item.IItemMiscProvider;
import binnie.core.item.ItemMisc;
import binnie.genetics.item.GeneticsItems;
import binnie.genetics.CreativeTabGenetics;
import binnie.genetics.item.ItemMasterRegistry;
import binnie.genetics.item.ItemRegistry;
import binnie.genetics.Genetics;
import binnie.genetics.item.ItemSerumArray;
import net.minecraft.item.Item;
import binnie.genetics.item.ItemAnalyst;
import binnie.genetics.item.ItemDatabase;
import binnie.genetics.item.ItemSequence;
import binnie.genetics.item.ItemSerum;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "genetics.core", containerID = "genetics", name = "Core", unlocalizedDescription = "genetics.module.core", coreModule = true)
public class ModuleCore extends BlankModule
{
    public static ItemSerum itemSerum;
    public static ItemSequence itemSequencer;
    public static ItemDatabase database;
    public static ItemAnalyst analyst;
    public static Item registry;
    public static Item masterRegistry;
    public static ItemSerumArray itemSerumArray;
    public static Item itemGenetics;
    
    public ModuleCore() {
        super("forestry", "core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleCore.itemSerum = new ItemSerum();
        Genetics.proxy.registerItem(ModuleCore.itemSerum);
        ModuleCore.itemSerumArray = new ItemSerumArray();
        Genetics.proxy.registerItem(ModuleCore.itemSerumArray);
        ModuleCore.database = new ItemDatabase();
        Genetics.proxy.registerItem(ModuleCore.database);
        ModuleCore.analyst = new ItemAnalyst();
        Genetics.proxy.registerItem(ModuleCore.analyst);
        ModuleCore.registry = new ItemRegistry();
        Genetics.proxy.registerItem(ModuleCore.registry);
        ModuleCore.masterRegistry = new ItemMasterRegistry();
        Genetics.proxy.registerItem(ModuleCore.masterRegistry);
        ModuleCore.itemGenetics = new ItemMisc(CreativeTabGenetics.INSTANCE, GeneticsItems.values());
        Genetics.proxy.registerItem(ModuleCore.itemGenetics);
        ModuleCore.itemSequencer = new ItemSequence();
        Genetics.proxy.registerItem(ModuleCore.itemSequencer);
        Binnie.LIQUID.createLiquids(GeneticLiquid.values());
    }
    
    public void doInit() {
        final RecipeUtil recipeUtil = new RecipeUtil("genetics");
        recipeUtil.addShapelessRecipe("dna_dye_from_glowstone", GeneticsItems.DNADye.get(8), Items.field_151114_aO, new ItemStack(Items.field_151100_aR, 1, 5));
        recipeUtil.addRecipe("laboratory_casing", GeneticsItems.LaboratoryCasing.get(ModuleCore.itemGenetics, 1), "iii", "iYi", "iii", 'i', "ingotIron", 'Y', Mods.Forestry.item("sturdy_machine"));
        recipeUtil.addShapelessRecipe("dna_dye", GeneticsItems.DNADye.get(ModuleCore.itemGenetics, 2), "dyePurple", "dyeMagenta", "dyePink");
        recipeUtil.addShapelessRecipe("fluorescent_dye", GeneticsItems.FluorescentDye.get(ModuleCore.itemGenetics, 2), "dyeOrange", "dyeYellow", "dustGlowstone");
        recipeUtil.addShapelessRecipe("growth_medium", GeneticsItems.GrowthMedium.get(ModuleCore.itemGenetics, 2), new ItemStack(Items.field_151100_aR, 1, 15), Items.field_151102_aT);
        recipeUtil.addRecipe("empty_sequencer", GeneticsItems.EmptySequencer.get(ModuleCore.itemGenetics, 1), " p ", "iGi", " p ", 'i', "ingotGold", 'G', Blocks.field_150410_aZ, 'p', Items.field_151121_aF);
        recipeUtil.addRecipe("empty_serum", GeneticsItems.EMPTY_SERUM.get(ModuleCore.itemGenetics, 1), " g ", " G ", "GGG", 'g', "ingotGold", 'G', Blocks.field_150410_aZ);
        recipeUtil.addRecipe("empty_genome", GeneticsItems.EMPTY_GENOME.get(ModuleCore.itemGenetics, 1), "sss", "sss", "sss", 's', GeneticsItems.EMPTY_SERUM.get(ModuleCore.itemGenetics, 1));
        recipeUtil.addRecipe("cylinder", FluidContainerType.CYLINDER.get(8), " g ", "g g", "   ", 'g', Blocks.field_150410_aZ);
        recipeUtil.addRecipe("integrated_circuit", GeneticsItems.IntegratedCircuit.get(ModuleCore.itemGenetics, 1), "l g", " c ", "g l", 'c', Mods.Forestry.stack("chipsets", 1, 1), 'l', new ItemStack(Items.field_151100_aR, 1, 4), 'g', "dustGlowstone");
        recipeUtil.addRecipe("integrated_casing", GeneticsItems.IntegratedCasing.get(ModuleCore.itemGenetics, 1), "ccc", "cdc", "ccc", 'c', GeneticsItems.IntegratedCircuit.get(ModuleCore.itemGenetics, 1), 'd', GeneticsItems.LaboratoryCasing.get(ModuleCore.itemGenetics, 1));
        recipeUtil.addRecipe("integrated_cpu", GeneticsItems.IntegratedCPU.get(ModuleCore.itemGenetics, 1), "ccc", "cdc", "ccc", 'c', GeneticsItems.IntegratedCircuit.get(ModuleCore.itemGenetics, 1), 'd', Items.field_151045_i);
        RecipeManagers.carpenterManager.addRecipe(100, Binnie.LIQUID.getFluidStack("water", 2000), ItemStack.field_190927_a, new ItemStack((Item)ModuleCore.database), new Object[] { "X#X", "YEY", "RDR", '#', Blocks.field_150410_aZ, 'X', Items.field_151045_i, 'Y', Items.field_151045_i, 'R', Items.field_151137_ax, 'D', Items.field_151061_bv, 'E', Blocks.field_150343_Z });
        GameRegistry.addSmelting((Item)ModuleCore.itemSequencer, GeneticsItems.EmptySequencer.get(ModuleCore.itemGenetics, 1), 0.0f);
        GameRegistry.addSmelting((Item)ModuleCore.itemSerum, GeneticsItems.EMPTY_SERUM.get(ModuleCore.itemGenetics, 1), 0.0f);
        GameRegistry.addSmelting((Item)ModuleCore.itemSerumArray, GeneticsItems.EMPTY_GENOME.get(ModuleCore.itemGenetics, 1), 0.0f);
        recipeUtil.addRecipe("analyst", new ItemStack((Item)ModuleCore.analyst), " c ", "cac", " d ", 'c', GeneticsItems.IntegratedCircuit.get(ModuleCore.itemGenetics, 1), 'a', Mods.Forestry.item("portable_alyzer"), 'd', new ItemStack(Items.field_151045_i));
        final RegistryRecipe recipe = RegistryRecipe.create(ModuleCore.registry, ModuleCore.itemGenetics);
        recipeUtil.addRecipe("registry", (IRecipe)recipe);
    }
    
    public void postInit() {
    }
}
