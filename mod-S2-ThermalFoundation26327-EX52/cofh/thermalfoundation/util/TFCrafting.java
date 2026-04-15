// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util;

import net.minecraft.potion.PotionHelper;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.init.PotionTypes;
import cofh.core.init.CorePotions;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.GameData;
import cofh.thermalfoundation.util.crafting.ShapelessPotionFillRecipeFactory;
import java.util.List;
import cofh.core.util.crafting.FluidIngredientFactory;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalfoundation.block.BlockGlassAlloy;
import cofh.thermalfoundation.block.BlockGlass;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.util.helpers.StringHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.RecipeHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.thermalfoundation.item.ItemMaterial;

public class TFCrafting
{
    public static void loadRecipes() {
        RecipeHelper.addSmelting(ItemMaterial.dustWoodCompressed, new ItemStack(Items.field_151044_h, 1, 1), 0.15f);
        RecipeHelper.addStorageRecipe(ItemMaterial.dustWoodCompressed, "dustWood");
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Items.field_151016_H), new Object[] { "dustCoal", "dustSulfur", "dustSaltpeter", "dustSaltpeter" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Items.field_151016_H), new Object[] { "dustCharcoal", "dustSulfur", "dustSaltpeter", "dustSaltpeter" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Blocks.field_150478_aa, 4), new Object[] { "X", "#", 'X', ItemMaterial.globRosin, '#', "stickWood" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack((Block)Blocks.field_150320_F), new Object[] { "S", "P", 'S', ItemMaterial.globRosin, 'P', Blocks.field_150331_J });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151058_ca, 2), new Object[] { "~~ ", "~O ", "  ~", '~', "string", 'O', ItemMaterial.globRosin });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Blocks.field_150478_aa, 4), new Object[] { "X", "#", 'X', ItemMaterial.globTar, '#', "stickWood" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack((Block)Blocks.field_150320_F), new Object[] { "S", "P", 'S', ItemMaterial.globTar, 'P', Blocks.field_150331_J });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151058_ca, 2), new Object[] { "~~ ", "~O ", "  ~", '~', "string", 'O', ItemMaterial.globTar });
        for (final String oreName : OreDictionary.getOreNames()) {
            if (oreName.length() > 3 && oreName.startsWith("ore")) {
                final String dustName = "dust" + StringHelper.titleCase(oreName.substring(3, oreName.length()));
                final String ingotName = "ingot" + StringHelper.titleCase(oreName.substring(3, oreName.length()));
                final String gemName = "gem" + StringHelper.titleCase(oreName.substring(3, oreName.length()));
                final List<ItemStack> registeredOre = (List<ItemStack>)OreDictionary.getOres(oreName, false);
                final List<ItemStack> registeredDust = (List<ItemStack>)OreDictionary.getOres(dustName, false);
                final List<ItemStack> registeredIngot = (List<ItemStack>)OreDictionary.getOres(ingotName, false);
                final List<ItemStack> registeredGem = (List<ItemStack>)OreDictionary.getOres(gemName, false);
                if (!registeredOre.isEmpty()) {
                    if (TFProps.enablePetrotheumCrafting && !registeredDust.isEmpty()) {
                        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredDust.get(0), 2), new Object[] { oreName, "dustPetrotheum" });
                        if (!registeredIngot.isEmpty()) {
                            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredDust.get(0), 1), new Object[] { ingotName, "dustPetrotheum" });
                        }
                    }
                    if (TFProps.enablePetrotheumCrafting && !registeredGem.isEmpty()) {
                        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredGem.get(0), 2), new Object[] { oreName, "dustPetrotheum" });
                    }
                    if (TFProps.enablePyrotheumCrafting && !registeredIngot.isEmpty()) {
                        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredIngot.get(0), 1), new Object[] { oreName, "dustPyrotheum" });
                        if (!registeredDust.isEmpty()) {
                            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredIngot.get(0), 1), new Object[] { dustName, "dustPyrotheum" });
                        }
                    }
                    if (TFProps.enablePetrotheumCrafting && TFProps.enablePyrotheumCrafting && !registeredDust.isEmpty() && !registeredIngot.isEmpty()) {
                        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack((ItemStack)registeredIngot.get(0), 2), new Object[] { oreName, "dustPetrotheum", "dustPyrotheum" });
                    }
                }
            }
        }
        if (TFProps.enablePyrotheumCrafting) {
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassLead), new Object[] { "dustLead", "dustObsidian", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassCopper), new Object[] { "dustCopper", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassTin), new Object[] { "dustTin", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassSilver), new Object[] { "dustSilver", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassLead), new Object[] { "dustLead", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassAluminum), new Object[] { "dustAluminum", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassNickel), new Object[] { "dustNickel", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassPlatinum), new Object[] { "dustPlatinum", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassIridium), new Object[] { "dustIridium", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlass.glassMithril), new Object[] { "dustMithril", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassSteel), new Object[] { "dustSteel", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassElectrum), new Object[] { "dustElectrum", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassInvar), new Object[] { "dustInvar", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassBronze), new Object[] { "dustBronze", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassConstantan), new Object[] { "dustConstantan", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassSignalum), new Object[] { "dustSignalum", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassLumium), new Object[] { "dustLumium", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(BlockGlassAlloy.glassEnderium), new Object[] { "dustEnderium", "blockGlassHardened", "dustObsidian", "dustPyrotheum" });
        }
        if (TFProps.enableCryotheumCrafting) {
            RecipeHelper.addShapelessFluidRecipe(ItemHelper.cloneStack(Blocks.field_150432_aD), new Object[] { new FluidIngredientFactory.FluidIngredient(FluidRegistry.WATER.getName()), "dustCryotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Blocks.field_150403_cj), new Object[] { ItemHelper.cloneStack(Blocks.field_150432_aD), "dustCryotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Items.field_151137_ax, 2), new Object[] { ItemMaterial.crystalRedstone, "dustCryotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Items.field_151114_aO), new Object[] { ItemMaterial.crystalGlowstone, "dustCryotheum" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(Items.field_151079_bi), new Object[] { ItemMaterial.crystalEnder, "dustCryotheum" });
            RecipeHelper.addShapelessFluidRecipe(ItemHelper.cloneStack(Items.field_151137_ax, 10), new Object[] { new FluidIngredientFactory.FluidIngredient("redstone"), "dustCryotheum" });
            RecipeHelper.addShapelessFluidRecipe(ItemHelper.cloneStack(Items.field_151114_aO, 4), new Object[] { new FluidIngredientFactory.FluidIngredient("glowstone"), "dustCryotheum" });
            RecipeHelper.addShapelessFluidRecipe(ItemHelper.cloneStack(Items.field_151079_bi, 4), new Object[] { new FluidIngredientFactory.FluidIngredient("ender"), "dustCryotheum" });
        }
        loadVanillaRecipes();
        loadPotions();
    }
    
    public static void addPotionFillRecipe(final ItemStack output, final Object... input) {
        final ResourceLocation location = RecipeHelper.getNameForRecipe(output);
        final ShapelessPotionFillRecipeFactory.ShapelessPotionFillRecipe recipe = new ShapelessPotionFillRecipeFactory.ShapelessPotionFillRecipe(location, output, input);
        recipe.setRegistryName(location);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static void loadVanillaRecipes() {
        if (TFProps.enableHorseArmorCrafting) {
            RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151138_bX), new Object[] { "I I", "LCL", "I I", 'C', "blockWool", 'L', Items.field_151116_aA, 'I', "ingotIron" });
            RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151136_bY), new Object[] { "I I", "LCL", "I I", 'C', "blockWool", 'L', Items.field_151116_aA, 'I', "ingotGold" });
            RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151125_bZ), new Object[] { "I I", "LCL", "I I", 'C', "blockWool", 'L', Items.field_151116_aA, 'I', "gemDiamond" });
        }
        if (TFProps.enableSaddleCrafting) {
            RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(Items.field_151141_av), new Object[] { "LLL", "LIL", "I I", 'I', "ingotIron", 'L', Items.field_151116_aA });
        }
    }
    
    public static void loadPotions() {
        if (!CorePotions.registered()) {
            return;
        }
        PotionHelper.func_193356_a(PotionTypes.field_185233_e, Ingredient.func_193369_a(new ItemStack[] { ItemMaterial.dustBasalz }), CorePotions.haste);
        PotionHelper.func_193356_a(PotionTypes.field_185233_e, Ingredient.func_193369_a(new ItemStack[] { ItemMaterial.dustObsidian }), CorePotions.resistance);
        PotionHelper.func_193356_a(PotionTypes.field_185233_e, Ingredient.func_193369_a(new ItemStack[] { ItemMaterial.dustBlitz }), CorePotions.levitation);
        PotionHelper.func_193356_a(PotionTypes.field_185233_e, Ingredient.func_193369_a(new ItemStack[] { ItemMaterial.dustBlizz }), CorePotions.absorption);
        PotionHelper.func_193357_a(PotionTypes.field_185233_e, Items.field_151166_bC, CorePotions.luck);
        PotionHelper.func_193357_a(CorePotions.luck, Items.field_151071_bq, CorePotions.unluck);
        PotionHelper.func_193357_a(PotionTypes.field_185220_C, Items.field_151071_bq, CorePotions.wither);
        PotionHelper.func_193357_a(CorePotions.haste, Items.field_151137_ax, CorePotions.hasteLong);
        PotionHelper.func_193357_a(CorePotions.resistance, Items.field_151137_ax, CorePotions.resistanceLong);
        PotionHelper.func_193357_a(CorePotions.levitation, Items.field_151137_ax, CorePotions.levitationLong);
        PotionHelper.func_193357_a(CorePotions.absorption, Items.field_151137_ax, CorePotions.absorptionLong);
        PotionHelper.func_193357_a(CorePotions.luck, Items.field_151137_ax, CorePotions.luckLong);
        PotionHelper.func_193357_a(CorePotions.unluck, Items.field_151137_ax, CorePotions.unluckLong);
        PotionHelper.func_193357_a(CorePotions.wither, Items.field_151137_ax, CorePotions.witherLong);
        PotionHelper.func_193357_a(CorePotions.haste, Items.field_151114_aO, CorePotions.hasteStrong);
        PotionHelper.func_193357_a(CorePotions.resistance, Items.field_151114_aO, CorePotions.resistanceStrong);
        PotionHelper.func_193357_a(CorePotions.absorption, Items.field_151114_aO, CorePotions.absorptionStrong);
        PotionHelper.func_193357_a(CorePotions.luck, Items.field_151114_aO, CorePotions.luckStrong);
        PotionHelper.func_193357_a(CorePotions.unluck, Items.field_151114_aO, CorePotions.unluckStrong);
        PotionHelper.func_193357_a(CorePotions.wither, Items.field_151114_aO, CorePotions.witherStrong);
    }
}
