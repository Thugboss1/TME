// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import com.google.common.collect.ImmutableTable;
import mezz.jei.transfer.BasicRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.transfer.BasicRecipeTransferInfo;
import mezz.jei.util.ErrorUtil;
import net.minecraft.inventory.Container;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.startup.StackHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.collect.Table;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;

public class RecipeTransferRegistry implements IRecipeTransferRegistry
{
    private final Table<Class, String, IRecipeTransferHandler> recipeTransferHandlers;
    private final StackHelper stackHelper;
    private final IRecipeTransferHandlerHelper handlerHelper;
    
    public RecipeTransferRegistry(final StackHelper stackHelper, final IRecipeTransferHandlerHelper handlerHelper) {
        this.recipeTransferHandlers = (Table<Class, String, IRecipeTransferHandler>)Table.hashBasedTable();
        this.stackHelper = stackHelper;
        this.handlerHelper = handlerHelper;
    }
    
    @Override
    public <C extends Container> void addRecipeTransferHandler(final Class<C> containerClass, final String recipeCategoryUid, final int recipeSlotStart, final int recipeSlotCount, final int inventorySlotStart, final int inventorySlotCount) {
        ErrorUtil.checkNotNull(containerClass, "containerClass");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        final IRecipeTransferInfo<C> recipeTransferHelper = new BasicRecipeTransferInfo<C>(containerClass, recipeCategoryUid, recipeSlotStart, recipeSlotCount, inventorySlotStart, inventorySlotCount);
        this.addRecipeTransferHandler(recipeTransferHelper);
    }
    
    @Override
    public <C extends Container> void addRecipeTransferHandler(final IRecipeTransferInfo<C> recipeTransferInfo) {
        ErrorUtil.checkNotNull(recipeTransferInfo, "recipeTransferInfo");
        final IRecipeTransferHandler<C> recipeTransferHandler = new BasicRecipeTransferHandler<C>(this.stackHelper, this.handlerHelper, recipeTransferInfo);
        this.addRecipeTransferHandler(recipeTransferHandler, recipeTransferInfo.getRecipeCategoryUid());
    }
    
    @Override
    public void addRecipeTransferHandler(final IRecipeTransferHandler<?> recipeTransferHandler, final String recipeCategoryUid) {
        ErrorUtil.checkNotNull(recipeTransferHandler, "recipeTransferHandler");
        ErrorUtil.checkNotNull(recipeCategoryUid, "recipeCategoryUid");
        final Class<?> containerClass = recipeTransferHandler.getContainerClass();
        this.recipeTransferHandlers.put(containerClass, recipeCategoryUid, recipeTransferHandler);
    }
    
    @Override
    public void addUniversalRecipeTransferHandler(final IRecipeTransferHandler<?> recipeTransferHandler) {
        ErrorUtil.checkNotNull(recipeTransferHandler, "recipeTransferHandler");
        final Class<?> containerClass = recipeTransferHandler.getContainerClass();
        this.recipeTransferHandlers.put(containerClass, "universal recipe transfer handler", recipeTransferHandler);
    }
    
    public ImmutableTable<Class, String, IRecipeTransferHandler> getRecipeTransferHandlers() {
        return (ImmutableTable<Class, String, IRecipeTransferHandler>)this.recipeTransferHandlers.toImmutable();
    }
}
