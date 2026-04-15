// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import net.minecraft.item.ItemStack;
import appeng.items.parts.ItemFacade;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

class FacadeRegistryPlugin implements IRecipeRegistryPlugin
{
    private final ItemFacade itemFacade;
    private final ItemStack cableAnchor;
    
    FacadeRegistryPlugin(final ItemFacade itemFacade, final ItemStack cableAnchor) {
        this.itemFacade = itemFacade;
        this.cableAnchor = cableAnchor;
    }
    
    public <V> List<String> getRecipeCategoryUids(final IFocus<V> focus) {
        if (focus.getMode() == IFocus.Mode.OUTPUT && focus.getValue() instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)focus.getValue();
            if (itemStack.func_77973_b() instanceof ItemFacade) {
                return Collections.singletonList("minecraft.crafting");
            }
        }
        else if (focus.getMode() == IFocus.Mode.INPUT && focus.getValue() instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)focus.getValue();
            if (!this.itemFacade.createFacadeForItem(itemStack, true).func_190926_b()) {
                return Collections.singletonList("minecraft.crafting");
            }
        }
        return Collections.emptyList();
    }
    
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final IFocus<V> focus) {
        if (!"minecraft.crafting".equals(recipeCategory.getUid())) {
            return Collections.emptyList();
        }
        if (focus.getMode() == IFocus.Mode.OUTPUT && focus.getValue() instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)focus.getValue();
            if (itemStack.func_77973_b() instanceof ItemFacade) {
                final ItemFacade facadeItem = (ItemFacade)itemStack.func_77973_b();
                final ItemStack textureItem = facadeItem.getTextureItem(itemStack);
                return Collections.singletonList((T)new FacadeRecipeWrapper(textureItem, this.cableAnchor, itemStack));
            }
        }
        else if (focus.getMode() == IFocus.Mode.INPUT && focus.getValue() instanceof ItemStack) {
            final ItemStack itemStack = (ItemStack)focus.getValue();
            final ItemStack facade = this.itemFacade.createFacadeForItem(itemStack, false);
            if (!facade.func_190926_b()) {
                return Collections.singletonList((T)new FacadeRecipeWrapper(itemStack, this.cableAnchor, facade));
            }
        }
        return Collections.emptyList();
    }
    
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        return Collections.emptyList();
    }
}
