// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import java.util.Map;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.CraftingManager;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.io.FileWriter;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.Locale;
import com.brandon3055.brandonscore.lib.StackReference;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import com.brandon3055.draconicevolution.api.fusioncrafting.SimpleFusionRecipe;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.io.File;
import com.brandon3055.brandonscore.handlers.FileHandler;
import java.util.Iterator;
import java.util.Collection;
import com.brandon3055.draconicevolution.items.ToolUpgrade;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.common.MinecraftForge;
import com.brandon3055.draconicevolution.api.fusioncrafting.FusionRecipeAPI;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.function.Consumer;
import net.minecraftforge.registries.GameData;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.init.Items;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.event.RegistryEvent;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;

public class RecipeManager
{
    public static final FusionRecipeRegistry FUSION_REGISTRY;
    private static List<IRecipe> activeCrafting;
    private static List<IFusionRecipe> activeFusion;
    private static List<IFusionRecipe> customFusionAdded;
    private static List<IFusionRecipe> customFusionRemoved;
    
    @SubscribeEvent
    public void registerEvent(final RegistryEvent.Register<IRecipe> event) {
        loadRecipes();
        final ModContainer container = Loader.instance().activeModContainer();
        Loader.instance().setActiveModContainer((ModContainer)Loader.instance().getMinecraftModContainer());
        if (DEConfig.expensiveDragonRitual) {
            final List<IRecipe> replacements = new LinkedList<IRecipe>();
            event.getRegistry().getEntries().forEach(entry -> {
                if (entry.getValue().func_77571_b().func_77973_b() == Items.field_185158_cP) {
                    new ShapedOreRecipe(new ResourceLocation(entry.getValue().func_193358_e()), new ItemStack(Items.field_185158_cP), new Object[] { "AAA", "ABA", "ACA", 'A', "paneGlassColorless", 'B', "netherStar", 'C', Items.field_151073_bk });
                    final ShapedOreRecipe shapedOreRecipe;
                    final ShapedOreRecipe recipe = shapedOreRecipe;
                    recipe.setRegistryName(entry.getValue().getRegistryName());
                    replacements.add(recipe);
                }
                return;
            });
            replacements.forEach((Consumer<? super Object>)GameData::register_impl);
        }
        Loader.instance().setActiveModContainer(container);
    }
    
    public static void initialize() {
        FusionRecipeAPI.registry = RecipeManager.FUSION_REGISTRY;
        MinecraftForge.EVENT_BUS.register((Object)new RecipeManager());
    }
    
    private static void loadRecipes() {
        if (DEConfig.hardMode) {
            LogHelper.info((Object)"Loading Hard Mode Recipes...");
        }
        else {
            LogHelper.info((Object)"Loading Default Recipes...");
        }
        RecipeManager.activeCrafting.clear();
        if (!RecipeManager.activeFusion.isEmpty()) {
            for (final IFusionRecipe recipe : RecipeManager.activeFusion) {
                RecipeManager.FUSION_REGISTRY.remove(recipe);
            }
        }
        RecipeManager.activeFusion.clear();
        RecipeManager.activeFusion.addAll(ToolUpgrade.createUpgradeRecipes());
        DERecipes.addRecipes();
    }
    
    public static void reloadCustomFusionRecipes() throws Exception {
        RecipeManager.customFusionRemoved.forEach(RecipeManager.FUSION_REGISTRY::add);
        RecipeManager.customFusionAdded.forEach(RecipeManager.FUSION_REGISTRY::remove);
        RecipeManager.customFusionRemoved.clear();
        RecipeManager.customFusionAdded.clear();
        loadRecipesFromConfig();
    }
    
    public static void loadJsonRecipeModifications() {
        try {
            loadRecipesFromConfig();
        }
        catch (final Exception e) {
            if (e instanceof WTFException) {
                throw (WTFException)e;
            }
            LogHelper.error((Object)"Something when wrong while attempting to load recipes from CustomFusionRecipes.json");
            e.printStackTrace();
        }
    }
    
