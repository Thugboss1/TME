// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.mc1120.CraftTweaker;
import org.apache.commons.lang3.ArrayUtils;
import crafttweaker.api.item.IngredientOr;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import crafttweaker.mc1120.item.MCItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraftforge.common.crafting.IShapedRecipe;
import net.minecraftforge.registries.GameData;
import net.minecraftforge.registries.RegistryManager;
import crafttweaker.IAction;
import gnu.trove.set.hash.TIntHashSet;
import net.minecraft.inventory.Container;
import net.minecraft.world.World;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.InventoryCrafting;
import java.util.Arrays;
import crafttweaker.api.recipes.IRecipeAction;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.recipes.IRecipeFunction;
import crafttweaker.api.item.IItemStack;
import java.util.ArrayList;
import crafttweaker.api.recipes.ICraftingRecipe;
import java.util.Iterator;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.crafting.Ingredient;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IIngredient;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import gnu.trove.set.TIntSet;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.util.Set;
import java.util.List;
import crafttweaker.api.recipes.IRecipeManager;

public final class MCRecipeManager implements IRecipeManager
{
    public static final List<ActionBaseAddRecipe> recipesToAdd;
    public static final List<ActionBaseRemoveRecipes> recipesToRemove;
    public static final ActionRemoveRecipesNoIngredients actionRemoveRecipesNoIngredients;
    public static Set<Map.Entry<ResourceLocation, IRecipe>> recipes;
    public static final List<MCRecipeBase> transformerRecipes;
    public static final List<MCRecipeBase> actionRecipes;
    private static final TIntSet usedHashes;
    private static final HashSet<String> usedRecipeNames;
    
    private static boolean matchesItem(final ItemStack input, final IIngredient ingredient) {
        return (ingredient == null) ? input.func_190926_b() : (!input.func_190926_b() && ingredient.matches(CraftTweakerMC.getIItemStackForMatching(input)));
    }
    
    private static boolean matches(final Object input, final IIngredient ingredient) {
        if (input instanceof String) {
            return ingredient.contains(CraftTweakerMC.getOreDict((String)input));
        }
        if (input instanceof ItemStack) {
            return matchesItem((ItemStack)input, ingredient);
        }
        if (input instanceof Ingredient) {
            final ItemStack[] matchingStacks = ((Ingredient)input).func_193365_a();
            return matchingStacks.length > 0 && matchesItem(matchingStacks[0], ingredient);
        }
        return false;
    }
    
    @Deprecated
    public static String saveToString(final Object ingredient) {
        if (ingredient == null) {
            return "_";
        }
        return ingredient.toString();
    }
    
    @Deprecated
    public static String saveToString(final IIngredient ingredient) {
        return saveToString((Object)ingredient);
    }
    
    public static String cleanRecipeName(final String s) {
        if (s.contains(":")) {
            CraftTweakerAPI.logWarning("Recipe name [" + s + "] may not contain a ':', replacing with '_'!");
        }
        return s.replace(":", "_");
    }
    
    public static void refreshRecipes() {
        MCRecipeManager.recipes = ForgeRegistries.RECIPES.getEntries();
    }
    
    public static void cleanUpRecipeList() {
        final Iterator<ActionBaseAddRecipe> iterator = MCRecipeManager.recipesToAdd.iterator();
        while (iterator.hasNext()) {
            final ActionBaseAddRecipe next = iterator.next();
            final MCRecipeBase recipe = next.getRecipe();
            if (recipe == null) {
                CraftTweakerAPI.logWarning("Recipe action " + next.getClass().getCanonicalName() + " had null recipe, please report this issue!");
            }
            else {
                if (ForgeRegistries.RECIPES.containsKey(recipe.getRegistryName())) {
                    continue;
                }
                CraftTweakerAPI.logWarning("Recipe " + recipe.toCommandString() + " was created but not added to the Recipe Registry, check for other errors in your log!");
                iterator.remove();
            }
        }
    }
    
