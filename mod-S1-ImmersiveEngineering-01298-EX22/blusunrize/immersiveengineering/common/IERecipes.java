// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.IEApi;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import net.minecraftforge.fml.common.registry.GameRegistry;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import blusunrize.immersiveengineering.common.crafting.MetalPressUnpackingRecipe;
import blusunrize.immersiveengineering.common.crafting.MetalPressPackingRecipe;
import blusunrize.immersiveengineering.common.items.ItemGraphiteElectrode;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import net.minecraft.item.crafting.FurnaceRecipes;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.crafting.RecipeFlareBullets;
import blusunrize.immersiveengineering.common.crafting.RecipePotionBullets;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.init.Items;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import blusunrize.immersiveengineering.common.items.ItemIEBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import blusunrize.immersiveengineering.common.crafting.RecipeRGBColouration;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.cloth.BlockTypes_ClothDevice;
import blusunrize.immersiveengineering.common.crafting.RecipePowerpack;
import blusunrize.immersiveengineering.common.crafting.RecipeEarmuffs;
import blusunrize.immersiveengineering.common.crafting.RecipeShaderBags;
import blusunrize.immersiveengineering.common.crafting.RecipeJerrycan;
import blusunrize.immersiveengineering.common.crafting.RecipeSpeeloader;
import blusunrize.immersiveengineering.common.crafting.RecipeRevolver;
import blusunrize.immersiveengineering.common.crafting.RecipeBannerAdvanced;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.HashSet;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.HashMap;

public class IERecipes
{
    public static HashMap<String, ItemStack> oreOutputModifier;
    public static HashMap<String, Object[]> oreOutputSecondaries;
    public static ArrayList<String> hammerCrushingList;
    public static HashMap<String, ItemStack> arcOutputModifier;
    public static HashSet<String> arcBlacklist;
    
    public static void initCraftingRecipes(final IForgeRegistry<IRecipe> registry) {
        registry.register(new RecipeBannerAdvanced().setRegistryName("immersiveengineering", "banners"));
        registry.register(new RecipeRevolver().setRegistryName("immersiveengineering", "revolver_loop"));
        registry.register(new RecipeSpeeloader().setRegistryName("immersiveengineering", "speedloader_load"));
        registry.register(new RecipeJerrycan().setRegistryName("immersiveengineering", "jerrycan"));
        registry.register(new RecipeShaderBags().setRegistryName("immersiveengineering", "shader_bags"));
        registry.register(new RecipeEarmuffs().setRegistryName("immersiveengineering", "earmuffs"));
        registry.register(new RecipePowerpack().setRegistryName("immersiveengineering", "powerpack"));
        final ItemStack stripCurtain = new ItemStack((Block)IEContent.blockClothDevice, 1, BlockTypes_ClothDevice.STRIPCURTAIN.getMeta());
        registry.register(new RecipeRGBColouration(s -> OreDictionary.itemMatches(stripCurtain, s, true), s -> ItemNBTHelper.hasKey(s, "colour") ? ItemNBTHelper.getInt(s, "colour") : 16777215, (s, i) -> ItemNBTHelper.setInt(s, "colour", i)).setRegistryName("immersiveengineering", "stripcurtain_colour"));
    }
    
    public static void addShapelessOredictRecipe(String registryName, final ItemStack output, final Object... recipe) {
        final ShapelessOreRecipe sor = new ShapelessOreRecipe((ResourceLocation)null, output, recipe);
        if (registryName == null) {
            registryName = "immersiveengineering:";
            if (output.func_77973_b() instanceof ItemIEBase) {
                registryName = registryName + ((ItemIEBase)output.func_77973_b()).itemName + "_" + ((ItemIEBase)output.func_77973_b()).getSubNames()[output.func_77960_j()] + "*" + output.func_190916_E();
            }
            else {
                final int idx = output.func_77977_a().lastIndexOf(":");
                registryName = registryName + output.func_77977_a().substring((idx < 0) ? 0 : idx) + "_" + output.func_77960_j() + "*" + output.func_190916_E();
            }
        }
        else if (!registryName.startsWith("immersiveengineering")) {
            registryName = "immersiveengineering:" + registryName;
        }
        ForgeRegistries.RECIPES.register(sor.setRegistryName(registryName));
    }
    