    private static void loadRecipesFromConfig() throws Exception {
        final File jsonFile = new File(FileHandler.brandon3055Folder, "CustomFusionRecipes.json");
        if (!jsonFile.exists()) {
            genInfoFile();
            return;
        }
        LogHelper.info((Object)"Loading custom fusion recipes...");
        final List<IFusionRecipe> toAdd = new ArrayList<IFusionRecipe>();
        final List<IFusionRecipe> toRemove = new ArrayList<IFusionRecipe>();
        int failedToAdd = 0;
        int failedToRemove = 0;
        final JsonReader reader = new JsonReader((Reader)new FileReader(jsonFile));
        reader.setLenient(true);
        final JsonArray jsonArray = new JsonParser().parse(reader).getAsJsonArray();
        for (final JsonElement e : jsonArray) {
            try {
                final JsonObject entry = e.getAsJsonObject();
                if (!validateEntry(entry)) {
                    LogHelper.error((Object)("Failed to load recipe entry!\n" + entry));
                }
                else {
                    final boolean add = entry.get("mode").getAsString().toUpperCase().equals("ADD");
                    final Object result = readStackEntry(entry.get("result").getAsString());
                    final Object catalyst = readStackEntry(entry.get("catalyst").getAsString());
                    final long energy = entry.has("energy") ? entry.get("energy").getAsLong() : 0L;
                    final int tier = entry.has("tier") ? entry.get("tier").getAsInt() : 0;
                    final JsonArray ingredients = entry.has("ingredients") ? entry.get("ingredients").getAsJsonArray() : null;
                    if (!validateRecipe(add, result, catalyst, energy, tier)) {
                        LogHelper.error((Object)("Failed to load recipe entry!\n" + entry));
                        if (add) {
                            ++failedToAdd;
                        }
                        else {
                            ++failedToRemove;
                        }
                    }
                    else if (add) {
                        if (ingredients == null) {
                            LogHelper.error((Object)("No ingredients found for recipe! Catalyst:" + catalyst + " = Result:" + result));
                            ++failedToAdd;
                        }
                        else {
                            final List<Object> ingredientObjs = new LinkedList<Object>();
                            for (final JsonElement ing : ingredients) {
                                ingredientObjs.add(readStackEntry(ing.getAsString()));
                            }
                            toAdd.add(new SimpleFusionRecipe((ItemStack)result, (ItemStack)catalyst, energy, tier, ingredientObjs.toArray()));
                        }
                    }
                    else {
                        boolean found1 = false;
                        for (final IFusionRecipe recipe : RecipeManager.FUSION_REGISTRY.getRecipes()) {
                            if (recipe.getRecipeCatalyst() != null) {
                                if (!recipe.getRecipeCatalyst().func_77969_a((ItemStack)catalyst)) {
                                    continue;
                                }
                                if (!recipe.getRecipeOutput((ItemStack)catalyst).func_77969_a((ItemStack)result)) {
                                    continue;
                                }
                                if (ingredients != null) {
                                    boolean isRecipeValid = true;
                                    for (final Object rIng : recipe.getRecipeIngredients()) {
                                        boolean found2 = false;
                                        for (final Object tIng : recipe.getRecipeIngredients()) {
                                            final ItemStack stack1 = OreDictHelper.resolveObject(rIng);
                                            final ItemStack stack2 = OreDictHelper.resolveObject(tIng);
                                            if (stack1 != null && stack2 != null && stack1.func_77969_a(stack2)) {
                                                found2 = true;
                                                break;
                                            }
                                        }
                                        if (!found2) {
                                            isRecipeValid = false;
                                            break;
                                        }
                                    }
                                    if (!isRecipeValid) {
                                        continue;
                                    }
                                }
                                found1 = true;
                                toRemove.add(recipe);
                            }
                        }
                        if (found1) {
                            continue;
                        }
                        LogHelper.warn((Object)("Did not find a recipe matching \"Catalyst:" + catalyst + ", Result:" + result + ", Ingredients:" + ingredients + "\" to remove."));
                        ++failedToRemove;
                    }
                }
            }
            catch (final Exception exception) {
                if (exception instanceof WTFException) {
                    throw exception;
                }
                LogHelper.error((Object)"An exception was thrown while reading a custom recipe!");
                exception.printStackTrace();
            }
        }
        reader.close();
        for (final IFusionRecipe recipe2 : toRemove) {
            RecipeManager.activeFusion.remove(recipe2);
            RecipeManager.FUSION_REGISTRY.remove(recipe2);
        }
        LogHelper.info((Object)("Successfully removed " + toRemove.size() + " Fusion Recipe(s)"));
        for (final IFusionRecipe recipe2 : toAdd) {
            RecipeManager.activeFusion.add(recipe2);
            RecipeManager.FUSION_REGISTRY.add(recipe2);
        }
        LogHelper.info((Object)("Successfully added " + toAdd.size() + " Fusion Recipe(s)"));
        RecipeManager.customFusionAdded.addAll(toAdd);
        RecipeManager.customFusionRemoved.addAll(toRemove);
        if (failedToRemove > 0) {
            LogHelper.warn((Object)("Failed to remove " + failedToRemove + " Fusion Recipe(s)"));
        }
        if (failedToAdd > 0) {
            LogHelper.warn((Object)("Failed to add " + failedToAdd + " Fusion Recipe(s)"));
        }
    }
    