    @Override
    public List<ICraftingRecipe> getRecipesFor(final IIngredient ingredient) {
        final List<ICraftingRecipe> results = new ArrayList<ICraftingRecipe>();
        if (MCRecipeManager.recipes == null) {
            MCRecipeManager.recipes = ForgeRegistries.RECIPES.getEntries();
        }
        for (final Map.Entry<ResourceLocation, IRecipe> ent : MCRecipeManager.recipes) {
            final ItemStack stack = ent.getValue().func_77571_b();
            if (!stack.func_190926_b() && ingredient.matches(CraftTweakerMC.getIItemStackForMatching(stack))) {
                if (ent.getValue() instanceof MCRecipeBase) {
                    results.add((MCRecipeBase)ent.getValue());
                }
                else {
                    results.add(new MCRecipeWrapper(ent.getValue()));
                }
            }
        }
        return results;
    }
    
    @Override
    public List<ICraftingRecipe> getAll() {
        final List<ICraftingRecipe> results = new ArrayList<ICraftingRecipe>();
        if (MCRecipeManager.recipes == null) {
            MCRecipeManager.recipes = ForgeRegistries.RECIPES.getEntries();
        }
        for (final Map.Entry<ResourceLocation, IRecipe> recipeEntry : MCRecipeManager.recipes) {
            final IRecipe recipe = recipeEntry.getValue();
            if (recipe instanceof MCRecipeBase) {
                results.add((MCRecipeBase)recipe);
            }
            else {
                results.add(new MCRecipeWrapper(recipe));
            }
        }
        return results;
    }
    
    @Override
    public void addShaped(final IItemStack output, final IIngredient[][] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        MCRecipeManager.recipesToAdd.add(new ActionAddShapedRecipe(output, ingredients, function, action, false, false));
    }
    
    @Override
    public void addShaped(final String name, final IItemStack output, final IIngredient[][] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        MCRecipeManager.recipesToAdd.add(new ActionAddShapedRecipe(name, output, ingredients, function, action, false, false));
    }
    
    @Override
    public void addShapedMirrored(final IItemStack output, final IIngredient[][] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        MCRecipeManager.recipesToAdd.add(new ActionAddShapedRecipe(output, ingredients, function, action, true, false));
    }
    
    @Override
    public void addShapedMirrored(final String name, final IItemStack output, final IIngredient[][] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        MCRecipeManager.recipesToAdd.add(new ActionAddShapedRecipe(name, output, ingredients, function, action, true, false));
    }
    
    @Override
    public void addShapeless(final IItemStack output, final IIngredient[] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        if (this.checkShapelessNulls(output, ingredients)) {
            return;
        }
        MCRecipeManager.recipesToAdd.add(new ActionAddShapelessRecipe(output, ingredients, function, action));
    }
    
    @Override
    public void addShapeless(final String name, final IItemStack output, final IIngredient[] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        if (this.checkShapelessNulls(output, ingredients)) {
            return;
        }
        MCRecipeManager.recipesToAdd.add(new ActionAddShapelessRecipe(name, output, ingredients, function, action, false));
    }
    
    @Override
    public void addHiddenShapeless(final String name, final IItemStack output, final IIngredient[] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
        if (this.checkShapelessNulls(output, ingredients)) {
            return;
        }
        MCRecipeManager.recipesToAdd.add(new ActionAddShapelessRecipe(name, output, ingredients, function, action, true));
    }
    
    private boolean checkShapelessNulls(final IItemStack output, final IIngredient[] ingredients) {
        boolean valid = output != null;
        for (final IIngredient ing : ingredients) {
            if (ing == null) {
                valid = false;
                break;
            }
        }
        if (!valid) {
            CraftTweakerAPI.logError("Null not allowed in shapeless recipes! Recipe for: " + output + " not created!");
            return true;
        }
        return false;
    }
    
    @Override
    public void addHiddenShaped(final String name, final IItemStack output, final IIngredient[][] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action, @Optional final boolean mirrored) {
        MCRecipeManager.recipesToAdd.add(new ActionAddShapedRecipe(name, output, ingredients, function, action, mirrored, true));
    }
    
    @Override
    public void removeAll() {
        MCRecipeManager.recipesToRemove.add(new ActionRemoveAllRecipes());
    }
    
    @Override
    public void remove(final IIngredient output, @Optional final boolean nbtMatch) {
        if (output == null) {
            CraftTweakerAPI.logError("Cannot remove recipes for a null item!");
            return;
        }
        MCRecipeManager.actionRemoveRecipesNoIngredients.addOutput(output, nbtMatch);
    }
    
