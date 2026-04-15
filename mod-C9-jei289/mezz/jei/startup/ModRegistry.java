// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import com.google.common.collect.ImmutableList;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import com.google.common.collect.ImmutableTable;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.plugins.vanilla.anvil.AnvilRecipeWrapper;
import mezz.jei.api.IGuiHelper;
import mezz.jei.plugins.jei.info.IngredientInfoRecipe;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import java.util.Iterator;
import mezz.jei.util.Log;
import java.util.Collection;
import java.util.Collections;
import com.google.common.base.Preconditions;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import mezz.jei.runtime.JeiHelpers;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import mezz.jei.gui.recipes.RecipeClickableArea;
import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.recipes.RecipeTransferRegistry;
import mezz.jei.api.gui.IGhostIngredientHandler;
import mezz.jei.api.gui.IGuiScreenHandler;
import java.util.Map;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.collect.SetMultiMap;
import mezz.jei.collect.ListMultiMap;
import mezz.jei.api.recipe.IRecipeHandler;
import java.util.Set;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.IModRegistry;

public class ModRegistry implements IModRegistry, IRecipeCategoryRegistration
{
    private final IJeiHelpers jeiHelpers;
    private final IIngredientRegistry ingredientRegistry;
    private final List<IRecipeCategory> recipeCategories;
    private final Set<String> recipeCategoryUids;
    @Deprecated
    private final List<IRecipeHandler> unsortedRecipeHandlers;
    private final ListMultiMap<String, IRecipeHandler> recipeHandlers;
    private final SetMultiMap<String, Class> recipeHandlerClasses;
    private final List<IAdvancedGuiHandler<?>> advancedGuiHandlers;
    private final List<IGlobalGuiHandler> globalGuiHandlers;
    private final Map<Class, IGuiScreenHandler> guiScreenHandlers;
    private final Map<Class, IGhostIngredientHandler> ghostIngredientHandlers;
    @Deprecated
    private final List<Object> unsortedRecipes;
    private final ListMultiMap<String, Object> recipes;
    private final RecipeTransferRegistry recipeTransferRegistry;
    private final ListMultiMap<Class<? extends GuiContainer>, RecipeClickableArea> recipeClickableAreas;
    private final ListMultiMap<String, Object> recipeCatalysts;
    private final List<IRecipeRegistryPlugin> recipeRegistryPlugins;
    private static final List<Class<? extends GuiScreen>> ghostIngredientGuiBlacklist;
    
    public ModRegistry(final JeiHelpers jeiHelpers, final IIngredientRegistry ingredientRegistry) {
        this.recipeCategories = new ArrayList<IRecipeCategory>();
        this.recipeCategoryUids = new HashSet<String>();
        this.unsortedRecipeHandlers = new ArrayList<IRecipeHandler>();
        this.recipeHandlers = new ListMultiMap<String, IRecipeHandler>();
        this.recipeHandlerClasses = new SetMultiMap<String, Class>();
        this.advancedGuiHandlers = new ArrayList<IAdvancedGuiHandler<?>>();
        this.globalGuiHandlers = new ArrayList<IGlobalGuiHandler>();
        this.guiScreenHandlers = new HashMap<Class, IGuiScreenHandler>();
        this.ghostIngredientHandlers = new HashMap<Class, IGhostIngredientHandler>();
        this.unsortedRecipes = new ArrayList<Object>();
        this.recipes = new ListMultiMap<String, Object>();
        this.recipeClickableAreas = new ListMultiMap<Class<? extends GuiContainer>, RecipeClickableArea>();
        this.recipeCatalysts = new ListMultiMap<String, Object>();
        this.recipeRegistryPlugins = new ArrayList<IRecipeRegistryPlugin>();
        this.jeiHelpers = jeiHelpers;
        this.ingredientRegistry = ingredientRegistry;
        this.recipeTransferRegistry = new RecipeTransferRegistry(jeiHelpers.getStackHelper(), jeiHelpers.recipeTransferHandlerHelper());
    }
    
    @Override
    public IJeiHelpers getJeiHelpers() {
        return this.jeiHelpers;
    }
    
