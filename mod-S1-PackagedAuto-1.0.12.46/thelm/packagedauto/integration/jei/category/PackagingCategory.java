// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei.category;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.block.BlockPackager;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class PackagingCategory implements IRecipeCategory<PackagingWrapper>
{
    public static final String UID = "packagedauto:packaging";
    private final IDrawable background;
    private final IDrawable icon;
    
    public PackagingCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(PackagedAutoJEIPlugin.BACKGROUND, 108, 64, 112, 54);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack((Block)BlockPackager.INSTANCE));
    }
    
    public String getUid() {
        return "packagedauto:packaging";
    }
    
    public String getTitle() {
        return I18n.func_74838_a("jei.category.packagedauto.packaging");
    }
    
    public String getModName() {
        return "PackagedAuto";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public IDrawable getIcon() {
        return this.icon;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PackagingWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        final List<ItemStack> inputs = recipeWrapper.pattern.getInputs();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final int index = i * 3 + j;
                stacks.init(index, true, j * 18, i * 18);
                if (index < inputs.size()) {
                    stacks.set(index, (ItemStack)inputs.get(index));
                }
            }
        }
        stacks.init(9, false, 90, 18);
        stacks.set(9, recipeWrapper.pattern.getOutput());
    }
}
