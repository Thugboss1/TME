// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import com.google.common.base.Preconditions;
import mezz.jei.gui.recipes.RecipeLayout;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import net.minecraft.inventory.Container;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.api.ingredients.VanillaTypes;
import com.google.common.collect.ImmutableCollection;
import java.util.function.Function;
import java.util.Comparator;
import com.google.common.collect.UnmodifiableIterator;
import mezz.jei.Internal;
import mezz.jei.plugins.vanilla.furnace.SmeltingRecipe;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.ingredients.Ingredients;
import javax.annotation.Nullable;
import mezz.jei.util.ErrorUtil;
import mezz.jei.gui.Focus;
import mezz.jei.api.recipe.IFocus;
import net.minecraftforge.fml.common.ProgressManager;
import mezz.jei.util.Log;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.ingredients.IIngredientRegistry;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Supplier;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import mezz.jei.collect.SetMultiMap;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.collect.Table;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableListMultimap;
import mezz.jei.gui.recipes.RecipeClickableArea;
import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import com.google.common.collect.ImmutableTable;
import java.util.List;
import java.util.Set;
import mezz.jei.api.recipe.IRecipeCategory;
import com.google.common.collect.ImmutableMultimap;
import mezz.jei.api.recipe.IRecipeHandler;
import com.google.common.collect.ImmutableList;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.api.IRecipeRegistry;

public class RecipeRegistry implements IRecipeRegistry
{
    private final IngredientRegistry ingredientRegistry;
    @Deprecated
    private final ImmutableList<IRecipeHandler> unsortedRecipeHandlers;
    private final ImmutableMultimap<String, IRecipeHandler> recipeHandlers;
    private final ImmutableList<IRecipeCategory> recipeCategories;
    private final Set<String> hiddenRecipeCategoryUids;
    private final List<IRecipeCategory> recipeCategoriesVisibleCache;
    private final ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers;
    private final ImmutableMultimap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreasMap;
    private final ImmutableListMultimap<IRecipeCategory, Object> recipeCatalysts;
    private final ImmutableMap<String, IRecipeCategory> recipeCategoriesMap;
    private final RecipeCategoryComparator recipeCategoryComparator;
    private final Table<String, Object, IRecipeWrapper> wrapperMaps;
    private final ListMultiMap<IRecipeCategory, IRecipeWrapper> recipeWrappersForCategories;
    private final RecipeMap recipeInputMap;
    private final RecipeMap recipeOutputMap;
    private final List<RecipeRegistryPluginSafeWrapper> plugins;
    private final SetMultiMap<String, IRecipeWrapper> hiddenRecipes;
    
