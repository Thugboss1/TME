// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import java.util.List;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.gui.IGhostIngredientHandler;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.api.gui.IGuiScreenHandler;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import java.util.Collection;
import mezz.jei.api.ingredients.IIngredientRegistry;

public interface IModRegistry
{
    IJeiHelpers getJeiHelpers();
    
    IIngredientRegistry getIngredientRegistry();
    
    void addRecipes(final Collection<?> p0, final String p1);
    
     <T> void handleRecipes(final Class<T> p0, final IRecipeWrapperFactory<T> p1, final String p2);
    
    void addRecipeClickArea(final Class<? extends GuiContainer> p0, final int p1, final int p2, final int p3, final int p4, final String... p5);
    
    void addRecipeCatalyst(final Object p0, final String... p1);
    
    void addAdvancedGuiHandlers(final IAdvancedGuiHandler<?>... p0);
    
    void addGlobalGuiHandlers(final IGlobalGuiHandler... p0);
    
     <T extends GuiScreen> void addGuiScreenHandler(final Class<T> p0, final IGuiScreenHandler<T> p1);
    
     <T extends GuiScreen> void addGhostIngredientHandler(final Class<T> p0, final IGhostIngredientHandler<T> p1);
    
     <T> void addIngredientInfo(final T p0, final IIngredientType<T> p1, final String... p2);
    
     <T> void addIngredientInfo(final List<T> p0, final IIngredientType<T> p1, final String... p2);
    
    IRecipeTransferRegistry getRecipeTransferRegistry();
    
    void addRecipeRegistryPlugin(final IRecipeRegistryPlugin p0);
    
    @Deprecated
     <T> void addIngredientInfo(final List<T> p0, final Class<? extends T> p1, final String... p2);
    
    @Deprecated
     <T> void addIngredientInfo(final T p0, final Class<? extends T> p1, final String... p2);
    
    @Deprecated
    void addRecipeCategories(final IRecipeCategory... p0);
    
    @Deprecated
    void addRecipeHandlers(final IRecipeHandler... p0);
    
    @Deprecated
    void addRecipes(final Collection p0);
    
    @Deprecated
    void addRecipeCategoryCraftingItem(final ItemStack p0, final String... p1);
    
    @Deprecated
    void addDescription(final ItemStack p0, final String... p1);
    
    @Deprecated
    void addDescription(final List<ItemStack> p0, final String... p1);
    
    @Deprecated
    void addAnvilRecipe(final ItemStack p0, final List<ItemStack> p1, final List<ItemStack> p2);
}
