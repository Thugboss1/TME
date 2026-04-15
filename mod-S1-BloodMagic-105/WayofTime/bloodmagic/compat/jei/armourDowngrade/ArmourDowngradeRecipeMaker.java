// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.armourDowngrade;

import javax.annotation.Nonnull;
import java.util.Iterator;
import WayofTime.bloodmagic.recipe.LivingArmourDowngradeRecipe;
import java.util.ArrayList;
import WayofTime.bloodmagic.core.registry.LivingArmourDowngradeRecipeRegistry;
import java.util.List;

public class ArmourDowngradeRecipeMaker
{
    @Nonnull
    public static List<ArmourDowngradeRecipeJEI> getRecipes() {
        final List<LivingArmourDowngradeRecipe> recipeList = LivingArmourDowngradeRecipeRegistry.getRecipeList();
        final ArrayList<ArmourDowngradeRecipeJEI> recipes = new ArrayList<ArmourDowngradeRecipeJEI>();
        for (final LivingArmourDowngradeRecipe recipe : recipeList) {
            recipes.add(new ArmourDowngradeRecipeJEI(recipe));
        }
        return recipes;
    }
}