    @Override
    public void removeByRecipeName(final String recipeName, @Optional final IItemStack outputFilter) {
        MCRecipeManager.recipesToRemove.add(new ActionRemoveRecipeByRecipeName(recipeName, outputFilter));
    }
    
    @Override
    public void removeByRegex(final String regexString, @Optional final IItemStack outputFilter) {
        MCRecipeManager.recipesToRemove.add(new ActionRemoveRecipeByRegex(regexString, outputFilter));
    }
    
    @Override
    public void removeByMod(final String modid) {
        MCRecipeManager.recipesToRemove.add(new ActionRemoveRecipeByMod(modid));
    }
    
    @Override
    public void removeShaped(final IIngredient output, final IIngredient[][] ingredients) {
        if (output == null) {
            CraftTweakerAPI.logError("Cannot remove recipes for a null item!");
            return;
        }
        MCRecipeManager.recipesToRemove.add(new ActionRemoveShapedRecipes(output, ingredients));
    }
    
    @Override
    public void removeShapeless(final IIngredient output, final IIngredient[] ingredients, final boolean wildcard) {
        if (output == null) {
            CraftTweakerAPI.logError("Cannot remove recipes for a null item!");
            return;
        }
        MCRecipeManager.recipesToRemove.add(new ActionRemoveShapelessRecipes(output, ingredients, wildcard));
    }
    
