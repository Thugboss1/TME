// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.runtime;

import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IStackHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.IItemBlacklist;
import mezz.jei.util.Log;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.plugins.vanilla.VanillaRecipeFactory;
import mezz.jei.ingredients.IngredientBlacklistInternal;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.recipe.IVanillaRecipeFactory;
import mezz.jei.transfer.RecipeTransferHandlerHelper;
import mezz.jei.ingredients.ItemBlacklist;
import mezz.jei.ingredients.IngredientBlacklist;
import mezz.jei.startup.StackHelper;
import mezz.jei.gui.GuiHelper;
import mezz.jei.api.IJeiHelpers;

public class JeiHelpers implements IJeiHelpers
{
    private final GuiHelper guiHelper;
    private final StackHelper stackHelper;
    private final IngredientBlacklist ingredientBlacklist;
    private final ItemBlacklist itemBlacklist;
    private final RecipeTransferHandlerHelper recipeTransferHandlerHelper;
    private final IVanillaRecipeFactory vanillaRecipeFactory;
    
    public JeiHelpers(final GuiHelper guiHelper, final IIngredientRegistry ingredientRegistry, final IngredientBlacklistInternal ingredientBlacklistInternal, final StackHelper stackHelper) {
        this.vanillaRecipeFactory = new VanillaRecipeFactory();
        this.guiHelper = guiHelper;
        this.stackHelper = stackHelper;
        this.ingredientBlacklist = new IngredientBlacklist(ingredientRegistry, ingredientBlacklistInternal);
        this.itemBlacklist = new ItemBlacklist(this.ingredientBlacklist);
        this.recipeTransferHandlerHelper = new RecipeTransferHandlerHelper();
    }
    
    @Override
    public GuiHelper getGuiHelper() {
        return this.guiHelper;
    }
    
    @Override
    public StackHelper getStackHelper() {
        return this.stackHelper;
    }
    
    @Deprecated
    @Override
    public ItemBlacklist getItemBlacklist() {
        return this.itemBlacklist;
    }
    
    @Override
    public IngredientBlacklist getIngredientBlacklist() {
        return this.ingredientBlacklist;
    }
    
    @Override
    public RecipeTransferHandlerHelper recipeTransferHandlerHelper() {
        return this.recipeTransferHandlerHelper;
    }
    
    @Override
    public IVanillaRecipeFactory getVanillaRecipeFactory() {
        return this.vanillaRecipeFactory;
    }
    
    @Override
    public void reload() {
        Log.get().error("A mod tried to reload JEI, this is no longer supported. See the javadocs for more information", (Throwable)new RuntimeException());
    }
}