    public RecipeRegistry(final List<IRecipeCategory> recipeCategories, final List<IRecipeHandler> unsortedRecipeHandlers, final ListMultiMap<String, IRecipeHandler> recipeHandlers, final ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers, final List<Object> unsortedRecipes, final ListMultiMap<String, Object> recipes, final ListMultiMap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreasMap, final ListMultiMap<String, Object> recipeCatalysts, final IngredientRegistry ingredientRegistry, final List<IRecipeRegistryPlugin> plugins) {
        this.hiddenRecipeCategoryUids = new HashSet<String>();
        this.recipeCategoriesVisibleCache = new ArrayList<IRecipeCategory>();
        this.wrapperMaps = new Table<String, Object, IRecipeWrapper>(new HashMap<String, Map<Object, IRecipeWrapper>>(), (Supplier<Map<Object, IRecipeWrapper>>)IdentityHashMap::new);
        this.recipeWrappersForCategories = new ListMultiMap<IRecipeCategory, IRecipeWrapper>();
        this.plugins = new ArrayList<RecipeRegistryPluginSafeWrapper>();
        this.hiddenRecipes = new SetMultiMap<String, IRecipeWrapper>(() -> Collections.newSetFromMap(new IdentityHashMap<Object, Boolean>()));
        this.ingredientRegistry = ingredientRegistry;
        this.recipeTransferHandlers = recipeTransferHandlers;
        this.recipeHandlers = (ImmutableMultimap<String, IRecipeHandler>)recipeHandlers.toImmutable();
        this.unsortedRecipeHandlers = buildRecipeHandlersList(unsortedRecipeHandlers);
        this.recipeClickableAreasMap = recipeClickableAreasMap.toImmutable();
        this.recipeCategories = (ImmutableList<IRecipeCategory>)ImmutableList.copyOf((Collection)recipeCategories);
        this.recipeCategoryComparator = new RecipeCategoryComparator(recipeCategories);
        this.recipeCategoriesMap = buildRecipeCategoriesMap(recipeCategories);
        this.recipeInputMap = new RecipeMap(this.recipeCategoryComparator, ingredientRegistry);
        this.recipeOutputMap = new RecipeMap(this.recipeCategoryComparator, ingredientRegistry);
        this.addRecipes(unsortedRecipes, recipes);
        final ImmutableListMultimap.Builder<IRecipeCategory, Object> recipeCatalystsBuilder = (ImmutableListMultimap.Builder<IRecipeCategory, Object>)ImmutableListMultimap.builder();
        final ImmutableMultimap.Builder<String, String> categoriesForRecipeCatalystKeysBuilder = (ImmutableMultimap.Builder<String, String>)ImmutableMultimap.builder();
        for (final Map.Entry<String, List<Object>> recipeCatalystEntry : recipeCatalysts.entrySet()) {
            final String recipeCategoryUid = recipeCatalystEntry.getKey();
            final IRecipeCategory recipeCategory = (IRecipeCategory)this.recipeCategoriesMap.get((Object)recipeCategoryUid);
            if (recipeCategory != null) {
                final Collection<Object> catalystIngredients = recipeCatalystEntry.getValue();
                recipeCatalystsBuilder.putAll((Object)recipeCategory, (Iterable)catalystIngredients);
                for (final Object catalystIngredient : catalystIngredients) {
                    final IIngredientType ingredientType = ingredientRegistry.getIngredientType(catalystIngredient);
                    final IIngredientHelper ingredientHelper = ingredientRegistry.getIngredientHelper((IIngredientType<Object>)ingredientType);
                    this.recipeInputMap.addRecipeCategory(recipeCategory, catalystIngredient, ingredientHelper);
                    final String catalystIngredientKey = this.getUniqueId(catalystIngredient);
                    categoriesForRecipeCatalystKeysBuilder.put((Object)catalystIngredientKey, (Object)recipeCategoryUid);
                }
            }
        }
        this.recipeCatalysts = (ImmutableListMultimap<IRecipeCategory, Object>)recipeCatalystsBuilder.build();
        final ImmutableMultimap<String, String> categoriesForRecipeCatalystKeys = (ImmutableMultimap<String, String>)categoriesForRecipeCatalystKeysBuilder.build();
        final IRecipeRegistryPlugin internalRecipeRegistryPlugin = new InternalRecipeRegistryPlugin(this, categoriesForRecipeCatalystKeys, ingredientRegistry, this.recipeCategoriesMap, this.recipeInputMap, this.recipeOutputMap, this.recipeWrappersForCategories);
        this.plugins.add(new RecipeRegistryPluginSafeWrapper(internalRecipeRegistryPlugin));
        for (final IRecipeRegistryPlugin plugin : plugins) {
            this.plugins.add(new RecipeRegistryPluginSafeWrapper(plugin));
        }
    }
    
    private <T> String getUniqueId(final T ingredient) {
        final IIngredientHelper<T> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        return ingredientHelper.getUniqueId(ingredient);
    }
    
    private static ImmutableMap<String, IRecipeCategory> buildRecipeCategoriesMap(final List<IRecipeCategory> recipeCategories) {
        final ImmutableMap.Builder<String, IRecipeCategory> mapBuilder = (ImmutableMap.Builder<String, IRecipeCategory>)ImmutableMap.builder();
        for (final IRecipeCategory recipeCategory : recipeCategories) {
            mapBuilder.put((Object)recipeCategory.getUid(), (Object)recipeCategory);
        }
        return (ImmutableMap<String, IRecipeCategory>)mapBuilder.build();
    }
    
