// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.gui.IGuiIngredientGroup;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import de.teamlapen.lib.lib.util.UtilLib;
import mezz.jei.api.IGuiHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.ICraftingGridHelper;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class HunterWeaponRecipeCategory extends BlankRecipeCategory
{
    private final String localizedName;
    private final IDrawable background;
    private final ResourceLocation location;
    @Nonnull
    private final ICraftingGridHelper craftingGridHelper;
    
    public HunterWeaponRecipeCategory(final IGuiHelper guiHelper) {
        this.location = new ResourceLocation("vampirism", "textures/gui/weapon_table_clean.png");
        this.localizedName = UtilLib.translate("gui.vampirism.hunter_weapon_table");
        this.background = (IDrawable)guiHelper.createDrawable(this.location, 32, 14, 134, 77, 0, 30, 0, 0);
        this.craftingGridHelper = guiHelper.createCraftingGridHelper(1, 0);
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public String getModName() {
        return "Vampirism";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public String getUid() {
        return "vampirism.hunter_weapon";
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final int craftOutputSlot = 0;
        final IGuiItemStackGroup guiItemStackGroup = recipeLayout.getItemStacks();
        guiItemStackGroup.init(craftOutputSlot, false, 111, 31);
        for (int y = 0; y < 4; ++y) {
            for (int x = 0; x < 4; ++x) {
                guiItemStackGroup.init(1 + x + y * 4, true, 1 + x * 19, 1 + y * 19);
            }
        }
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        final List<List<ItemStack>> outputs = ingredients.getOutputs((Class)ItemStack.class);
        if (recipeWrapper instanceof ShapedHunterWeaponRecipesWrapper) {
            final ShapedHunterWeaponRecipesWrapper wrapper = (ShapedHunterWeaponRecipesWrapper)recipeWrapper;
            this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStackGroup, (List)inputs, ((ShapedHunterWeaponRecipesWrapper)recipeWrapper).getWidth(), ((ShapedHunterWeaponRecipesWrapper)recipeWrapper).getHeight());
        }
        else if (recipeWrapper instanceof ShapelessHunterWeaponRecipeWrapper) {
            recipeLayout.setShapeless();
            this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStackGroup, (List)inputs, 4, 4);
        }
        guiItemStackGroup.set(craftOutputSlot, (List)outputs.get(0));
    }
}