    @Override
    public IItemStack craft(final IItemStack[][] contents) {
        final Container container = new ContainerVirtual();
        int width = 0;
        final int height = contents.length;
        for (final IItemStack[] row : contents) {
            width = Math.max(width, row.length);
        }
        final ItemStack[] iContents = new ItemStack[width * height];
        Arrays.fill(iContents, ItemStack.field_190927_a);
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < contents[i].length; ++j) {
                if (contents[i][j] != null) {
                    iContents[i * width + j] = CraftTweakerMC.getItemStack(contents[i][j]);
                }
            }
        }
        final InventoryCrafting inventory = new InventoryCrafting(container, width, height);
        for (int k = 0; k < iContents.length; ++k) {
            inventory.func_70299_a(k, iContents[k]);
        }
        final ItemStack result = CraftingManager.func_82787_a(inventory, (World)null);
        if (result.func_190926_b()) {
            return null;
        }
        return CraftTweakerMC.getIItemStack(result);
    }
    
    @Override
    public void replaceAllOccurences(final IIngredient toReplace, final IIngredient replaceWith, final IIngredient forOutput) {
        ActionReplaceAllOccurences.INSTANCE.addSubAction(new SubActionReplaceAllOccurences(toReplace, replaceWith, forOutput));
    }
    
    static {
        recipesToAdd = new ArrayList<ActionBaseAddRecipe>();
        recipesToRemove = new ArrayList<ActionBaseRemoveRecipes>();
        actionRemoveRecipesNoIngredients = new ActionRemoveRecipesNoIngredients();
        transformerRecipes = new ArrayList<MCRecipeBase>();
        actionRecipes = new ArrayList<MCRecipeBase>();
        usedHashes = (TIntSet)new TIntHashSet();
        usedRecipeNames = new HashSet<String>();
    }
    
    public abstract static class ActionBaseRemoveRecipes implements IAction
    {
        public void removeRecipes(final List<ResourceLocation> removingRecipes) {
            removingRecipes.forEach(recipe -> RegistryManager.ACTIVE.getRegistry(GameData.RECIPES).remove(recipe));
        }
    }
    
    public static class ActionRemoveShapedRecipes extends ActionBaseRemoveRecipes
    {
        IIngredient output;
        IIngredient[][] ingredients;
        
        public ActionRemoveShapedRecipes(final IIngredient output, final IIngredient[][] ingredients) {
            this.output = output;
            this.ingredients = ingredients;
        }
        
        @Override
        public void apply() {
            int ingredientsWidth = 0;
            int ingredientsHeight = 0;
            if (this.ingredients != null) {
                ingredientsHeight = this.ingredients.length;
                for (final IIngredient[] ingredient : this.ingredients) {
                    ingredientsWidth = Math.max(ingredientsWidth, ingredient.length);
                }
            }
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
        Label_0074:
            for (final Map.Entry<ResourceLocation, IRecipe> recipeEntry : MCRecipeManager.recipes) {
                final IRecipe recipe = recipeEntry.getValue();
                final ItemStack output = recipe.func_77571_b();
                if (!output.func_190926_b()) {
                    if (!this.output.matches(CraftTweakerMC.getIItemStackForMatching(output))) {
                        continue;
                    }
                    if (!(recipe instanceof IShapedRecipe)) {
                        continue;
                    }
                    if (this.ingredients != null) {
                        final IShapedRecipe shapedRecipe = (IShapedRecipe)recipe;
                        final int width = shapedRecipe.getRecipeWidth();
                        final int height = shapedRecipe.getRecipeHeight();
                        if (ingredientsWidth != width) {
                            continue;
                        }
                        if (ingredientsHeight != height) {
                            continue;
                        }
                        for (int j = 0; j < ingredientsHeight; ++j) {
                            final IIngredient[] row = this.ingredients[j];
                            for (int k = 0; k < ingredientsWidth; ++k) {
                                final IIngredient ingredient2 = (k > row.length) ? null : row[k];
                                final Ingredient ing = (Ingredient)shapedRecipe.func_192400_c().get(j * width + k);
                                ItemStack input;
                                if (ing == Ingredient.field_193370_a || ing.test((Object)ItemStack.field_190927_a) || ing.func_193365_a().length == 0) {
                                    input = ItemStack.field_190927_a;
                                }
                                else {
                                    input = ing.func_193365_a()[0];
                                }
                                if (!matchesItem(input, ingredient2)) {
                                    continue Label_0074;
                                }
                            }
                        }
                        toRemove.add(recipeEntry.getKey());
                    }
                    else {
                        toRemove.add(recipeEntry.getKey());
                    }
                }
            }
            CraftTweakerAPI.logInfo(toRemove.size() + " removed");
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            if (this.output != null) {
                return "Removing Shaped recipes for " + this.output.toString();
            }
            return "Trying to remove recipes for invalid output";
        }
    }
    
    public static class ActionRemoveShapelessRecipes extends ActionBaseRemoveRecipes
    {
        IIngredient output;
        IIngredient[] ingredients;
        boolean wildcard;
        
        public ActionRemoveShapelessRecipes(final IIngredient output, final IIngredient[] ingredients, final boolean wildcard) {
            this.output = output;
            this.ingredients = ingredients;
            this.wildcard = wildcard;
        }
        
        @Override
        public void apply() {
            if (this.output == null) {
                return;
            }
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
        Label_0025:
            for (final Map.Entry<ResourceLocation, IRecipe> entry : MCRecipeManager.recipes) {
                final IRecipe recipe = entry.getValue();
                if (!entry.getValue().func_77571_b().func_190926_b()) {
                    if (!this.output.matches(CraftTweakerMC.getIItemStackForMatching(entry.getValue().func_77571_b()))) {
                        continue;
                    }
                    if (recipe instanceof IShapedRecipe) {
                        continue;
                    }
                    if (!(recipe instanceof ShapelessRecipes) && !(recipe instanceof ShapelessOreRecipe)) {
                        continue;
                    }
                    if (this.ingredients != null) {
                        if (recipe instanceof ShapelessRecipes) {
                            final ShapelessRecipes srecipe = (ShapelessRecipes)recipe;
                            if (this.ingredients.length > srecipe.func_192400_c().size()) {
                                continue;
                            }
                            if (!this.wildcard && this.ingredients.length < srecipe.func_192400_c().size()) {
                                continue;
                            }
                            final IIngredient[] ingredients = this.ingredients;
                            final int length = ingredients.length;
                            int j = 0;
                        Label_0218:
                            while (j < length) {
                                final IIngredient ingredient = ingredients[j];
                                for (int k = 0; k < srecipe.func_192400_c().size(); ++k) {
                                    if (matches(srecipe.field_77579_b.get(k), ingredient)) {
                                        ++j;
                                        continue Label_0218;
                                    }
                                }
                                continue Label_0025;
                            }
                        }
                        else if (recipe instanceof ShapelessOreRecipe) {
                            final ShapelessOreRecipe srecipe2 = (ShapelessOreRecipe)recipe;
                            final NonNullList<Ingredient> inputs = (NonNullList<Ingredient>)srecipe2.func_192400_c();
                            if (inputs.size() < this.ingredients.length) {
                                continue;
                            }
                            if (!this.wildcard && inputs.size() > this.ingredients.length) {
                                continue;
                            }
                            final IIngredient[] ingredients2 = this.ingredients;
                            final int length2 = ingredients2.length;
                            int l = 0;
                        Label_0362:
                            while (l < length2) {
                                final IIngredient ingredient2 = ingredients2[l];
                                for (int i = 0; i < srecipe2.func_192400_c().size(); ++i) {
                                    if (matches(inputs.get(i), ingredient2)) {
                                        ++l;
                                        continue Label_0362;
                                    }
                                }
                                continue Label_0025;
                            }
                        }
                    }
                    toRemove.add(entry.getKey());
                }
            }
            CraftTweakerAPI.logInfo("Removing " + toRemove.size() + " Shapeless recipes.");
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            if (this.output != null) {
                return "Removing Shapeless recipes for " + this.output.toString();
            }
            return "Trying to remove recipes for invalid output";
        }
    }
    
    public static class ActionRemoveRecipesNoIngredients extends ActionBaseRemoveRecipes
    {
        private final List<Pair<IIngredient, Boolean>> outputs;
        
        public ActionRemoveRecipesNoIngredients() {
            this.outputs = new ArrayList<Pair<IIngredient, Boolean>>();
        }
        
        public void addOutput(final IIngredient output, @Optional final boolean nbtMatch) {
            this.outputs.add((Pair<IIngredient, Boolean>)Pair.of((Object)output, (Object)nbtMatch));
        }
        
        @Override
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IRecipe> recipe : MCRecipeManager.recipes) {
                final ItemStack recipeOutput = recipe.getValue().func_77571_b();
                final IItemStack stack = CraftTweakerMC.getIItemStackForMatching(recipeOutput);
                if (stack != null && this.matches(stack)) {
                    toRemove.add(recipe.getKey());
                }
            }
            super.removeRecipes(toRemove);
        }
        
        private boolean matches(final IItemStack stack) {
            for (final Pair<IIngredient, Boolean> entry : this.outputs) {
                final IIngredient output = (IIngredient)entry.getKey();
                final Boolean nbtMatch = (Boolean)entry.getValue();
                if (nbtMatch) {
                    if (output.matchesExact(stack)) {
                        return true;
                    }
                    continue;
                }
                else {
                    if (output.matches(stack)) {
                        return true;
                    }
                    continue;
                }
            }
            return false;
        }
        
        @Override
        public String describe() {
            return "Removing recipes for various outputs";
        }
    }
    
    public static class ActionRemoveRecipeByRecipeName extends ActionBaseRemoveRecipes
    {
        String recipeName;
        IItemStack filter;
        
        public ActionRemoveRecipeByRecipeName(final String recipeName, final IItemStack filter) {
            this.recipeName = recipeName;
            this.filter = filter;
        }
        
        @Override
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IRecipe> recipe : MCRecipeManager.recipes) {
                if (recipe.getKey().toString().equals(this.recipeName)) {
                    if (this.filter != null) {
                        if (!this.filter.matches(CraftTweakerMC.getIItemStackForMatching(recipe.getValue().func_77571_b()))) {
                            continue;
                        }
                        toRemove.add(recipe.getKey());
                    }
                    else {
                        toRemove.add(recipe.getKey());
                    }
                }
            }
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            if (this.recipeName == null) {
                return "No name for the recipe to remove was given.";
            }
            if (this.filter != null) {
                return "Removing recipe with name \"" + this.recipeName + "\", Matching filter: " + this.filter.getDisplayName();
            }
            return "Removing recipe with name \"" + this.recipeName + "\"";
        }
    }
    
    public static class ActionRemoveRecipeByMod extends ActionBaseRemoveRecipes
    {
        String modid;
        
        public ActionRemoveRecipeByMod(final String modid) {
            this.modid = modid;
        }
        
        @Override
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IRecipe> recipe : MCRecipeManager.recipes) {
                if (recipe.getKey().func_110624_b().equalsIgnoreCase(this.modid)) {
                    toRemove.add(recipe.getKey());
                }
            }
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            return "Removing recipes matching: " + this.modid;
        }
    }
    
    public static class ActionRemoveRecipeByRegex extends ActionBaseRemoveRecipes
    {
        String regexCheck;
        IItemStack filter;
        
        public ActionRemoveRecipeByRegex(final String regexCheck, final IItemStack filter) {
            this.regexCheck = regexCheck;
            this.filter = filter;
        }
        
        @Override
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            final Pattern p = Pattern.compile(this.regexCheck);
            for (final Map.Entry<ResourceLocation, IRecipe> recipe : MCRecipeManager.recipes) {
                final ResourceLocation resourceLocation = recipe.getKey();
                final Matcher m = p.matcher(resourceLocation.toString());
                if (m.matches()) {
                    if (this.filter != null) {
                        if (!this.filter.matches(CraftTweakerMC.getIItemStackForMatching(recipe.getValue().func_77571_b()))) {
                            continue;
                        }
                        toRemove.add(recipe.getKey());
                    }
                    else {
                        toRemove.add(resourceLocation);
                    }
                }
            }
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            if (this.regexCheck == null) {
                return "No regex String for the recipe to remove was given.";
            }
            if (this.filter != null) {
                return "Removing all recipes matching this regex: \"" + this.regexCheck + "\", Matching filter: " + this.filter.getDisplayName();
            }
            return "Removing all recipes matching this regex: \"" + this.regexCheck + "\"";
        }
    }
    
    public static class ActionRemoveAllRecipes extends ActionBaseRemoveRecipes
    {
        @Override
        public void apply() {
            final List<ResourceLocation> toRemove = new ArrayList<ResourceLocation>();
            for (final Map.Entry<ResourceLocation, IRecipe> recipe : MCRecipeManager.recipes) {
                toRemove.add(recipe.getKey());
            }
            super.removeRecipes(toRemove);
        }
        
        @Override
        public String describe() {
            return "Removing all crafting recipes";
        }
    }
    
    public static class ActionBaseAddRecipe implements IAction
    {
        protected MCRecipeBase recipe;
        protected IItemStack output;
        protected boolean isShaped;
        protected String name;
        
        @Deprecated
        public ActionBaseAddRecipe() {
        }
        
        private ActionBaseAddRecipe(final MCRecipeBase recipe, final IItemStack output, final boolean isShaped) {
            this.recipe = recipe;
            this.output = output;
            this.isShaped = isShaped;
            if (recipe.hasTransformers()) {
                MCRecipeManager.transformerRecipes.add(recipe);
            }
            if (recipe.hasRecipeAction()) {
                MCRecipeManager.actionRecipes.add(recipe);
            }
        }
        
        public IItemStack getOutput() {
            return this.output;
        }
        
        public void setOutput(final IItemStack output) {
            this.output = output;
        }
        
        public String getName() {
            return this.name;
        }
        
        protected void setName(final String name) {
            if (name != null) {
                final String proposedName = MCRecipeManager.cleanRecipeName(name);
                if (MCRecipeManager.usedRecipeNames.contains(proposedName)) {
                    this.name = this.calculateName();
                    CraftTweakerAPI.logWarning("Recipe name [" + name + "] has duplicate uses, defaulting to calculated hash!");
                }
                else {
                    this.name = proposedName;
                }
            }
            else {
                this.name = this.calculateName();
            }
            MCRecipeManager.usedRecipeNames.add(this.name);
        }
        
        public String calculateName() {
            int hash;
            for (hash = this.recipe.toCommandString().hashCode(); MCRecipeManager.usedHashes.contains(hash); ++hash) {}
            MCRecipeManager.usedHashes.add(hash);
            return (this.isShaped ? "ct_shaped" : "ct_shapeless") + hash;
        }
        
        @Override
        public void apply() {
            ForgeRegistries.RECIPES.register((IForgeRegistryEntry)this.recipe.setRegistryName(new ResourceLocation("crafttweaker", this.name)));
        }
        
        @Override
        public String describe() {
            if (this.output != null) {
                return "Adding " + (this.isShaped ? "shaped" : "shapeless") + " recipe for " + this.output.getDisplayName() + " with name " + this.name;
            }
            return "Trying to add " + (this.isShaped ? "shaped" : "shapeless") + "recipe without correct output";
        }
        
        public MCRecipeBase getRecipe() {
            return this.recipe;
        }
    }
    
    private static class ActionAddShapedRecipe extends ActionBaseAddRecipe
    {
        public ActionAddShapedRecipe(final IItemStack output, final IIngredient[][] ingredients, final IRecipeFunction function, final IRecipeAction action, final boolean mirrored, final boolean hidden) {
            this(null, output, ingredients, function, action, mirrored, hidden);
        }
        
        public ActionAddShapedRecipe(final String name, final IItemStack output, final IIngredient[][] ingredients, final IRecipeFunction function, final IRecipeAction action, final boolean mirrored, final boolean hidden) {
            super((MCRecipeBase)new MCRecipeShaped(ingredients, output, function, action, mirrored, hidden), output, true);
            this.setName(name);
        }
    }
    
    private static class ActionAddShapelessRecipe extends ActionBaseAddRecipe
    {
        public ActionAddShapelessRecipe(final IItemStack output, final IIngredient[] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action) {
            this(null, output, ingredients, function, action, false);
        }
        
        public ActionAddShapelessRecipe(final String name, final IItemStack output, final IIngredient[] ingredients, @Optional final IRecipeFunction function, @Optional final IRecipeAction action, final boolean hidden) {
            super((MCRecipeBase)new MCRecipeShapeless(ingredients, output, function, action, hidden), output, false);
            this.setName(name);
        }
    }
    
    public static class SubActionReplaceAllOccurences implements IAction
    {
        private SubActionReplaceAllOccurences next;
        private final IIngredient toReplace;
        private final IIngredient replaceWith;
        private final IIngredient forOutput;
        
        public SubActionReplaceAllOccurences(final IIngredient toReplace, final IIngredient replaceWith, final IIngredient forOutput) {
            this.toReplace = ((toReplace == null) ? MCItemStack.EMPTY : toReplace);
            this.replaceWith = replaceWith;
            this.forOutput = forOutput;
        }
        
        @Override
        public void apply() {
            if (ActionReplaceAllOccurences.INSTANCE.currentModifiedRecipe == null) {
                return;
            }
            if (this.forOutput == null || this.forOutput.contains(ActionReplaceAllOccurences.INSTANCE.currentModifiedRecipe.getOutput())) {
                this.applyShapedPattern();
                this.applyShapelessPattern();
            }
        }
        
        @Override
        public String describe() {
            final String replaceWithName = (this.replaceWith == null) ? MCItemStack.EMPTY.toString() : this.replaceWith.toString();
            return "Removing all occurences of ingredient: " + this.toReplace + " and replacing them with " + replaceWithName;
        }
        
        private IIngredient changeIngredient(@Nullable final IIngredient input) {
            if (input == null) {
                return (this.toReplace == MCItemStack.EMPTY) ? this.replaceWith : null;
            }
            final List<IItemStack> inputItems = input.getItems();
            if (inputItems == null) {
                return input;
            }
            if (inputItems.size() == 1) {
                if (this.toReplace.matches(inputItems.get(0))) {
                    return this.replaceWith;
                }
            }
            else if (inputItems.size() > 1 && inputItems.removeIf(this.toReplace::matches)) {
                if (inputItems.isEmpty()) {
                    return this.replaceWith;
                }
                final IIngredient temp = new IngredientOr(inputItems.toArray(new IIngredient[0]));
                return (this.replaceWith == null) ? temp : temp.or(this.replaceWith);
            }
            return input;
        }
        
        private void applyShapelessPattern() {
            if (ActionReplaceAllOccurences.INSTANCE.ingredients1D != null) {
                boolean replaceWithAir = false;
                for (int i = 0; i < ActionReplaceAllOccurences.INSTANCE.ingredients1D.length; ++i) {
                    final IIngredient ingredient = ActionReplaceAllOccurences.INSTANCE.ingredients1D[i];
                    final IIngredient changeResult = this.changeIngredient(ingredient);
                    if (changeResult == null) {
                        replaceWithAir = true;
                    }
                    if (changeResult != ingredient) {
                        ActionReplaceAllOccurences.INSTANCE.ingredients1D[i] = changeResult;
                        ActionReplaceAllOccurences.INSTANCE.recipeModified = true;
                    }
                }
                if (replaceWithAir) {
                    ActionReplaceAllOccurences.INSTANCE.ingredients1D = (IIngredient[])ArrayUtils.removeAllOccurences((Object[])ActionReplaceAllOccurences.INSTANCE.ingredients1D, (Object)null);
                }
            }
        }
        
        private void applyShapedPattern() {
            if (ActionReplaceAllOccurences.INSTANCE.ingredients2D != null) {
                for (int i = 0; i < ActionReplaceAllOccurences.INSTANCE.ingredients2D.length; ++i) {
                    for (int j = 0; j < ActionReplaceAllOccurences.INSTANCE.ingredients2D[i].length; ++j) {
                        final IIngredient ingredient = ActionReplaceAllOccurences.INSTANCE.ingredients2D[i][j];
                        final IIngredient changeResult = this.changeIngredient(ingredient);
                        if (changeResult != ingredient) {
                            ActionReplaceAllOccurences.INSTANCE.ingredients2D[i][j] = changeResult;
                            ActionReplaceAllOccurences.INSTANCE.recipeModified = true;
                        }
                    }
                }
            }
        }
    }
    
    public enum ActionReplaceAllOccurences implements IAction
    {
        INSTANCE;
        
        private SubActionReplaceAllOccurences first;
        private SubActionReplaceAllOccurences last;
        private ICraftingRecipe currentModifiedRecipe;
        private IIngredient[] ingredients1D;
        private IIngredient[][] ingredients2D;
        private boolean recipeModified;
        private final List<ActionRemoveRecipeByRecipeName> toRemoveRecipe;
        
        private ActionReplaceAllOccurences() {
            this.recipeModified = false;
            this.toRemoveRecipe = new ArrayList<ActionRemoveRecipeByRecipeName>();
        }
        
        public void setCurrentModifiedRecipe(final ICraftingRecipe currentModifiedRecipe) {
            if (currentModifiedRecipe == null || currentModifiedRecipe.getOutput() == null) {
                return;
            }
            this.currentModifiedRecipe = currentModifiedRecipe;
            if (currentModifiedRecipe.isShaped()) {
                this.ingredients2D = currentModifiedRecipe.getIngredients2D();
            }
            else {
                this.ingredients1D = currentModifiedRecipe.getIngredients1D();
            }
        }
        
        public void addSubAction(final SubActionReplaceAllOccurences subAction) {
            if (this.first == null) {
                this.first = subAction;
            }
            if (this.last != null) {
                this.last.next = subAction;
            }
            this.last = subAction;
        }
        
        public boolean hasSubAction() {
            return this.first != null;
        }
        
        public void clear() {
            final SubActionReplaceAllOccurences subActionReplaceAllOccurences = null;
            this.last = subActionReplaceAllOccurences;
            this.first = subActionReplaceAllOccurences;
            this.toRemoveRecipe.clear();
        }
        
        @Override
        public void apply() {
            if (this.currentModifiedRecipe == null) {
                return;
            }
            for (SubActionReplaceAllOccurences current = this.first; current != null; current = current.next) {
                current.apply();
            }
            if (this.recipeModified) {
                this.toRemoveRecipe.add(new ActionRemoveRecipeByRecipeName(this.currentModifiedRecipe.getFullResourceName(), null));
                final String name = this.currentModifiedRecipe.getResourceDomain() + "_" + this.currentModifiedRecipe.getName() + "_modified";
                final IItemStack out = this.currentModifiedRecipe.getOutput();
                if (this.currentModifiedRecipe.isShaped()) {
                    CraftTweakerAPI.recipes.addShaped(name, out, this.ingredients2D, null, null);
                }
                else {
                    CraftTweakerAPI.recipes.addShapeless(name, out, this.ingredients1D, null, null);
                }
            }
            this.currentModifiedRecipe = null;
            this.ingredients1D = null;
            this.ingredients2D = null;
            this.recipeModified = false;
        }
        
        public void describeSubActions() {
            for (SubActionReplaceAllOccurences current = this.first; current != null; current = current.next) {
                CraftTweakerAPI.logInfo(current.describe());
            }
        }
        
        public void removeOldRecipes() {
            CraftTweaker.INSTANCE.applyActions(this.toRemoveRecipe, "Removing old recipes for replace occurrences action", "Failed to remove old recipes for replace occurrences action");
        }
        
        @Override
        public String describe() {
            return null;
        }
    }
    
    private static class ContainerVirtual extends Container
    {
        public boolean func_75145_c(final EntityPlayer var1) {
            return false;
        }
    }
}
