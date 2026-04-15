// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.binding;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import mezz.jei.api.recipe.IRecipeHandler;

public class BindingRecipeHandler implements IRecipeHandler<BindingRecipeJEI>
{
    @Nonnull
    public Class<BindingRecipeJEI> getRecipeClass() {
        return BindingRecipeJEI.class;
    }
    
    public String getRecipeCategoryUid(@Nonnull final BindingRecipeJEI recipe) {
        return "bloodmagic:binding";
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final BindingRecipeJEI recipe) {
        return (IRecipeWrapper)recipe;
    }
    
    public boolean isRecipeValid(@Nonnull final BindingRecipeJEI recipe) {
        return true;
    }
}
