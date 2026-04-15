// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.Iterator;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import appeng.api.AEApi;
import appeng.api.features.IInscriberRegistry;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

class InscriberRegistryPlugin implements IRecipeRegistryPlugin
{
    private final IInscriberRegistry inscriber;
    
    InscriberRegistryPlugin() {
        this.inscriber = AEApi.instance().registries().inscriber();
    }
    
    public <V> List<String> getRecipeCategoryUids(final IFocus<V> focus) {
        if (!(focus.getValue() instanceof ItemStack)) {
            return Collections.emptyList();
        }
        if (focus.getMode() == IFocus.Mode.INPUT) {
            final ItemStack input = (ItemStack)focus.getValue();
            for (ItemStack itemStack : this.inscriber.getInputs()) {}
        }
        return Collections.emptyList();
    }
    
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final IFocus<V> focus) {
        return null;
    }
    
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        return null;
    }
}