    @Override
    public IIngredientRegistry getIngredientRegistry() {
        return this.ingredientRegistry;
    }
    
    @Deprecated
    @Override
    public void addRecipeCategories(final IRecipeCategory... recipeCategories) {
        ErrorUtil.checkNotEmpty(recipeCategories, "recipeCategories");
        for (final IRecipeCategory recipeCategory : recipeCategories) {
            final String uid = recipeCategory.getUid();
            Preconditions.checkNotNull((Object)uid, "Recipe category UID cannot be null %s", (Object)recipeCategory);
            if (!this.recipeCategoryUids.add(uid)) {
                throw new IllegalArgumentException("A RecipeCategory with UID \"" + uid + "\" has already been registered.");
            }
        }
        Collections.addAll(this.recipeCategories, (IRecipeCategory[])recipeCategories);
    }
    
    @Deprecated
    @Override
    public void addRecipeHandlers(final IRecipeHandler... recipeHandlers) {
        ErrorUtil.checkNotEmpty(recipeHandlers, "recipeHandlers");
        for (final IRecipeHandler recipeHandler : recipeHandlers) {
            final Class recipeClass = recipeHandler.getRecipeClass();
            Preconditions.checkNotNull((Object)recipeClass);
            Preconditions.checkArgument(!recipeClass.equals(Object.class), (Object)"Recipe handlers must handle a specific class, not Object.class");
            this.unsortedRecipeHandlers.add(recipeHandler);
        }
    }
    
    @Deprecated
    @Override
    public void addRecipes(final Collection recipes) {
        ErrorUtil.checkNotNull(recipes, "recipes");
        this.unsortedRecipes.addAll(recipes);
    }
    
