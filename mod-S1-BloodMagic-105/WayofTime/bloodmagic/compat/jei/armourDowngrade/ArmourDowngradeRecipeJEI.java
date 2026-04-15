// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.armourDowngrade;

import WayofTime.bloodmagic.util.helper.ItemHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import mezz.jei.api.ingredients.IIngredients;
import WayofTime.bloodmagic.recipe.LivingArmourDowngradeRecipe;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class ArmourDowngradeRecipeJEI extends BlankRecipeWrapper
{
    private LivingArmourDowngradeRecipe recipe;
    
    public ArmourDowngradeRecipeJEI(final LivingArmourDowngradeRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> expanded = BloodMagicJEIPlugin.jeiHelper.getStackHelper().expandRecipeItemStackInputs((List)this.recipe.getInput());
        expanded.add(Lists.newArrayList((Object[])new ItemStack[] { this.recipe.getKey() }));
        ingredients.setInputLists((Class)ItemStack.class, (List)expanded);
        final ItemStack upgradeStack = new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
        ItemHelper.LivingUpgrades.setUpgrade(upgradeStack, this.recipe.getRecipeOutput());
        ingredients.setOutput((Class)ItemStack.class, (Object)upgradeStack);
    }
    
    public LivingArmourDowngradeRecipe getRecipe() {
        return this.recipe;
    }
}