    private static ImmutableList<IRecipeHandler> buildRecipeHandlersList(final List<IRecipeHandler> recipeHandlers) {
        final ImmutableList.Builder<IRecipeHandler> listBuilder = (ImmutableList.Builder<IRecipeHandler>)ImmutableList.builder();
        final Set<Class> recipeHandlerClasses = new HashSet<Class>();
        for (final IRecipeHandler recipeHandler : recipeHandlers) {
            if (recipeHandler == null) {
                continue;
            }
            final Class recipeClass = recipeHandler.getRecipeClass();
            if (recipeHandlerClasses.contains(recipeClass)) {
                Log.get().error("A Recipe Handler has already been registered for this recipe class: {}", (Object)recipeClass.getName());
            }
            else {
                recipeHandlerClasses.add(recipeClass);
                listBuilder.add((Object)recipeHandler);
            }
        }
        return (ImmutableList<IRecipeHandler>)listBuilder.build();
    }
    
    private void addRecipes(final List<Object> unsortedRecipes, final ListMultiMap<String, Object> recipes) {
        final Collection<Map.Entry<String, List<Object>>> entries = (Collection<Map.Entry<String, List<Object>>>)recipes.entrySet();
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Loading recipes", recipes.getTotalSize() + unsortedRecipes.size());
        for (final Map.Entry<String, List<Object>> entry : entries) {
            final String recipeCategoryUid = entry.getKey();
            for (final Object recipe : entry.getValue()) {
                progressBar.step("");
                this.addRecipe(recipe, recipe.getClass(), recipeCategoryUid);
            }
        }
        for (final Object recipe2 : unsortedRecipes) {
            progressBar.step("");
            this.addRecipe(recipe2, recipe2.getClass(), null);
        }
        ProgressManager.pop(progressBar);
    }
    
    @Override
    public <V> IFocus<V> createFocus(final IFocus.Mode mode, final V ingredient) {
        return new Focus<V>(mode, ingredient);
    }
    