    public static void initBlueprintRecipes() {
        BlueprintCraftingRecipe.addRecipe("components", new ItemStack((Item)IEContent.itemMaterial, 1, 8), "plateIron", "plateIron", "ingotCopper");
        BlueprintCraftingRecipe.addRecipe("components", new ItemStack((Item)IEContent.itemMaterial, 1, 9), "plateSteel", "plateSteel", "ingotCopper");
        BlueprintCraftingRecipe.addRecipe("components", new ItemStack((Item)IEContent.itemMaterial, 3, 26), "blockGlass", "plateNickel", "wireCopper", "dustRedstone");
        BlueprintCraftingRecipe.addRecipe("components", new ItemStack((Item)IEContent.itemMaterial, 1, 27), new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.INSULATING_GLASS.getMeta()), "plateCopper", "electronTube", "electronTube");
        for (int i = 0; i < IEContent.itemMold.getSubNames().length; ++i) {
            if (!IEContent.itemMold.isMetaHidden(i)) {
                BlueprintCraftingRecipe.addRecipe("molds", new ItemStack((Item)IEContent.itemMold, 1, i), "plateSteel", "plateSteel", "plateSteel", "plateSteel", "plateSteel", new ItemStack((Item)IEContent.itemTool, 1, 1));
            }
        }
        ItemStack bullet = BulletHandler.getBulletStack("casull");
        BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, "nuggetLead", "nuggetLead");
        bullet = BulletHandler.getBulletStack("armorPiercing");
        BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, "nuggetSteel", "nuggetSteel", "nuggetConstantan", "nuggetConstantan");
        if (ApiUtils.isExistingOreName("nuggetTungsten")) {
            BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, "nuggetTungsten", "nuggetTungsten");
        }
        bullet = BulletHandler.getBulletStack("silver");
        BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, "nuggetLead", "nuggetLead", "nuggetSilver");
        bullet = BulletHandler.getBulletStack("buckshot");
        BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, "dustIron");
        bullet = BulletHandler.getBulletStack("HE");
        BlueprintCraftingRecipe.addRecipe("bullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, Blocks.field_150335_W);
        bullet = BulletHandler.getBulletStack("dragonsbreath");
        BlueprintCraftingRecipe.addRecipe("specialBullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, "dustAluminum", "dustAluminum");
        bullet = BulletHandler.getBulletStack("potion");
        BlueprintCraftingRecipe.addRecipe("specialBullet", bullet, new ItemStack((Item)IEContent.itemBullet, 1, 0), Items.field_151016_H, Items.field_151069_bo);
        ForgeRegistries.RECIPES.register(new RecipePotionBullets().setRegistryName("immersiveengineering", "bullet_potion"));
        bullet = BulletHandler.getBulletStack("flare");
        ItemNBTHelper.setInt(bullet, "flareColour", 13381126);
        BlueprintCraftingRecipe.addRecipe("specialBullet", bullet.func_77946_l(), new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, "dustAluminum", "dyeRed");
        ItemNBTHelper.setInt(bullet, "flareColour", 2925323);
        BlueprintCraftingRecipe.addRecipe("specialBullet", bullet.func_77946_l(), new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, "dustAluminum", "dyeGreen");
        ItemNBTHelper.setInt(bullet, "flareColour", 16777090);
        BlueprintCraftingRecipe.addRecipe("specialBullet", bullet.func_77946_l(), new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, "dustAluminum", "dyeYellow");
        ForgeRegistries.RECIPES.register(new RecipeFlareBullets().setRegistryName("immersiveengineering", "potion_flare"));
        if (!BulletHandler.homingCartridges.isEmpty()) {
            bullet = BulletHandler.getBulletStack("wolfpack");
            final ArrayList<ItemStack> homingCartridges = new ArrayList<ItemStack>();
            for (final String s : BulletHandler.homingCartridges) {
                homingCartridges.add(BulletHandler.getBulletStack(s));
            }
            BlueprintCraftingRecipe.addRecipe("specialBullet", bullet.func_77946_l(), new ItemStack((Item)IEContent.itemBullet, 1, 1), Items.field_151016_H, homingCartridges, homingCartridges, homingCartridges, homingCartridges);
        }
        BlueprintCraftingRecipe.addVillagerTrade("bullet", new ItemStack(Items.field_151166_bC, 1, 2));
        BlueprintCraftingRecipe.addVillagerTrade("specialBullet", new ItemStack(Items.field_151166_bC, 1, 7));
        BlueprintCraftingRecipe.addRecipe("electrode", new ItemStack((Item)IEContent.itemGraphiteElectrode), "ingotHOPGraphite", "ingotHOPGraphite", "ingotHOPGraphite", "ingotHOPGraphite");
        BlueprintCraftingRecipe.addVillagerTrade("electrode", new ItemStack(Items.field_151166_bC, 1, 18));
    }
    
    public static void initFurnaceRecipes() {
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 0), new ItemStack((Item)IEContent.itemMetal, 1, 0), 0.3f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 1), new ItemStack((Item)IEContent.itemMetal, 1, 1), 0.3f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 2), new ItemStack((Item)IEContent.itemMetal, 1, 2), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 3), new ItemStack((Item)IEContent.itemMetal, 1, 3), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 4), new ItemStack((Item)IEContent.itemMetal, 1, 4), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Block)IEContent.blockOre, 1, 5), new ItemStack((Item)IEContent.itemMetal, 1, 5), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 9), new ItemStack((Item)IEContent.itemMetal, 1, 0), 0.3f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 10), new ItemStack((Item)IEContent.itemMetal, 1, 1), 0.3f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 11), new ItemStack((Item)IEContent.itemMetal, 1, 2), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 12), new ItemStack((Item)IEContent.itemMetal, 1, 3), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 13), new ItemStack((Item)IEContent.itemMetal, 1, 4), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 14), new ItemStack((Item)IEContent.itemMetal, 1, 5), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 15), new ItemStack((Item)IEContent.itemMetal, 1, 6), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 16), new ItemStack((Item)IEContent.itemMetal, 1, 7), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 17), new ItemStack((Item)IEContent.itemMetal, 1, 8), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 18), new ItemStack(Items.field_151042_j), 0.7f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMetal, 1, 19), new ItemStack(Items.field_151043_k), 1.0f);
        FurnaceRecipes.func_77602_a().func_151394_a(new ItemStack((Item)IEContent.itemMaterial, 1, 18), new ItemStack((Item)IEContent.itemMaterial, 1, 19), 0.5f);
    }
    
    public static void initBlastFurnaceRecipes() {
        BlastFurnaceRecipe.addRecipe(new ItemStack((Item)IEContent.itemMetal, 1, 8), "ingotIron", 1200, new ItemStack((Item)IEContent.itemMaterial, 1, 7));
        BlastFurnaceRecipe.addRecipe(new ItemStack((Block)IEContent.blockStorage, 1, 8), "blockIron", 10800, new ItemStack((Item)IEContent.itemMaterial, 9, 7));
        BlastFurnaceRecipe.addBlastFuel("fuelCoke", 1200);
        BlastFurnaceRecipe.addBlastFuel("blockFuelCoke", 12000);
        BlastFurnaceRecipe.addBlastFuel("charcoal", 300);
        BlastFurnaceRecipe.addBlastFuel("blockCharcoal", 3000);
    }
    
    public static void initMetalPressRecipes() {
        MetalPressRecipe.addRecipe(new ItemStack((Item)IEContent.itemBullet, 2, 0), "ingotCopper", new ItemStack((Item)IEContent.itemMold, 1, 3), 2400);
        final ItemStack shoddyElectrode = new ItemStack((Item)IEContent.itemGraphiteElectrode);
        shoddyElectrode.func_77964_b(ItemGraphiteElectrode.electrodeMaxDamage / 2);
        MetalPressRecipe.addRecipe(shoddyElectrode, "ingotHOPGraphite", new ItemStack((Item)IEContent.itemMold, 1, 2), 4800).setInputSize(4);
        MetalPressRecipe.addRecipe(new ItemStack(Items.field_151127_ba, 9), new ItemStack(Blocks.field_150440_ba), new ItemStack((Item)IEContent.itemMold, 1, 7), 3200);
        ComparableItemStack mold = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 5), false);
        MetalPressRecipe.recipeList.put((Object)mold, (Object)new MetalPressPackingRecipe(mold, 3200, 2));
        mold = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 6), false);
        MetalPressRecipe.recipeList.put((Object)mold, (Object)new MetalPressPackingRecipe(mold, 3200, 3));
        mold = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 7), false);
        MetalPressRecipe.recipeList.put((Object)mold, (Object)new MetalPressUnpackingRecipe(mold, 3200));
    }
    
    public static void initCrusherRecipes() {
        IERecipes.oreOutputSecondaries.put("Iron", new Object[] { "dustNickel", 0.1f });
        IERecipes.oreOutputSecondaries.put("Gold", new Object[] { "crystalCinnabar", 0.05f });
        IERecipes.oreOutputSecondaries.put("Copper", new Object[] { "dustGold", 0.1f });
        IERecipes.oreOutputSecondaries.put("Lead", new Object[] { "dustSilver", 0.1f });
        IERecipes.oreOutputSecondaries.put("Silver", new Object[] { "dustLead", 0.1f });
        IERecipes.oreOutputSecondaries.put("Nickel", new Object[] { "dustPlatinum", 0.1f });
        IERecipes.oreOutputModifier.put("Lapis", new ItemStack(Items.field_151100_aR, 9, 4));
        IERecipes.oreOutputSecondaries.put("Lapis", new Object[] { "dustSulfur", 0.15f });
        IERecipes.oreOutputModifier.put("Diamond", new ItemStack(Items.field_151045_i, 2));
        IERecipes.oreOutputModifier.put("Redstone", new ItemStack(Items.field_151137_ax, 6));
        IERecipes.oreOutputSecondaries.put("Redstone", new Object[] { "crystalCinnabar", 0.25f });
        IERecipes.oreOutputModifier.put("Emerald", new ItemStack(Items.field_151166_bC, 2));
        IERecipes.oreOutputModifier.put("Quartz", new ItemStack(Items.field_151128_bU, 3));
        IERecipes.oreOutputSecondaries.put("Quartz", new Object[] { "dustSulfur", 0.15f });
        IERecipes.oreOutputModifier.put("Coal", new ItemStack(Items.field_151044_h, 4));
        IERecipes.oreOutputSecondaries.put("Platinum", new Object[] { "dustNickel", 0.1f });
        IERecipes.oreOutputSecondaries.put("Tungsten", new Object[] { "dustManganese", 0.1f });
        IERecipes.oreOutputSecondaries.put("Uranium", new Object[] { "dustLead", 0.1f });
        IERecipes.oreOutputSecondaries.put("Yellorium", new Object[] { "dustLead", 0.1f });
        IERecipes.oreOutputSecondaries.put("Plutonium", new Object[] { "dustUranium", 0.1f });
        Item item = (Item)GameRegistry.findRegistry((Class)Item.class).getValue(new ResourceLocation("IC2", "itemOreIridium"));
        IERecipes.oreOutputSecondaries.put("Osmium", new Object[] { item, 0.01f });
        IERecipes.oreOutputSecondaries.put("Iridium", new Object[] { "dustPlatium", 0.1f });
        IERecipes.oreOutputSecondaries.put("FzDarkIron", new Object[] { "dustIron", 0.1f });
        item = (Item)GameRegistry.findRegistry((Class)Item.class).getValue(new ResourceLocation("Railcraft", "firestone.raw"));
        if (item != null) {
            IERecipes.oreOutputModifier.put("Firestone", new ItemStack(item));
        }
        IERecipes.oreOutputSecondaries.put("Nikolite", new Object[] { Items.field_151045_i, 0.025f });
        addCrusherRecipe(new ItemStack(Blocks.field_150351_n), "cobblestone", 1600, new Object[0]);
        addCrusherRecipe(new ItemStack((Block)Blocks.field_150354_m), Blocks.field_150351_n, 1600, new Object[0]);
        addCrusherRecipe(new ItemStack((Block)Blocks.field_150354_m), "itemSlag", 1600, new Object[0]);
        addCrusherRecipe(new ItemStack((Block)Blocks.field_150354_m), "blockGlass", 3200, new Object[0]);
        addCrusherRecipe(new ItemStack((Block)Blocks.field_150354_m, 2), "sandstone", 1600, new ItemStack((Item)IEContent.itemMaterial, 1, 24), 0.5f);
        addCrusherRecipe(new ItemStack(Items.field_151119_aD, 4), "blockClay", 1600, new Object[0]);
        addCrusherRecipe(new ItemStack(Items.field_151128_bU, 4), "blockQuartz", 3200, new Object[0]);
        addCrusherRecipe(new ItemStack(Items.field_151114_aO, 4), "glowstone", 3200, new Object[0]);
        addCrusherRecipe(new ItemStack(Items.field_151065_br, 4), "rodBlaze", 3200, new ItemStack((Item)IEContent.itemMaterial, 1, 25), 0.5f);
        addCrusherRecipe(new ItemStack(Items.field_151100_aR, 6, 15), Items.field_151103_aS, 3200, new Object[0]);
        addCrusherRecipe(new ItemStack((Item)IEContent.itemMaterial, 1, 17), "fuelCoke", 2400, new Object[0]);
        addCrusherRecipe(new ItemStack((Item)IEContent.itemMaterial, 9, 17), "blockFuelCoke", 4800, new Object[0]);
        addItemToOreDictCrusherRecipe("dustCoal", 1, new ItemStack(Items.field_151044_h), 2400);
        addItemToOreDictCrusherRecipe("dustObsidian", 4, Blocks.field_150343_Z, 6000);
        for (int i = 0; i < 16; ++i) {
            final CrusherRecipe r = CrusherRecipe.addRecipe(new ItemStack(Items.field_151007_F, 4), new ItemStack(Blocks.field_150325_L, 1, i), 3200);
            if (i != 0) {
                r.addToSecondaryOutput(new ItemStack(Items.field_151100_aR, 1, 15 - i), 0.05f);
            }
        }
    }
    
    public static void postInitOreDictRecipes() {
        final boolean allowHammerCrushing = !Config.IEConfig.Tools.disableHammerCrushing;
        final ComparableItemStack compMoldPlate = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 0), false);
        final ComparableItemStack compMoldGear = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 1), false);
        final ComparableItemStack compMoldRod = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 2), false);
        final ComparableItemStack compMoldWire = ApiUtils.createComparableItemStack(new ItemStack((Item)IEContent.itemMold, 1, 4), false);
        for (final String name : OreDictionary.getOreNames()) {
            if (ApiUtils.isExistingOreName(name)) {
                if (name.startsWith("ore")) {
                    final String ore = name.substring("ore".length());
                    ItemStack out = IERecipes.oreOutputModifier.get(ore);
                    if (out == null || out.func_190926_b()) {
                        if (ApiUtils.isExistingOreName("gem" + ore)) {
                            out = Utils.copyStackWithAmount(IEApi.getPreferredOreStack("gem" + ore), 2);
                        }
                        else if (ApiUtils.isExistingOreName("dust" + ore)) {
                            final ItemStack preferredDust = IEApi.getPreferredOreStack("dust" + ore);
                            out = Utils.copyStackWithAmount(preferredDust, 2);
                            if (allowHammerCrushing) {
                                addShapelessOredictRecipe("hammercrushing_" + ore, preferredDust, name, new ItemStack((Item)IEContent.itemTool));
                                IERecipes.hammerCrushingList.add(ore);
                            }
                        }
                    }
                    if (out != null && !out.func_190926_b()) {
                        final Object[] secondaries = IERecipes.oreOutputSecondaries.get(ore);
                        final Object s = (secondaries != null && secondaries.length > 1) ? secondaries[0] : null;
                        final Float f = (Float)((secondaries != null && secondaries.length > 1 && secondaries[1] instanceof Float) ? secondaries[1] : 0.0f);
                        addOreProcessingRecipe(out, ore, 6000, true, s, f);
                    }
                    out = IERecipes.arcOutputModifier.get(ore);
                    if ((out == null || out.func_190926_b()) && ApiUtils.isExistingOreName("ingot" + ore)) {
                        out = Utils.copyStackWithAmount(IEApi.getPreferredOreStack("ingot" + ore), 2);
                    }
                    if (out != null && !out.func_190926_b() && !IERecipes.arcBlacklist.contains(ore)) {
                        addArcOreSmelting(out, ore);
                    }
                }
                else if (name.startsWith("gem")) {
                    final String ore = name.substring("gem".length());
                    if (ApiUtils.isExistingOreName("dust" + ore)) {
                        addCrusherRecipe(IEApi.getPreferredOreStack("dust" + ore), "gem" + ore, 6000, null, 0);
                    }
                }
                else if (name.startsWith("dust")) {
                    final String ore = name.substring("dust".length());
                    ItemStack out = IERecipes.arcOutputModifier.get(ore);
                    if (out == null || out.func_190926_b()) {
                        if (ApiUtils.isExistingOreName("ingot" + ore)) {
                            out = IEApi.getPreferredOreStack("ingot" + ore);
                        }
                    }
                    else {
                        out = Utils.copyStackWithAmount(out, out.func_190916_E() / 2);
                    }
                    if (out != null && !out.func_190926_b() && !IERecipes.arcBlacklist.contains(ore)) {
                        addArcRecipe(out, "dust" + ore, 100, 512, ItemStack.field_190927_a, new Object[0]);
                    }
                    if (ApiUtils.isExistingOreName("ingot" + ore)) {
                        addCrusherRecipe(IEApi.getPreferredOreStack("dust" + ore), "ingot" + ore, 3600, null, 0);
                    }
                }
                else if (name.startsWith("plate")) {
                    final String ore = name.substring("plate".length());
                    if (ApiUtils.isExistingOreName("ingot" + ore)) {
                        MetalPressRecipe.addRecipe(IEApi.getPreferredOreStack(name), "ingot" + ore, compMoldPlate, 2400);
                    }
                }
                else if (name.startsWith("gear")) {
                    IEContent.itemMold.setMetaUnhidden(1);
                    final String ore = name.substring("gear".length());
                    if (ApiUtils.isExistingOreName("ingot" + ore)) {
                        MetalPressRecipe.addRecipe(IEApi.getPreferredOreStack(name), "ingot" + ore, compMoldGear, 2400).setInputSize(4);
                    }
                }
                else if (name.startsWith("stick") || name.startsWith("rod")) {
                    final String ore = name.startsWith("stick") ? name.substring("stick".length()) : name.substring("rod".length());
                    final boolean priorityStick = !name.startsWith("rod") || !ApiUtils.isExistingOreName("stick" + ore);
                    if (priorityStick && ApiUtils.isExistingOreName("ingot" + ore)) {
                        MetalPressRecipe.addRecipe(Utils.copyStackWithAmount(IEApi.getPreferredOreStack(name), 2), "ingot" + ore, compMoldRod, 2400);
                    }
                }
                else if (name.startsWith("wire")) {
                    final String ore = name.substring("wire".length());
                    if (ApiUtils.isExistingOreName("ingot" + ore)) {
                        MetalPressRecipe.addRecipe(Utils.copyStackWithAmount(IEApi.getPreferredOreStack(name), 2), "ingot" + ore, compMoldWire, 2400);
                    }
                }
            }
        }
        Config.manual_bool.put("crushingOreRecipe", !IERecipes.hammerCrushingList.isEmpty());
    }
    
    public static CrusherRecipe addCrusherRecipe(final ItemStack output, final Object input, final int energy, final Object... secondary) {
        final CrusherRecipe r = CrusherRecipe.addRecipe(output, input, energy);
        if (secondary != null && secondary.length > 0) {
            r.addToSecondaryOutput(secondary);
        }
        return r;
    }
    
    public static void addOreProcessingRecipe(final ItemStack output, final String ore, final int energy, final boolean ingot, final Object secondary, final float secChance) {
        if (ingot && ApiUtils.isExistingOreName("ingot" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(output, output.func_190916_E() / 2), "ingot" + ore, (int)(energy * 0.6f), new Object[0]);
        }
        if (ApiUtils.isExistingOreName("ore" + ore)) {
            addCrusherRecipe(output, "ore" + ore, energy, secondary, secChance);
        }
        if (ApiUtils.isExistingOreName("oreNetherrack" + ore)) {
            addCrusherRecipe(output, "oreNetherrack" + ore, energy, secondary, secChance, new ItemStack(Blocks.field_150424_aL), 0.15f);
        }
        if (ApiUtils.isExistingOreName("oreEndstone" + ore)) {
            addCrusherRecipe(output, "oreEndstone" + ore, energy, secondary, secChance, "dustEndstone", 0.5f);
        }
        if (ApiUtils.isExistingOreName("oreBlackgranite" + ore)) {
            addCrusherRecipe(output, "oreBlackgranite" + ore, energy, secondary, secChance, "dustGraniteBlack", 0.5f);
        }
        if (ApiUtils.isExistingOreName("oreRedgranite" + ore)) {
            addCrusherRecipe(output, "oreRedgranite" + ore, energy, secondary, secChance, "dustGraniteBlack", 0.5f);
        }
    }
    
    public static void addOreDictCrusherRecipe(final String ore, final Object secondary, final float chance) {
        if (!ApiUtils.isExistingOreName("dust" + ore)) {
            return;
        }
        final ItemStack dust = IEApi.getPreferredOreStack("dust" + ore);
        if (dust.func_190926_b()) {
            return;
        }
        if (ApiUtils.isExistingOreName("ore" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 2), "ore" + ore, 6000, secondary, chance);
        }
        if (ApiUtils.isExistingOreName("ingot" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 1), "ingot" + ore, 3600, new Object[0]);
        }
        if (ApiUtils.isExistingOreName("oreNetherrack" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 2), "oreNetherrack" + ore, 6000, secondary, chance, new ItemStack(Blocks.field_150424_aL), 0.15f);
        }
        if (ApiUtils.isExistingOreName("oreEndstone" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 2), "oreEndstone" + ore, 6000, secondary, chance, "dustEndstone", 0.5f);
        }
        if (ApiUtils.isExistingOreName("oreBlackgranite" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 2), "oreBlackgranite" + ore, 6000, secondary, chance, "dustGraniteBlack", 0.5f);
        }
        if (ApiUtils.isExistingOreName("oreRedgranite" + ore)) {
            addCrusherRecipe(Utils.copyStackWithAmount(dust, 2), "oreRedgranite" + ore, 6000, secondary, chance, "dustGraniteRed", 0.5f);
        }
    }
    
    public static CrusherRecipe addItemToOreDictCrusherRecipe(final String oreName, final int outSize, final Object input, final int energy) {
        if (!ApiUtils.isExistingOreName(oreName)) {
            return null;
        }
        final ItemStack out = IEApi.getPreferredOreStack(oreName);
        if (out.func_190926_b()) {
            return null;
        }
        return CrusherRecipe.addRecipe(Utils.copyStackWithAmount(out, outSize), input, energy);
    }
    
    public static void initAlloySmeltingRecipes() {
        addAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 6), "Copper", 1, "Nickel", 1, 200);
        addAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 7), "Gold", 1, "Silver", 1, 200);
        addOreDictAlloyingRecipe("ingotInvar", 3, "Iron", 2, "Nickel", 1, 200);
        addOreDictAlloyingRecipe("ingotBronze", 4, "Copper", 3, "Tin", 1, 200);
        addOreDictAlloyingRecipe("ingotBrass", 4, "Copper", 3, "Zinc", 1, 200);
        addOreDictAlloyingRecipe("ingotBlueAlloy", 1, "Silver", 1, "Nikolite", 4, 200);
        addOreDictAlloyingRecipe("ingotRedAlloy", 1, "Copper", 1, "Redstone", 4, 200);
    }
    
    public static void addOreDictAlloyingRecipe(final String outName, final int outSize, final String input0, final int size0, final String input1, final int size1, final int time) {
        if (!ApiUtils.isExistingOreName(outName)) {
            return;
        }
        final ItemStack out = IEApi.getPreferredOreStack(outName);
        if (out.func_190926_b()) {
            return;
        }
        addAlloyingRecipe(Utils.copyStackWithAmount(out, outSize), input0, size0, input1, size1, time);
    }
    
    public static void addAlloyingRecipe(final ItemStack output, final String input0, final int size0, final String input1, final int size1, final int time) {
        final boolean ingot0 = ApiUtils.isExistingOreName("ingot" + input0);
        final boolean ingot2 = ApiUtils.isExistingOreName("ingot" + input1);
        final boolean dust0 = ApiUtils.isExistingOreName("dust" + input0);
        final boolean dust2 = ApiUtils.isExistingOreName("dust" + input1);
        if (ingot0 && ingot2) {
            AlloyRecipe.addRecipe(output, new IngredientStack("ingot" + input0, size0), new IngredientStack("ingot" + input1, size1), time);
        }
        if (dust0 && dust2) {
            AlloyRecipe.addRecipe(output, new IngredientStack("dust" + input0, size0), new IngredientStack("dust" + input1, size1), time);
        }
        if (ingot0 && dust2) {
            AlloyRecipe.addRecipe(output, new IngredientStack("ingot" + input0, size0), new IngredientStack("dust" + input1, size1), time);
        }
        if (dust0 && ingot2) {
            AlloyRecipe.addRecipe(output, new IngredientStack("dust" + input0, size0), new IngredientStack("ingot" + input1, size1), time);
        }
    }
    
    public static void initArcSmeltingRecipes() {
        ArcFurnaceRecipe.addRecipe(new ItemStack((Item)IEContent.itemMetal, 1, 8), "ingotIron", new ItemStack((Item)IEContent.itemMaterial, 1, 7), 400, 512, "dustCoke");
        ArcFurnaceRecipe.addRecipe(new ItemStack((Item)IEContent.itemMetal, 1, 8), "dustIron", new ItemStack((Item)IEContent.itemMaterial, 1, 7), 400, 512, "dustCoke");
        IERecipes.arcOutputModifier.put("Iron", new ItemStack(Items.field_151042_j, 2));
        IERecipes.arcOutputModifier.put("Gold", new ItemStack(Items.field_151043_k, 2));
        IERecipes.arcOutputModifier.put("Copper", new ItemStack((Item)IEContent.itemMetal, 2, 0));
        IERecipes.arcOutputModifier.put("Aluminum", new ItemStack((Item)IEContent.itemMetal, 2, 1));
        IERecipes.arcOutputModifier.put("Aluminium", new ItemStack((Item)IEContent.itemMetal, 2, 1));
        IERecipes.arcOutputModifier.put("Lead", new ItemStack((Item)IEContent.itemMetal, 2, 2));
        IERecipes.arcOutputModifier.put("Silver", new ItemStack((Item)IEContent.itemMetal, 2, 3));
        IERecipes.arcOutputModifier.put("Nickel", new ItemStack((Item)IEContent.itemMetal, 2, 4));
        addOreDictArcAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 6), "Copper", 100, 512, "dustNickel");
        addOreDictArcAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 6), "Nickel", 100, 512, "dustCopper");
        addOreDictArcAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 7), "Gold", 100, 512, "dustSilver");
        addOreDictArcAlloyingRecipe(new ItemStack((Item)IEContent.itemMetal, 2, 7), "Silver", 100, 512, "dustGold");
        addOreDictArcAlloyingRecipe("ingotInvar", 3, "Nickel", 200, 512, "dustIron", "dustIron");
        addOreDictArcAlloyingRecipe("ingotBronze", 4, "Tin", 200, 512, new IngredientStack("dustCopper", 3));
        addOreDictArcAlloyingRecipe("ingotBrass", 4, "Zinc", 200, 512, new IngredientStack("dustCopper", 3));
        addOreDictArcAlloyingRecipe("ingotBlueAlloy", 1, "Silver", 100, 512, new IngredientStack("dustNikolite", 4));
        addOreDictArcAlloyingRecipe("ingotRedAlloy", 1, "Copper", 100, 512, new IngredientStack("dustRedstone", 4));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Item)IEContent.itemWireCoil, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Item)IEContent.itemDrillhead, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Block)IEContent.blockMetalDecoration1, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Block)IEContent.blockMetalDecoration2, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Block)IEContent.blockMetalDevice0, 1, 32767));
        ArcFurnaceRecipe.allowItemForRecycling(new ItemStack((Block)IEContent.blockMetalDevice1, 1, 32767));
    }
    
    public static ArcFurnaceRecipe addArcRecipe(final ItemStack output, final Object input, final int time, final int energyPerTick, @Nonnull final ItemStack slag, final Object... additives) {
        return ArcFurnaceRecipe.addRecipe(output, input, slag, time, energyPerTick, additives);
    }
    
    public static void addArcOreSmelting(final ItemStack output, final String ore) {
        if (ApiUtils.isExistingOreName("ore" + ore)) {
            addArcRecipe(output, "ore" + ore, 200, 512, new ItemStack((Item)IEContent.itemMaterial, 1, 7), new Object[0]).setSpecialRecipeType("Ores");
        }
        if (ApiUtils.isExistingOreName("oreNetherrack" + ore)) {
            addArcRecipe(output, "oreNetherrack" + ore, 200, 512, new ItemStack((Item)IEContent.itemMaterial, 1, 7), new Object[0]).setSpecialRecipeType("Ores");
        }
        if (ApiUtils.isExistingOreName("oreEndstone" + ore)) {
            addArcRecipe(output, "oreEndstone" + ore, 200, 512, new ItemStack((Item)IEContent.itemMaterial, 1, 7), new Object[0]).setSpecialRecipeType("Ores");
        }
        if (ApiUtils.isExistingOreName("oreBlackgranite" + ore)) {
            addArcRecipe(output, "oreBlackgranite" + ore, 200, 512, new ItemStack((Item)IEContent.itemMaterial, 1, 7), new Object[0]).setSpecialRecipeType("Ores");
        }
        if (ApiUtils.isExistingOreName("oreRedgranite" + ore)) {
            addArcRecipe(output, "oreRedgranite" + ore, 200, 512, new ItemStack((Item)IEContent.itemMaterial, 1, 7), new Object[0]).setSpecialRecipeType("Ores");
        }
    }
    
    public static void addOreDictArcAlloyingRecipe(final String outName, final int outSize, final String inputName, final int time, final int energyPerTick, final Object... additives) {
        if (!ApiUtils.isExistingOreName(outName)) {
            return;
        }
        final ItemStack out = IEApi.getPreferredOreStack(outName);
        if (out.func_190926_b()) {
            return;
        }
        addOreDictArcAlloyingRecipe(Utils.copyStackWithAmount(out, outSize), inputName, time, energyPerTick, additives);
    }
    
    public static void addOreDictArcAlloyingRecipe(final ItemStack out, final String inputName, final int time, final int energyPerTick, final Object... additives) {
        if (ApiUtils.isExistingOreName("ingot" + inputName)) {
            ArcFurnaceRecipe.addRecipe(out, "ingot" + inputName, ItemStack.field_190927_a, time, energyPerTick, additives).setSpecialRecipeType("Alloying");
        }
        if (ApiUtils.isExistingOreName("dust" + inputName)) {
            ArcFurnaceRecipe.addRecipe(out, "dust" + inputName, ItemStack.field_190927_a, time, energyPerTick, additives).setSpecialRecipeType("Alloying");
        }
    }
    
    static {
        IERecipes.oreOutputModifier = new HashMap<String, ItemStack>();
        IERecipes.oreOutputSecondaries = new HashMap<String, Object[]>();
        IERecipes.hammerCrushingList = new ArrayList<String>();
        IERecipes.arcOutputModifier = new HashMap<String, ItemStack>();
        IERecipes.arcBlacklist = new HashSet<String>();
    }
}
