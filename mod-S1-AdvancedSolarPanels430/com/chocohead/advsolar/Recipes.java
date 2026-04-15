// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import ic2.core.util.ConfigUtil;
import java.text.ParseException;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.recipe.IRecipeInputFactory;
import net.minecraftforge.fml.common.ModContainer;
import ic2.core.init.Rezepte;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.Loader;
import ic2.core.recipe.ColourCarryingRecipe;
import net.minecraft.block.Block;
import ic2.core.util.StackUtil;
import net.minecraft.init.Blocks;
import ic2.core.block.ITeBlock;
import com.chocohead.advsolar.tiles.TEs;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import ic2.api.item.IC2Items;
import com.chocohead.advsolar.items.ItemCraftingThings;
import net.minecraft.item.crafting.IRecipe;
import ic2.api.recipe.IRecipeInput;
import net.minecraft.item.Item;
import ic2.core.recipe.ArmorDyeingRecipe;
import com.chocohead.advsolar.items.ItemArmourSolarHelmet;

final class Recipes
{
    static void addCraftingRecipes() {
        addRecipe((IRecipe)new ArmorDyeingRecipe((IRecipeInput)new ArmorDyeingRecipe.RecipeInputClass(ItemArmourSolarHelmet.class) {
            protected boolean matches(final Item item) {
                return super.matches(item) && ((ItemArmourSolarHelmet)item).canBeDyed();
            }
        }));
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRIDIUM_IRON_PLATE), "III", "IPI", "III", 'I', "plateIron", 'P', "ingotIridium");
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.REINFORCED_IRIDIUM_IRON_PLATE), "ACA", "CIC", "ACA", 'A', IC2Items.getItem("crafting", "alloy"), 'C', IC2Items.getItem("crafting", "carbon_plate"), 'I', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRIDIUM_IRON_PLATE));
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_REINFORCED_PLATE), "RSR", "LIL", "RDR", 'R', Items.field_151137_ax, 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_PART), 'L', new ItemStack(Items.field_151100_aR, 1, 4), 'I', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.REINFORCED_IRIDIUM_IRON_PLATE), 'D', Items.field_151045_i);
        if (Configs.hardRecipes) {
            if (Configs.canCraftASP) {
                if (Configs.easyASPRecipe) {
                    addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), "PPP", "ASA", "CMC", 'P', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_GLASS_PANE), 'A', IC2Items.getItem("crafting", "alloy"), 'S', IC2Items.getItem("te", "solar_generator"), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'M', IC2Items.getItem("resource", "advanced_machine"));
                }
                else {
                    addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), "PPP", "ASA", "CIC", 'P', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_GLASS_PANE), 'A', IC2Items.getItem("crafting", "alloy"), 'S', IC2Items.getItem("te", "solar_generator"), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'I', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_REINFORCED_PLATE));
                }
            }
            if (Configs.canCraftHSP) {
                addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.hybrid_solar_panel), "PLP", "IAI", "CSC", 'P', IC2Items.getItem("crafting", "carbon_plate"), 'L', Blocks.field_150368_y, 'I', IC2Items.getItem("crafting", "iridium"), 'A', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM));
            }
            if (Configs.canCraftUHSP) {
                addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel), " L ", "CSC", "ECE", 'L', Blocks.field_150368_y, 'C', IC2Items.getItem("crafting", "coal_chunk"), 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), 'E', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM_ALLOY));
            }
        }
        else {
            if (Configs.canCraftASP) {
                if (Configs.easyASPRecipe) {
                    addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), "GGG", "ASA", "CMC", 'G', IC2Items.getItem("glass", "reinforced"), 'A', IC2Items.getItem("crafting", "alloy"), 'S', IC2Items.getItem("te", "solar_generator"), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'M', IC2Items.getItem("resource", "advanced_machine"));
                }
                else {
                    addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), "GGG", "ASA", "CPC", 'G', IC2Items.getItem("glass", "reinforced"), 'A', IC2Items.getItem("crafting", "alloy"), 'S', IC2Items.getItem("te", "solar_generator"), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'P', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_REINFORCED_PLATE));
                }
            }
            if (Configs.canCraftHSP) {
                addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.hybrid_solar_panel), "PLP", "IAI", "CSC", 'P', IC2Items.getItem("crafting", "carbon_plate"), 'L', Blocks.field_150368_y, 'I', IC2Items.getItem("crafting", "iridium"), 'A', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM));
            }
            if (Configs.canCraftUHSP) {
                addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel), " L ", "CSC", "ECE", 'L', Blocks.field_150368_y, 'C', IC2Items.getItem("crafting", "coal_chunk"), 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), 'E', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_ALLOY));
            }
        }
        if (Configs.canCraftUHSP) {
            addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel), "SSS", "SCS", "SSS", 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.hybrid_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"));
            addShapelessRecipe(StackUtil.setSize(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.hybrid_solar_panel), 8), AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel));
        }
        if (Configs.canCraftQSP) {
            addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.QUANTUM_CORE), "ANA", "NEN", "ANA", 'A', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM_ALLOY), 'N', Items.field_151156_bN, 'E', Items.field_151061_bv);
            addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.quantum_solar_panel), "SSS", "SQS", "SSS", 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel), 'Q', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.QUANTUM_CORE));
        }
        if (Configs.canCraftASH) {
            addShapedRecipe(new ItemStack(ASP_Items.ADVANCED_SOLAR_HELMET.getInstance()), " S ", "CNC", "GTG", 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.advanced_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'N', IC2Items.getItem("nano_helmet"), 'G', IC2Items.getItem("cable", "type:gold,insulation:2"), 'T', IC2Items.getItem("te", "lv_transformer"));
        }
        if (Configs.canCraftHSH) {
            addShapedColourRecipe(new ItemStack(ASP_Items.HYBRID_SOLAR_HELMET.getInstance()), " S ", "CQC", "GTG", 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.hybrid_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'Q', IC2Items.getItem("quantum_helmet"), 'G', IC2Items.getItem("cable", "type:glass,insulation:0"), 'T', IC2Items.getItem("te", "hv_transformer"));
        }
        if (Configs.canCraftUHSH) {
            addShapedColourRecipe(new ItemStack(ASP_Items.ULTIMATE_HYBRID_SOLAR_HELMET.getInstance()), " S ", "CQC", "GTG", 'S', AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'Q', IC2Items.getItem("quantum_helmet"), 'G', IC2Items.getItem("cable", "type:glass,insulation:0"), 'T', IC2Items.getItem("te", "hv_transformer"));
            addShapelessRecipe(new ItemStack(ASP_Items.ULTIMATE_HYBRID_SOLAR_HELMET.getInstance()), ASP_Items.HYBRID_SOLAR_HELMET.getInstance(), AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.ultimate_solar_panel));
        }
        if (Configs.canCraftMT) {
            addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.MT_CORE), "PRP", "P P", "PRP", 'P', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_GLASS_PANE), 'R', IC2Items.getItem("thick_neutron_reflector"));
            addShapedRecipe(AdvancedSolarPanels.machines.getItemStack((ITeBlock)TEs.molecular_transformer), "MTM", "CcC", "MTM", 'M', IC2Items.getItem("resource", "advanced_machine"), 'T', IC2Items.getItem("te", "ev_transformer"), 'C', IC2Items.getItem("crafting", "advanced_circuit"), 'c', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.MT_CORE));
        }
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_URANIUM), " G ", "GUG", " G ", 'G', Items.field_151114_aO, 'U', "ingotUranium");
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_GLASS_PANE), "GGG", "UDU", "GGG", 'G', IC2Items.getItem("glass", "reinforced"), 'U', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_URANIUM), 'D', Items.field_151114_aO);
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM), "UUU", "USU", "UUU", 'U', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRRADIANT_URANIUM), 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM));
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM_ALLOY), " S ", "SAS", " S ", 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.ENRICHED_SUNNARIUM), 'A', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_ALLOY));
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_ALLOY), "III", "ISI", "III", 'I', IC2Items.getItem("crafting", "iridium"), 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM));
        addShapedRecipe(ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM), "SSS", "SSS", "SSS", 'S', ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.SUNNARIUM_PART));
        if (Configs.canCraftDoubleSlabs) {
            addShapelessRecipe(new ItemStack(ASP_Items.DOUBLE_STONE_SLAB.getInstance(), 1, 0), new ItemStack((Block)Blocks.field_150333_U, 1, 0), new ItemStack((Block)Blocks.field_150333_U, 1, 0));
        }
    }
    
    private static void addShapedRecipe(final ItemStack output, final Object... inputs) {
        ic2.api.recipe.Recipes.advRecipes.addRecipe(output, inputs);
    }
    
    private static void addShapedColourRecipe(final ItemStack output, final Object... inputs) {
        ColourCarryingRecipe.addAndRegister(output, inputs);
    }
    
    private static void addShapelessRecipe(final ItemStack output, final Object... inputs) {
        ic2.api.recipe.Recipes.advRecipes.addShapelessRecipe(output, inputs);
    }
    
    private static void addRecipe(final IRecipe recipe) {
        final ModContainer us = Loader.instance().activeModContainer();
        Loader.instance().getActiveModList().stream().filter(mod -> "ic2".equals(mod.getModId())).findFirst().ifPresent(Loader.instance()::setActiveModContainer);
        Rezepte.registerRecipe(recipe);
        Loader.instance().setActiveModContainer(us);
    }
    
    static void addMachineRecipes() {
        final IRecipeInputFactory input = ic2.api.recipe.Recipes.inputFactory;
        addCompressorRecipe(input.forStack(IC2Items.getItem("misc_resource", "iridium_ore")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRIDIUM_INGOT));
        addExtrudingRecipe(input.forStack(IC2Items.getItem("crafting", "iridium")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.IRIDIUM_INGOT));
        addCompressorRecipe(input.forStack(IC2Items.getItem("resource", "uranium_ore")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.URANIUM_INGOT));
        addCompressorRecipe(input.forStack(IC2Items.getItem("crushed", "uranium")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.URANIUM_INGOT));
        addCompressorRecipe(input.forStack(IC2Items.getItem("purified", "uranium")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.URANIUM_INGOT));
        addCompressorRecipe(input.forStack(IC2Items.getItem("nuclear", "uranium")), ASP_Items.CRAFTING.getItemStack(ItemCraftingThings.CraftingTypes.URANIUM_INGOT));
    }
    
    private static void addCompressorRecipe(final IRecipeInput input, final ItemStack output) {
        ic2.api.recipe.Recipes.compressor.addRecipe(input, (NBTTagCompound)null, false, new ItemStack[] { output });
    }
    
    private static void addExtrudingRecipe(final IRecipeInput input, final ItemStack output) {
        ic2.api.recipe.Recipes.metalformerExtruding.addRecipe(input, (NBTTagCompound)null, false, new ItemStack[] { output });
    }
    
    static void addMolecularTransformerRecipes() {
        AdvancedSolarPanels.log.info("Loading Molecular Transformer recipes from file");
        int successes = 0;
        for (final MTRecipe recipe : Configs.MTRecipes) {
            try {
                if (decodeLine(recipe.lineNumber, recipe.parts)) {
                    ++successes;
                }
            }
            catch (final ParseException e) {
                AdvancedSolarPanels.log.warn("Skipping line " + recipe.lineNumber + " due to an error parsing", (Throwable)e);
            }
        }
        AdvancedSolarPanels.log.info("Load complete, successfully loaded {} out of {}.", (Object)successes, (Object)Configs.MTRecipes.length);
    }
    
    private static boolean decodeLine(final int number, final String[] parts) throws ParseException {
        final IRecipeInput input = ConfigUtil.asRecipeInputWithAmount(parts[0].trim());
        if (input == null) {
            AdvancedSolarPanels.log.warn("Skipping line {} as the input ({}) cannot be resolved", (Object)number, (Object)parts[0].trim());
            return false;
        }
        ItemStack output = ConfigUtil.asStackWithAmount(parts[1].trim());
        if (output == null) {
            final String attempt = parts[1].trim();
            if (attempt.startsWith("OreDict:")) {
                final List<ItemStack> potentialOptions = (List<ItemStack>)OreDictionary.getOres(attempt.substring(attempt.indexOf(58) + 1).trim());
                if (!potentialOptions.isEmpty()) {
                    output = potentialOptions.get(0);
                    AdvancedSolarPanels.log.debug("Continued on line {} as the output ({}) could be resolved to {}", (Object)number, (Object)attempt, (Object)output);
                }
            }
            if (output == null) {
                AdvancedSolarPanels.log.warn("Skipping line {} as the output ({}) cannot be resolved", (Object)number, (Object)attempt);
                return false;
            }
        }
        int energy;
        try {
            energy = Integer.parseInt(parts[2].trim());
        }
        catch (final NumberFormatException e) {
            AdvancedSolarPanels.log.warn("Skipping line {} as the energy ({}) cannot be resolved to a number", (Object)number, (Object)parts[2].trim());
            return false;
        }
        if (!IMolecularTransformerRecipeManager.RECIPES.addRecipe(input, energy, output, false)) {
            AdvancedSolarPanels.log.warn("Skipping line {} as the recipe is a duplicate", (Object)number);
            return false;
        }
        return true;
    }
}