    private static Object readStackEntry(final String entry) {
        if (entry.startsWith("[") || entry.contains("x[")) {
            return getStackOld(entry);
        }
        if (entry.contains("ore:")) {
            return entry.substring(entry.indexOf(":") + 1);
        }
        final StackReference stackReference = StackReference.fromString(entry);
        final ItemStack stack;
        if (stackReference == null || (stack = stackReference.createStack()) == null) {
            LogHelper.dev((Object)("Could not find item stack! - " + entry));
            return null;
        }
        return stack;
    }
    
    private static boolean validateEntry(final JsonObject entry) {
        if (!entry.has("mode")) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"mode\"");
            LogHelper.error(entry);
            return false;
        }
        final boolean add = entry.get("mode").getAsString().toUpperCase().equals("ADD");
        if (!entry.has("result")) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"result\"");
            LogHelper.error(entry);
            return false;
        }
        if (!entry.has("catalyst")) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"catalyst\"");
            LogHelper.error(entry);
            return false;
        }
        if (!entry.has("energy") && add) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"energy\"");
            LogHelper.error(entry);
            return false;
        }
        if (!entry.has("tier") && add) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"tier\"");
            LogHelper.error(entry);
            return false;
        }
        if (!entry.has("ingredients") && add) {
            LogHelper.error((Object)"Detected invalid recipe entry! Entry is missing \"ingredients\"");
            LogHelper.error(entry);
            return false;
        }
        return true;
    }
    
    private static boolean validateRecipe(final boolean add, final Object result, final Object catalyst, final long energy, final int tier) {
        if (result == null) {
            LogHelper.error((Object)"Recipe result could not be found! Recipe will not be added/removed");
            return false;
        }
        if (catalyst == null) {
            LogHelper.error((Object)"Recipe catalyst could not be found! Recipe will not be added/removed");
            return false;
        }
        if (result instanceof String) {
            LogHelper.error((Object)"Recipe result does not support ore dictionary! Recipe will not be added/removed");
            return false;
        }
        if (catalyst instanceof String) {
            LogHelper.error((Object)"Recipe catalyst does not support ore dictionary! Recipe will not be added/removed");
            return false;
        }
        if (energy <= 0L && add) {
            LogHelper.error((Object)"Invalid energy value specified for recipe!");
            return false;
        }
        if (tier < 0 && add) {
            LogHelper.error((Object)"Invalid tier specified for recipe! Tier must be >= 0");
            return false;
        }
        return true;
    }
    
    private static ItemStack getStackOld(final String stackString) {
        final ItemStack stack = OreDictHelper.resolveObject(getIngredientOld(stackString));
        if (stack.func_190926_b()) {
            LogHelper.error((Object)("Could not find items stack: " + stackString));
        }
        return stack;
    }
    
    private static Object getIngredientOld(final String stackString) {
        String rawString = stackString;
        int count = 1;
        int meta = 0;
        if (!rawString.contains("[") || !rawString.contains("]")) {
            LogHelper.error((Object)("Detected invalid formatting for stack string \"" + rawString + "\" (Missing \"[\" and or \"]\")"));
            return null;
        }
        final String itemString = rawString.substring(rawString.indexOf("[") + 1, rawString.lastIndexOf("]"));
        rawString = rawString.replace("[" + itemString + "]", "");
        if (rawString.contains(":")) {
            try {
                meta = Integer.parseInt(rawString.substring(rawString.indexOf(":") + 1));
            }
            catch (final Exception e) {
                LogHelper.error((Object)("Could not read meta value for stack: " + stackString + " Error: " + e.getMessage()));
                return null;
            }
        }
        if (rawString.toLowerCase(Locale.ENGLISH).contains("x")) {
            try {
                count = Integer.parseInt(rawString.substring(0, rawString.indexOf("x")));
            }
            catch (final Exception e) {
                LogHelper.error((Object)("Could not read meta value for stack: " + stackString + " Error: " + e.getMessage()));
                return null;
            }
        }
        if (!itemString.contains(":")) {
            return itemString;
        }
        if (Item.field_150901_e.func_148741_d((Object)new ResourceLocation(itemString))) {
            return new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(itemString)), count, meta);
        }
        if (Block.field_149771_c.func_148741_d((Object)new ResourceLocation(itemString))) {
            return new ItemStack((Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(itemString)), count, meta);
        }
        LogHelper.error((Object)("Could not find item or block - " + itemString));
        return null;
    }
    
    private static void genInfoFile() {
        final File file = new File(FileHandler.brandon3055Folder, "Custom Fusion Recipe Info.txt");
        if (file.exists()) {
            return;
        }
        LogHelper.info((Object)"Generating custom fusion recipe Documentation.");
        final String infoText = "//The recipe format has recently been updated! Old recipes will still work but may be disabled in a future MC version.\n\nIt is now possible to add custom fusion recipes and/or remove existing ones.\nThis feature is intended for Mod pack creators.\n\nRecipes are specified using json file which you will need to place in config/brandon3055 (The same folder you should have found this text document in)\nThe json MUST be named \"CustomFusionRecipes.json\" (Without the quotes)\n\nThe following is an example of what the json file should look like (See further down for an explanation of what everything means)\n\n[\n    {\n        \"mode\": \"ADD\",\n        \"result\": \"minecraft:beacon\",\n        \"catalyst\": \"minecraft:nether_star\",\n        \"energy\": 1000,\n        \"tier\": 1,\n        \"ingredients\": [\n            \"minecraft:glass\",\n            \"minecraft:glass\",\n            \"minecraft:glass\",\n            \"minecraft:glass\",\n            \"minecraft:glass\",\n            \"minecraft:obsidian\"\n        ]\n    },\n    {\n        \"mode\": \"ADD\",\n        \"result\": \"minecraft:diamond_sword,1,0,{ench:[0:{lvl:5s,id:21s},1:{lvl:5s,id:20s},2:{lvl:5s,id:19s}]}\",\n        \"catalyst\": \"minecraft:golden_apple,1,1\",\n        \"energy\": 1000,\n        \"tier\": 1,\n        \"ingredients\": [\n            \"ore:oreGold\",\n            \"ore:blockGold\",\n            \"ore:ingotGold\",\n            \"minecraft:stone,1,0,{ench:[0:{lvl:5s,id:21s},1:{lvl:5s,id:20s},2:{lvl:5s,id:19s}]}\"\n        ]\n    },\n    {\n        \"mode\": \"REMOVE\",\n        \"result\": \"draconicevolution:draconic_staff_of_power\",\n        \"catalyst\": \"draconicevolution:draconic_pick\",\n        \"ingredients\": [\n            \"draconicevolution:draconic_ingot\",\n            \"draconicevolution:draconic_ingot\",\n            \"draconicevolution:draconic_ingot\",\n            \"draconicevolution:draconic_ingot\",\n            \"draconicevolution:draconic_ingot\",\n            \"draconicevolution:draconic_shovel\",\n            \"draconicevolution:draconic_sword\",\n            \"draconicevolution:awakened_core\"\n        ]\n    },\n    {\n        \"mode\": \"REMOVE\",\n        \"result\": \"draconicevolution:draconic_shovel\",\n        \"catalyst\": \"draconicevolution:wyvern_shovel\"\n    }    \n]\n\n\nThe above json adds 2 recipes for vanilla items and removes 2 recipes from Draconic Evolution. It should be fairly clear how those examples work\nThe following explains the recipes in more detail\n\n# Adding Recipes #\n\n\"mode\":\n- For adding recipes mode can be set to \"ADD\" or it can be left out and the recipe will default to the ADD function\n\n\"result\":\n- This is the item stack that the recipe will create.\n- This should be a specific item. It can not be an ore dictionary item.\n\n\"catalyst\":\n- The catalyst is the item that gets combined with the ingredients to create the result. \n- This should be a specific item. It can not be an ore dictionary item.\n\n\"energy\":\n- This id the energy required for the crafting. Note that this number is multiplied by the number of ingredients.\nMeaning if you specifies 1000 for a recipe that has 8 ingredients the total energy cost would be 8000RF.\n\n\"tier\":\n- This is the crafting tier of this recipe 0 = basic, 1 = wyvern, 2 = awakened, 3 = chaotic\n\n\"ingredients\":\n- This is a list of ingredients required for the recipe.\n- These can be ore dictionary items.\n\n\n# Removing Recipes #\n\n\"mode\":\n- Mode must be set to \"REMOVE\" when removing a recipe\n\nWhen removing recipes you to not need to specify the tier or energy cost of the target recipe.\nYou can instead just specify the result, catalyst and ingredients of the target recipe.\nOptionally if you leave out the ingredients it will remove any recipe matching the result and catalyst items.\n\n\n## Item Stack Strings ##\n\nExample:      minecraft:wool,16,14     - This is 16 red wool\nOre Example:  ore:ingotCopper          - This is 1 copper ingots using the ore dictionary\nNote: Ore entries do not support more that 1 stack size, Item damage or nbt\nMore on the ore dictionary http://www.minecraftuniversity.com/forge/ore_dictionary_list/\n\nThe name used in the item/block registry name or an ore dictionary name. Both the number of items and the damage value are optional\n\nExamples:\nname, stack size, meta, NBT\nore:stone\nminecraft:stone         \nminecraft:stone,64       \nminecraft:stone,64,3 \nminecraft:stone,64,3,{NBT}\n\n\n### Notes ###\nThe order in which you add/remove recipes does not matter when replacing recipes. \nMeaning for example you can add a recipe for a DE item then remove the original recipe and it will not remove the one you jsut added.\n\nYou can use ore dictionary items for the catalyst and result when adding recipes but the default fusion implementation does not support that. \nSo they will be replaced with the first item stack from the ore dictionary that matches that name.";
        try {
            final FileWriter writer = new FileWriter(file);
            writer.write(infoText);
            writer.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void addShaped(final RecipeDifficulty difficulty, final Block result, final Object... recipe) {
        addShaped(difficulty, new ItemStack(result), recipe);
    }
    
    public static void addShaped(final RecipeDifficulty difficulty, final Item result, final Object... recipe) {
        addShaped(difficulty, new ItemStack(result), recipe);
    }
    
    public static void addShaped(final RecipeDifficulty difficulty, final ItemStack result, final Object... recipe) {
        if (difficulty != RecipeDifficulty.ALL && RecipeDifficulty.getDifficulty() != difficulty) {
            return;
        }
        boolean isOre = false;
        if (!isEnabled(result)) {
            return;
        }
        for (int i = 3; i < recipe.length; ++i) {
            if (recipe[i] instanceof String) {
                isOre = true;
            }
            if (!isEnabled(recipe[i])) {
                return;
            }
        }
        if (isOre) {
            final ResourceLocation location = getNameForRecipe(result);
            final ShapedOreRecipe shapedOreRecipe = new ShapedOreRecipe(location, result, recipe);
            shapedOreRecipe.setRegistryName(location);
            GameData.register_impl((IForgeRegistryEntry)shapedOreRecipe);
        }
        else {
            final ResourceLocation location = getNameForRecipe(result);
            final CraftingHelper.ShapedPrimer primer = CraftingHelper.parseShaped(recipe);
            final ShapedRecipes shapedRecipes = new ShapedRecipes(result.func_77973_b().getRegistryName().toString(), primer.width, primer.height, primer.input, result);
            shapedRecipes.setRegistryName(location);
            GameData.register_impl((IForgeRegistryEntry)shapedRecipes);
        }
    }
    
    public static void addShapeless(final RecipeDifficulty difficulty, final Block result, final Object... recipe) {
        addShapeless(difficulty, new ItemStack(result), recipe);
    }
    
    public static void addShapeless(final RecipeDifficulty difficulty, final Item result, final Object... recipe) {
        addShapeless(difficulty, new ItemStack(result), recipe);
    }
    
    public static void addShapeless(final RecipeDifficulty difficulty, final ItemStack result, final Object... recipe) {
        if (difficulty != RecipeDifficulty.ALL && RecipeDifficulty.getDifficulty() != difficulty) {
            return;
        }
        boolean isOre = false;
        if (!isEnabled(result)) {
            return;
        }
        for (int i = 0; i < recipe.length; ++i) {
            if (recipe[i] instanceof String) {
                isOre = true;
            }
            if (!isEnabled(recipe[i])) {
                return;
            }
        }
        if (isOre) {
            final ResourceLocation location = getNameForRecipe(result);
            final ShapelessOreRecipe oreRecipe = new ShapelessOreRecipe(location, result, recipe);
            oreRecipe.setRegistryName(location);
            GameData.register_impl((IForgeRegistryEntry)oreRecipe);
        }
        else {
            final List<ItemStack> list = new ArrayList<ItemStack>();
            for (final Object object : recipe) {
                if (object instanceof ItemStack) {
                    list.add(((ItemStack)object).func_77946_l());
                }
                else if (object instanceof Item) {
                    list.add(new ItemStack((Item)object));
                }
                else {
                    if (!(object instanceof Block)) {
                        throw new IllegalArgumentException("Invalid shapeless recipe: unknown type " + object.getClass().getName() + "!");
                    }
                    list.add(new ItemStack((Block)object));
                }
            }
            final ResourceLocation location2 = getNameForRecipe(result);
            final ShapelessRecipes shapelessRecipe = new ShapelessRecipes(location2.func_110624_b(), result, (NonNullList)buildInput(recipe));
            shapelessRecipe.setRegistryName(location2);
            GameData.register_impl((IForgeRegistryEntry)shapelessRecipe);
        }
    }
    
    public static void addFusion(final RecipeDifficulty difficulty, final ItemStack result, final ItemStack catalyst, final int energyCost, final int craftingTier, final Object... ingredients) {
        if (difficulty != RecipeDifficulty.ALL && RecipeDifficulty.getDifficulty() != difficulty) {
            return;
        }
        if (!isEnabled(result) || !isEnabled(catalyst)) {
            return;
        }
        for (final Object ingredient : ingredients) {
            if (!isEnabled(OreDictHelper.resolveObject(ingredient))) {
                return;
            }
        }
        final IFusionRecipe recipe = new SimpleFusionRecipe(result, catalyst, energyCost, craftingTier, ingredients);
        RecipeManager.activeFusion.add(recipe);
        RecipeManager.FUSION_REGISTRY.add(recipe);
    }
    
    public static void addFusionTool(final RecipeDifficulty difficulty, final ItemStack result, final ItemStack catalyst, final int energyCost, final int craftingTier, final Object... ingredients) {
        if (difficulty != RecipeDifficulty.ALL && RecipeDifficulty.getDifficulty() != difficulty) {
            return;
        }
        if (!isEnabled(result) || !isEnabled(catalyst)) {
            return;
        }
        for (final Object ingredient : ingredients) {
            if (!isEnabled(OreDictHelper.resolveObject(ingredient))) {
                return;
            }
        }
        final IFusionRecipe recipe = new ToolUpgradeRecipe(result, catalyst, energyCost, craftingTier, ingredients);
        RecipeManager.activeFusion.add(recipe);
        RecipeManager.FUSION_REGISTRY.add(recipe);
    }
    
    public static void addRecipe(final IRecipe recipe) {
        RecipeManager.activeCrafting.add(recipe);
        GameData.register_impl((IForgeRegistryEntry)recipe);
    }
    
    public static boolean isEnabled(final Object stack) {
        if (stack instanceof ItemStack) {
            final Item item = ((ItemStack)stack).func_77973_b();
            final Object o = (item instanceof ItemBlock) ? ((ItemBlock)item).func_179223_d() : item;
            return !ModFeatureParser.isFeature(o) || ModFeatureParser.isEnabled(o);
        }
        return (!(stack instanceof Item) && !(stack instanceof Block)) || !ModFeatureParser.isFeature(stack) || ModFeatureParser.isEnabled(stack);
    }
    
    public static ResourceLocation getNameForRecipe(final ItemStack output) {
        final ModContainer activeContainer = Loader.instance().activeModContainer();
        ResourceLocation recipeLoc;
        final ResourceLocation baseLoc = recipeLoc = new ResourceLocation(activeContainer.getModId(), output.func_77973_b().getRegistryName().func_110623_a());
        for (int index = 0; CraftingManager.field_193380_a.func_148741_d((Object)recipeLoc); recipeLoc = new ResourceLocation(activeContainer.getModId(), baseLoc.func_110623_a() + "_" + index)) {
            ++index;
        }
        return recipeLoc;
    }
    
    public static NonNullList<Ingredient> buildInput(final Object... input) {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final Object obj : input) {
            if (obj instanceof Ingredient) {
                list.add((Object)obj);
            }
            else {
                Ingredient ingredient = CraftingHelper.getIngredient(obj);
                if (ingredient == null) {
                    ingredient = Ingredient.field_193370_a;
                }
                list.add((Object)ingredient);
            }
        }
        return list;
    }
    
    static {
        FUSION_REGISTRY = new FusionRecipeRegistry();
        RecipeManager.activeCrafting = new ArrayList<IRecipe>();
        RecipeManager.activeFusion = new ArrayList<IFusionRecipe>();
        RecipeManager.customFusionAdded = new ArrayList<IFusionRecipe>();
        RecipeManager.customFusionRemoved = new ArrayList<IFusionRecipe>();
    }
    
    public enum RecipeDifficulty
    {
        ALL, 
        NORMAL, 
        HARD;
        
        public static RecipeDifficulty getDifficulty() {
            return DEConfig.hardMode ? RecipeDifficulty.HARD : RecipeDifficulty.NORMAL;
        }
    }
}
