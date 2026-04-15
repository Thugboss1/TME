// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.armourDowngrade;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import mezz.jei.api.recipe.IRecipeHandler;

public class ArmourDowngradeRecipeHandler implements IRecipeHandler<ArmourDowngradeRecipeJEI>
{
    @Nonnull
    public Class<ArmourDowngradeRecipeJEI> getRecipeClass() {
        return ArmourDowngradeRecipeJEI.class;
    }
    
    @Nonnull
    public String getRecipeCategoryUid(final ArmourDowngradeRecipeJEI recipe) {
        return "bloodmagic:armourDowngrade";
    }
    
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final ArmourDowngradeRecipeJEI recipe) {
        return (IRecipeWrapper)recipe;
    }
    
    public boolean isRecipeValid(@Nonnull final ArmourDowngradeRecipeJEI recipe) {
        return true;
    }
}