    @Deprecated
    @Override
    public void addRecipe(final Object recipe) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.assertMainThread();
        this.addRecipe(recipe, recipe.getClass(), null);
    }
    
    @Deprecated
    @Override
    public void addRecipe(final IRecipeWrapper recipe, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        final IRecipeCategory recipeCategory = this.getRecipeCategory(recipeCategoryUid);
        if (recipeCategory == null) {
            Log.get().error("No recipe category registered for recipeCategoryUid: {}", (Object)recipeCategoryUid);
            return;
        }
        if (this.hiddenRecipes.contains(recipeCategoryUid, recipe)) {
            this.unhideRecipe(recipe, recipeCategoryUid);
        }
        else {
            this.addRecipe(recipe, recipe, recipeCategory);
        }
    }
    
    private <T> void addRecipe(final T recipe, final Class<? extends T> recipeClass, @Nullable String recipeCategoryUid) {
        if (recipeCategoryUid == null) {
            final IRecipeHandler<T> recipeHandler = this.getRecipeHandler(recipeClass, (String)null);
            if (recipeHandler == null) {
                Log.get().error("Could not determine recipe category for recipe: {}", (Object)recipeClass);
                return;
            }
            recipeCategoryUid = recipeHandler.getRecipeCategoryUid(recipe);
        }
        final IRecipeWrapper recipeWrapper = this.getRecipeWrapper(recipe, recipeClass, recipeCategoryUid);
        if (recipeWrapper != null) {
            final IRecipeCategory recipeCategory = this.getRecipeCategory(recipeCategoryUid);
            if (recipeCategory == null) {
                Log.get().error("No recipe category registered for recipeCategoryUid: {}", (Object)recipeCategoryUid);
                return;
            }
            this.addRecipe(recipe, recipeWrapper, recipeCategory);
        }
        else {
            Log.get().debug("No recipe wrapper for recipe: {}", (Object)ErrorUtil.getNameForRecipe(recipe));
        }
    }
    
    @Nullable
    @Override
    public IRecipeCategory getRecipeCategory(final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        return (IRecipeCategory)this.recipeCategoriesMap.get((Object)recipeCategoryUid);
    }
    
    private static <T> void logBrokenRecipeHandler(final T recipe, final IRecipeHandler<T> recipeHandler, final Throwable e) {
        final StringBuilder recipeInfoBuilder = new StringBuilder();
        try {
            recipeInfoBuilder.append(recipe);
        }
        catch (final RuntimeException e2) {
            Log.get().error("Failed recipe.toString", (Throwable)e2);
            recipeInfoBuilder.append(recipe.getClass());
        }
        recipeInfoBuilder.append("\nRecipe Handler failed to create recipe wrapper\n");
        recipeInfoBuilder.append(recipeHandler.getClass());
        Log.get().error("{}", (Object)recipeInfoBuilder.toString(), (Object)e);
    }
    
    private <T> void addRecipe(final T recipe, final IRecipeWrapper recipeWrapper, final IRecipeCategory recipeCategory) {
        try {
            this.addRecipeUnchecked((Object)recipe, recipeWrapper, recipeCategory);
        }
        catch (final BrokenCraftingRecipeException e) {
            Log.get().error("Found a broken crafting recipe.", (Throwable)e);
        }
        catch (final RuntimeException | LinkageError e2) {
            final String recipeInfo = ErrorUtil.getInfoFromRecipe(recipe, recipeWrapper);
            Log.get().error("Found a broken recipe: {}\n", (Object)recipeInfo, (Object)e2);
        }
    }
    
    private <T> void addRecipeUnchecked(final T recipe, final IRecipeWrapper recipeWrapper, final IRecipeCategory recipeCategory) {
        this.wrapperMaps.put(recipeCategory.getUid(), recipe, recipeWrapper);
        final Ingredients ingredients = this.getIngredients(recipeWrapper);
        this.recipeInputMap.addRecipe(recipeWrapper, recipeCategory, ingredients.getInputIngredients());
        this.recipeOutputMap.addRecipe(recipeWrapper, recipeCategory, ingredients.getOutputIngredients());
        this.recipeWrappersForCategories.put(recipeCategory, recipeWrapper);
        this.unhideRecipe(recipeWrapper, recipeCategory.getUid());
        this.recipeCategoriesVisibleCache.clear();
    }
    
    public Ingredients getIngredients(final IRecipeWrapper recipeWrapper) {
        final Ingredients ingredients = new Ingredients();
        recipeWrapper.getIngredients(ingredients);
        return ingredients;
    }
    
    @Deprecated
    @Override
    public void removeRecipe(final Object recipe) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.assertMainThread();
        final List<IRecipeHandler<Object>> recipeHandlers1 = this.getRecipeHandlers(recipe.getClass());
        for (final IRecipeHandler<Object> recipeHandler : recipeHandlers1) {
            final String recipeCategoryUid = recipeHandler.getRecipeCategoryUid(recipe);
            this.removeRecipe(recipe, recipeCategoryUid);
        }
    }
    
    private <T> void removeRecipe(final T recipe, final String recipeCategoryUid) {
        final IRecipeCategory recipeCategory = (IRecipeCategory)this.recipeCategoriesMap.get((Object)recipeCategoryUid);
        if (recipeCategory == null) {
            Log.get().error("No recipe category registered for recipeCategoryUid: {}", (Object)recipeCategoryUid);
            return;
        }
        try {
            final IRecipeWrapper recipeWrapper = this.getRecipeWrapper(recipe, recipeCategory.getUid());
            if (recipeWrapper != null) {
                this.hideRecipe(recipeWrapper, recipeCategoryUid);
            }
        }
        catch (final BrokenCraftingRecipeException e) {
            Log.get().error("Found a broken crafting recipe.", (Throwable)e);
        }
    }
    
    @Deprecated
    @Override
    public void removeRecipe(final IRecipeWrapper recipe, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        this.hideRecipe(recipe, recipeCategoryUid);
    }
    
    @Deprecated
    @Override
    public void addSmeltingRecipe(final List<ItemStack> inputs, final ItemStack output) {
        ErrorUtil.checkNotEmpty(inputs, "inputs");
        ErrorUtil.checkNotEmpty(output, "output");
        final SmeltingRecipe smeltingRecipe = new SmeltingRecipe(inputs, output);
        this.addRecipe(smeltingRecipe);
    }
    
    @Deprecated
    @Override
    public IRecipeWrapper createSmeltingRecipe(final List<ItemStack> inputs, final ItemStack output) {
        return Internal.getHelpers().getVanillaRecipeFactory().createSmeltingRecipe(inputs, output);
    }
    
    @Deprecated
    @Override
    public IRecipeWrapper createAnvilRecipe(final ItemStack leftInput, final List<ItemStack> rightInputs, final List<ItemStack> outputs) {
        return Internal.getHelpers().getVanillaRecipeFactory().createAnvilRecipe(leftInput, rightInputs, outputs);
    }
    
    @Deprecated
    @Override
    public IRecipeWrapper createBrewingRecipe(final List<ItemStack> ingredients, final ItemStack potionInput, final ItemStack potionOutput) {
        return Internal.getHelpers().getVanillaRecipeFactory().createBrewingRecipe(ingredients, potionInput, potionOutput);
    }
    
    @Override
    public List<IRecipeCategory> getRecipeCategories() {
        if (this.recipeCategoriesVisibleCache.isEmpty()) {
            for (final IRecipeCategory<?> recipeCategory : this.recipeCategories) {
                if (this.isCategoryVisible(recipeCategory)) {
                    this.recipeCategoriesVisibleCache.add(recipeCategory);
                }
            }
        }
        return this.recipeCategoriesVisibleCache;
    }
    
    private boolean isCategoryVisible(final IRecipeCategory<?> recipeCategory) {
        if (this.hiddenRecipeCategoryUids.contains(recipeCategory.getUid())) {
            return false;
        }
        final List<Object> allCatalysts = this.getRecipeCatalysts(recipeCategory, true);
        if (!allCatalysts.isEmpty()) {
            final List<Object> visibleCatalysts = this.getRecipeCatalysts(recipeCategory, false);
            if (visibleCatalysts.isEmpty()) {
                return false;
            }
        }
        return !this.getRecipeWrappers(recipeCategory).isEmpty();
    }
    
    @Override
    public List<IRecipeCategory> getRecipeCategories(final List<String> recipeCategoryUids) {
        ErrorUtil.checkNotNull(recipeCategoryUids, "recipeCategoryUids");
        final List<IRecipeCategory> categories = new ArrayList<IRecipeCategory>();
        for (final String recipeCategoryUid : recipeCategoryUids) {
            final IRecipeCategory<?> recipeCategory = (IRecipeCategory<?>)this.recipeCategoriesMap.get((Object)recipeCategoryUid);
            if (recipeCategory != null && this.getRecipeCategories().contains(recipeCategory)) {
                categories.add(recipeCategory);
            }
        }
        final Comparator<IRecipeCategory> comparator = (Comparator<IRecipeCategory>)Comparator.comparing((Function<? super IRecipeCategory, ?>)IRecipeCategory::getUid, (Comparator<? super Object>)this.recipeCategoryComparator);
        categories.sort(comparator);
        return (List<IRecipeCategory>)Collections.unmodifiableList((List<? extends IRecipeCategory>)categories);
    }
    
    @Deprecated
    @Nullable
    @Override
    public <T> IRecipeHandler<T> getRecipeHandler(final Class<? extends T> recipeClass) {
        return this.getRecipeHandler(recipeClass, (String)null);
    }
    
    @Nullable
    @Override
    public IRecipeWrapper getRecipeWrapper(final Object recipe, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.checkNotEmpty(recipeCategoryUid, "recipeCategoryUid");
        return this.getRecipeWrapper(recipe, recipe.getClass(), recipeCategoryUid);
    }
    
    @Nullable
    private <T> IRecipeWrapper getRecipeWrapper(final T recipe, final Class<? extends T> recipeClass, final String recipeCategoryUid) {
        IRecipeWrapper recipeWrapper = this.wrapperMaps.get(recipeCategoryUid, recipe);
        if (recipeWrapper != null) {
            return recipeWrapper;
        }
        final IRecipeHandler<T> recipeHandler = this.getRecipeHandler(recipeClass, recipeCategoryUid);
        if (recipeHandler != null) {
            try {
                if (!recipeHandler.isRecipeValid(recipe)) {
                    return null;
                }
            }
            catch (final RuntimeException | LinkageError e) {
                Log.get().error("Recipe check crashed", e);
                return null;
            }
            try {
                recipeWrapper = recipeHandler.getRecipeWrapper(recipe);
                this.wrapperMaps.put(recipeCategoryUid, recipe, recipeWrapper);
                return recipeWrapper;
            }
            catch (final RuntimeException | LinkageError e) {
                logBrokenRecipeHandler(recipe, recipeHandler, e);
                return null;
            }
        }
        if (recipe instanceof IRecipeWrapper) {
            return (IRecipeWrapper)recipe;
        }
        return null;
    }
    
    @Nullable
    private <T> IRecipeHandler<T> getRecipeHandler(final Class<? extends T> recipeClass, @Nullable final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeClass, "recipeClass");
        ImmutableCollection<IRecipeHandler> recipeHandlers;
        if (recipeCategoryUid != null) {
            recipeHandlers = (ImmutableCollection<IRecipeHandler>)this.recipeHandlers.get((Object)recipeCategoryUid);
        }
        else {
            recipeHandlers = (ImmutableCollection<IRecipeHandler>)this.recipeHandlers.values();
        }
        for (final IRecipeHandler<?> recipeHandler : recipeHandlers) {
            if (recipeHandler.getRecipeClass().equals(recipeClass)) {
                return (IRecipeHandler<T>)recipeHandler;
            }
        }
        for (final IRecipeHandler<?> recipeHandler : this.unsortedRecipeHandlers) {
            if (recipeHandler.getRecipeClass().equals(recipeClass)) {
                return (IRecipeHandler<T>)recipeHandler;
            }
        }
        for (final IRecipeHandler<?> recipeHandler : recipeHandlers) {
            if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
                return (IRecipeHandler<T>)recipeHandler;
            }
        }
        for (final IRecipeHandler<?> recipeHandler : this.unsortedRecipeHandlers) {
            if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
                return (IRecipeHandler<T>)recipeHandler;
            }
        }
        return null;
    }
    
    @Deprecated
    private <T> List<IRecipeHandler<T>> getRecipeHandlers(final Class<? extends T> recipeClass) {
        ErrorUtil.checkNotNull(recipeClass, "recipeClass");
        final List<IRecipeHandler<T>> recipeHandlers = new ArrayList<IRecipeHandler<T>>();
        final ImmutableCollection<IRecipeHandler> allRecipeHandlers = (ImmutableCollection<IRecipeHandler>)this.recipeHandlers.values();
        for (final IRecipeHandler<?> recipeHandler : allRecipeHandlers) {
            if (recipeHandler.getRecipeClass().equals(recipeClass)) {
                recipeHandlers.add((IRecipeHandler<T>)recipeHandler);
            }
        }
        for (final IRecipeHandler<?> recipeHandler : this.unsortedRecipeHandlers) {
            if (recipeHandler.getRecipeClass().equals(recipeClass)) {
                recipeHandlers.add((IRecipeHandler<T>)recipeHandler);
            }
        }
        for (final IRecipeHandler<?> recipeHandler : allRecipeHandlers) {
            if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
                recipeHandlers.add((IRecipeHandler<T>)recipeHandler);
            }
        }
        for (final IRecipeHandler<?> recipeHandler : this.unsortedRecipeHandlers) {
            if (recipeHandler.getRecipeClass().isAssignableFrom(recipeClass)) {
                recipeHandlers.add((IRecipeHandler<T>)recipeHandler);
            }
        }
        return recipeHandlers;
    }
    
    @Nullable
    public RecipeClickableArea getRecipeClickableArea(final GuiContainer gui, final int mouseX, final int mouseY) {
        final ImmutableCollection<RecipeClickableArea> recipeClickableAreas = (ImmutableCollection<RecipeClickableArea>)this.recipeClickableAreasMap.get((Object)gui.getClass());
        for (final RecipeClickableArea recipeClickableArea : recipeClickableAreas) {
            if (recipeClickableArea.checkHover(mouseX, mouseY)) {
                return recipeClickableArea;
            }
        }
        return null;
    }
    
    @Override
    public <V> List<IRecipeCategory> getRecipeCategories(IFocus<V> focus) {
        focus = Focus.check(focus);
        final List<String> allRecipeCategoryUids = new ArrayList<String>();
        for (final IRecipeRegistryPlugin plugin : this.plugins) {
            final List<String> recipeCategoryUids = plugin.getRecipeCategoryUids(focus);
            for (final String recipeCategoryUid : recipeCategoryUids) {
                if (!allRecipeCategoryUids.contains(recipeCategoryUid)) {
                    if (this.hiddenRecipes.containsKey(recipeCategoryUid)) {
                        final IRecipeCategory<?> recipeCategory = this.getRecipeCategory(recipeCategoryUid);
                        if (recipeCategory == null) {
                            continue;
                        }
                        final List<?> recipeWrappers = this.getRecipeWrappers(recipeCategory, focus);
                        if (recipeWrappers.isEmpty()) {
                            continue;
                        }
                        allRecipeCategoryUids.add(recipeCategoryUid);
                    }
                    else {
                        allRecipeCategoryUids.add(recipeCategoryUid);
                    }
                }
            }
        }
        return this.getRecipeCategories(allRecipeCategoryUids);
    }
    
    @Override
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, IFocus<V> focus) {
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        focus = Focus.check(focus);
        final List<T> allRecipeWrappers = new ArrayList<T>();
        for (final IRecipeRegistryPlugin plugin : this.plugins) {
            final List<T> recipeWrappers = plugin.getRecipeWrappers(recipeCategory, focus);
            allRecipeWrappers.addAll((Collection<? extends T>)recipeWrappers);
        }
        final Set<T> hidden = (Set<T>)this.hiddenRecipes.get(recipeCategory.getUid());
        allRecipeWrappers.removeAll(hidden);
        return allRecipeWrappers;
    }
    
    @Override
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        final List<T> allRecipeWrappers = new ArrayList<T>();
        for (final IRecipeRegistryPlugin plugin : this.plugins) {
            final List<T> recipeWrappers = plugin.getRecipeWrappers(recipeCategory);
            allRecipeWrappers.addAll((Collection<? extends T>)recipeWrappers);
        }
        final Set<T> hidden = (Set<T>)this.hiddenRecipes.get(recipeCategory.getUid());
        allRecipeWrappers.removeAll(hidden);
        return allRecipeWrappers;
    }
    
    @Deprecated
    @Override
    public List<ItemStack> getCraftingItems(final IRecipeCategory recipeCategory, @Nullable IFocus focus) {
        if (focus != null) {
            focus = Focus.check((IFocus<Object>)focus);
        }
        final List<ItemStack> craftingItems = this.getCraftingItems(recipeCategory);
        if (focus != null && focus.getMode() == IFocus.Mode.INPUT) {
            final Object ingredient = focus.getValue();
            if (ingredient instanceof ItemStack) {
                final ItemStack itemStack = (ItemStack)ingredient;
                final IIngredientHelper<ItemStack> ingredientHelper = this.ingredientRegistry.getIngredientHelper(VanillaTypes.ITEM);
                final ItemStack matchingStack = ingredientHelper.getMatch(craftingItems, itemStack);
                if (matchingStack != null) {
                    return Collections.singletonList(matchingStack);
                }
            }
        }
        return craftingItems;
    }
    
    @Deprecated
    @Override
    public List<ItemStack> getCraftingItems(final IRecipeCategory recipeCategory) {
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        final List<Object> objects = this.getRecipeCatalysts(recipeCategory);
        final List<ItemStack> itemStacks = new ArrayList<ItemStack>();
        for (final Object object : objects) {
            if (object instanceof ItemStack) {
                itemStacks.add((ItemStack)object);
            }
        }
        return Collections.unmodifiableList((List<? extends ItemStack>)itemStacks);
    }
    
    public List<Object> getRecipeCatalysts(final IRecipeCategory recipeCategory, final boolean includeHidden) {
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        final ImmutableList<Object> catalysts = (ImmutableList<Object>)this.recipeCatalysts.get((Object)recipeCategory);
        if (includeHidden) {
            return (List<Object>)catalysts;
        }
        final List<Object> visibleCatalysts = new ArrayList<Object>();
        final IngredientFilter ingredientFilter = Internal.getIngredientFilter();
        for (final Object catalyst : catalysts) {
            if (this.ingredientRegistry.isIngredientVisible(catalyst, ingredientFilter)) {
                visibleCatalysts.add(catalyst);
            }
        }
        return visibleCatalysts;
    }
    
    @Override
    public List<Object> getRecipeCatalysts(final IRecipeCategory recipeCategory) {
        return this.getRecipeCatalysts(recipeCategory, false);
    }
    
    @Nullable
    @Override
    public IRecipeTransferHandler getRecipeTransferHandler(final Container container, final IRecipeCategory recipeCategory) {
        ErrorUtil.checkNotNull(container, "container");
        ErrorUtil.checkNotNull(recipeCategory, "recipeCategory");
        final Class<? extends Container> containerClass = container.getClass();
        final IRecipeTransferHandler recipeTransferHandler = (IRecipeTransferHandler)this.recipeTransferHandlers.get((Object)containerClass, (Object)recipeCategory.getUid());
        if (recipeTransferHandler != null) {
            return recipeTransferHandler;
        }
        return (IRecipeTransferHandler)this.recipeTransferHandlers.get((Object)containerClass, (Object)"universal recipe transfer handler");
    }
    
    @Override
    public <T extends IRecipeWrapper> IRecipeLayoutDrawable createRecipeLayoutDrawable(final IRecipeCategory<T> recipeCategory, final T recipeWrapper, IFocus<?> focus) {
        focus = Focus.check(focus);
        final RecipeLayout recipeLayout = RecipeLayout.create(-1, recipeCategory, recipeWrapper, focus, 0, 0);
        Preconditions.checkNotNull((Object)recipeLayout, (Object)"Recipe layout crashed during creation, see log.");
        return recipeLayout;
    }
    
    @Override
    public void hideRecipe(final IRecipeWrapper recipe, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        this.hiddenRecipes.put(recipeCategoryUid, recipe);
        this.recipeCategoriesVisibleCache.clear();
    }
    
    @Override
    public void unhideRecipe(final IRecipeWrapper recipe, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipe, "recipe");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        this.hiddenRecipes.remove(recipeCategoryUid, recipe);
        this.recipeCategoriesVisibleCache.clear();
    }
    
    @Override
    public void hideRecipeCategory(final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        final IRecipeCategory recipeCategory = (IRecipeCategory)this.recipeCategoriesMap.get((Object)recipeCategoryUid);
        if (recipeCategory == null) {
            throw new IllegalArgumentException("Unknown recipe category: " + recipeCategoryUid);
        }
        this.hiddenRecipeCategoryUids.add(recipeCategoryUid);
        this.recipeCategoriesVisibleCache.remove(recipeCategory);
    }
    
    @Override
    public void unhideRecipeCategory(final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        ErrorUtil.assertMainThread();
        if (!this.recipeCategoriesMap.containsKey((Object)recipeCategoryUid)) {
            throw new IllegalArgumentException("Unknown recipe category: " + recipeCategoryUid);
        }
        this.hiddenRecipeCategoryUids.remove(recipeCategoryUid);
        this.recipeCategoriesVisibleCache.clear();
    }
    
    @Deprecated
    @Override
    public void hideRecipe(final IRecipeWrapper recipe) {
        this.hideRecipe(recipe, "minecraft.crafting");
    }
    
    @Deprecated
    @Override
    public void unhideRecipe(final IRecipeWrapper recipe) {
        this.unhideRecipe(recipe, "minecraft.crafting");
    }
}