    @Override
    public void addRecipes(final Collection<?> recipes, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipes, "recipes");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        if (!this.recipeCategoryUids.contains(recipeCategoryUid)) {
            Log.get().warn("No recipe category has been registered for recipeCategoryUid {}", (Object)recipeCategoryUid);
        }
        for (final Object recipe : recipes) {
            ErrorUtil.checkNotNull(recipe, "recipe");
            this.recipes.put(recipeCategoryUid, recipe);
        }
    }
    
    @Override
    public <T> void handleRecipes(final Class<T> recipeClass, final IRecipeWrapperFactory<T> recipeWrapperFactory, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeClass, "recipeClass");
        Preconditions.checkArgument(!recipeClass.equals(Object.class), (Object)"Recipe handlers must handle a specific class, not Object.class");
        ErrorUtil.checkNotNull(recipeWrapperFactory, "recipeWrapperFactory");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        final IRecipeHandler<T> recipeHandler = new IRecipeHandler<T>() {
            @Override
            public Class<T> getRecipeClass() {
                return recipeClass;
            }
            
            @Override
            public String getRecipeCategoryUid(final T recipe) {
                return recipeCategoryUid;
            }
            
            @Override
            public IRecipeWrapper getRecipeWrapper(final T recipe) {
                return recipeWrapperFactory.getRecipeWrapper(recipe);
            }
            
            @Override
            public boolean isRecipeValid(final T recipe) {
                return true;
            }
        };
        if (this.recipeHandlerClasses.contains(recipeCategoryUid, recipeClass)) {
            Log.get().error("A Recipe Handler has already been registered for '{}': {}", (Object)recipeCategoryUid, (Object)recipeClass.getName());
        }
        else {
            this.recipeHandlerClasses.put(recipeCategoryUid, recipeClass);
            this.recipeHandlers.put(recipeCategoryUid, recipeHandler);
        }
    }
    
    @Override
    public void addRecipeClickArea(final Class<? extends GuiContainer> guiContainerClass, final int xPos, final int yPos, final int width, final int height, final String... recipeCategoryUids) {
        ErrorUtil.checkNotNull(guiContainerClass, "guiContainerClass");
        ErrorUtil.checkNotEmpty(recipeCategoryUids, "recipeCategoryUids");
        final RecipeClickableArea recipeClickableArea = new RecipeClickableArea(yPos, yPos + height, xPos, xPos + width, recipeCategoryUids);
        this.recipeClickableAreas.put(guiContainerClass, recipeClickableArea);
    }
    
    @Override
    public void addRecipeCatalyst(final Object catalystIngredient, final String... recipeCategoryUids) {
        ErrorUtil.checkIsValidIngredient(catalystIngredient, "catalystIngredient");
        ErrorUtil.checkNotEmpty(recipeCategoryUids, "recipeCategoryUids");
        for (final String recipeCategoryUid : recipeCategoryUids) {
            ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
            this.recipeCatalysts.put(recipeCategoryUid, catalystIngredient);
        }
    }
    
    @Deprecated
    @Override
    public void addRecipeCategoryCraftingItem(final ItemStack craftingItem, final String... recipeCategoryUids) {
        this.addRecipeCatalyst(craftingItem, recipeCategoryUids);
    }
    
    @Override
    public void addAdvancedGuiHandlers(final IAdvancedGuiHandler<?>... advancedGuiHandlers) {
        ErrorUtil.checkNotEmpty(advancedGuiHandlers, "advancedGuiHandlers");
        Collections.addAll(this.advancedGuiHandlers, advancedGuiHandlers);
    }
    
    @Override
    public void addGlobalGuiHandlers(final IGlobalGuiHandler... globalGuiHandlers) {
        ErrorUtil.checkNotEmpty(globalGuiHandlers, "globalGuiHandlers");
        Collections.addAll(this.globalGuiHandlers, globalGuiHandlers);
    }
    
    @Override
    public <T extends GuiScreen> void addGuiScreenHandler(final Class<T> guiClass, final IGuiScreenHandler<T> handler) {
        ErrorUtil.checkNotNull(guiClass, "guiClass");
        Preconditions.checkArgument(GuiScreen.class.isAssignableFrom(guiClass), (Object)"guiClass must inherit from GuiScreen");
        Preconditions.checkArgument(!GuiScreen.class.equals(guiClass), (Object)"you cannot add a handler for GuiScreen, only a subclass.");
        ErrorUtil.checkNotNull(handler, "guiScreenHandler");
        this.guiScreenHandlers.put(guiClass, handler);
    }
    
    @Override
    public <T extends GuiScreen> void addGhostIngredientHandler(final Class<T> guiClass, final IGhostIngredientHandler<T> handler) {
        ErrorUtil.checkNotNull(guiClass, "guiClass");
        Preconditions.checkArgument(GuiScreen.class.isAssignableFrom(guiClass), (Object)"guiClass must inherit from GuiScreen");
        Preconditions.checkArgument(!ModRegistry.ghostIngredientGuiBlacklist.contains(guiClass), "you cannot add a ghost ingredient handler for the following Guis, it would interfere with using JEI: %s", (Object)ModRegistry.ghostIngredientGuiBlacklist);
        ErrorUtil.checkNotNull(handler, "handler");
        this.ghostIngredientHandlers.put(guiClass, handler);
    }
    
    @Deprecated
    @Override
    public void addDescription(final List<ItemStack> itemStacks, final String... descriptionKeys) {
        this.addIngredientInfo(itemStacks, VanillaTypes.ITEM, descriptionKeys);
    }
    
    @Deprecated
    @Override
    public void addDescription(final ItemStack itemStack, final String... descriptionKeys) {
        this.addIngredientInfo(itemStack, VanillaTypes.ITEM, descriptionKeys);
    }
    
    @Override
    public <T> void addIngredientInfo(final T ingredient, final IIngredientType<T> ingredientType, final String... descriptionKeys) {
        ErrorUtil.checkIsValidIngredient(ingredient, "ingredient");
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        ErrorUtil.checkNotEmpty(descriptionKeys, "descriptionKeys");
        this.addIngredientInfo((List<T>)Collections.singletonList((T)ingredient), ingredientType, descriptionKeys);
    }
    
    @Deprecated
    @Override
    public <T> void addIngredientInfo(final T ingredient, final Class<? extends T> ingredientClass, final String... descriptionKeys) {
        final IIngredientType<T> ingredientType = this.ingredientRegistry.getIngredientType(ingredientClass);
        this.addIngredientInfo(ingredient, ingredientType, descriptionKeys);
    }
    
    @Override
    public <T> void addIngredientInfo(final List<T> ingredients, final IIngredientType<T> ingredientType, final String... descriptionKeys) {
        ErrorUtil.checkNotEmpty(ingredients, "ingredients");
        for (final Object ingredient : ingredients) {
            ErrorUtil.checkIsValidIngredient(ingredient, "ingredient");
        }
        ErrorUtil.checkNotEmpty(descriptionKeys, "descriptionKeys");
        final IGuiHelper guiHelper = this.jeiHelpers.getGuiHelper();
        final List<IngredientInfoRecipe<T>> recipes = IngredientInfoRecipe.create(guiHelper, ingredients, ingredientType, descriptionKeys);
        this.addRecipes(recipes, "jei.information");
    }
    
    @Deprecated
    @Override
    public <T> void addIngredientInfo(final List<T> ingredients, final Class<? extends T> ingredientClass, final String... descriptionKeys) {
        final IIngredientType<T> ingredientType = this.ingredientRegistry.getIngredientType(ingredientClass);
        this.addIngredientInfo(ingredients, ingredientType, descriptionKeys);
    }
    
    @Deprecated
    @Override
    public void addAnvilRecipe(final ItemStack leftInput, final List<ItemStack> rightInputs, final List<ItemStack> outputs) {
        ErrorUtil.checkNotEmpty(leftInput, "leftInput");
        ErrorUtil.checkNotEmpty(rightInputs, "rightInputs");
        ErrorUtil.checkNotEmpty(outputs, "outputs");
        Preconditions.checkArgument(rightInputs.size() == outputs.size(), (Object)"Input and output sizes must match.");
        final AnvilRecipeWrapper anvilRecipeWrapper = new AnvilRecipeWrapper(Collections.singletonList(leftInput), rightInputs, outputs);
        this.addRecipes(Collections.singletonList(anvilRecipeWrapper), "minecraft.anvil");
    }
    
    @Override
    public IRecipeTransferRegistry getRecipeTransferRegistry() {
        return this.recipeTransferRegistry;
    }
    
    @Override
    public void addRecipeRegistryPlugin(final IRecipeRegistryPlugin recipeRegistryPlugin) {
        ErrorUtil.checkNotNull(recipeRegistryPlugin, "recipeRegistryPlugin");
        Log.get().info("Added recipe registry plugin: {}", (Object)recipeRegistryPlugin.getClass());
        this.recipeRegistryPlugins.add(recipeRegistryPlugin);
    }
    
    public List<IAdvancedGuiHandler<?>> getAdvancedGuiHandlers() {
        return this.advancedGuiHandlers;
    }
    
    public List<IGlobalGuiHandler> getGlobalGuiHandlers() {
        return this.globalGuiHandlers;
    }
    
    public Map<Class, IGuiScreenHandler> getGuiScreenHandlers() {
        return this.guiScreenHandlers;
    }
    
    public Map<Class, IGhostIngredientHandler> getGhostIngredientHandlers() {
        return this.ghostIngredientHandlers;
    }
    
    public RecipeRegistry createRecipeRegistry(final IngredientRegistry ingredientRegistry) {
        final ImmutableTable<Class, String, IRecipeTransferHandler> recipeTransferHandlers = this.recipeTransferRegistry.getRecipeTransferHandlers();
        return new RecipeRegistry(this.recipeCategories, this.unsortedRecipeHandlers, this.recipeHandlers, recipeTransferHandlers, this.unsortedRecipes, this.recipes, this.recipeClickableAreas, this.recipeCatalysts, ingredientRegistry, this.recipeRegistryPlugins);
    }
    
    static {
        ghostIngredientGuiBlacklist = (List)ImmutableList.of((Object)GuiScreen.class, (Object)GuiInventory.class, (Object)GuiContainerCreative.class);
    }
}
