// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei.category;

import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import mezz.jei.api.gui.IGuiItemStackGroup;
import thelm.packagedauto.api.IPackagePattern;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.block.BlockUnpackager;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class PackageProcessingCategory implements IRecipeCategory<PackageProcessingWrapper>
{
    public static final String UID = "packagedauto:package_processing";
    private final IDrawable background;
    private final IDrawable icon;
    
    public PackageProcessingCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(PackagedAutoJEIPlugin.BACKGROUND, 108, 0, 140, 64);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack((Block)BlockUnpackager.INSTANCE));
    }
    
    public String getUid() {
        return "packagedauto:package_processing";
    }
    
    public String getTitle() {
        return I18n.func_74838_a("jei.category.packagedauto.package_processing");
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
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PackageProcessingWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        final List<IPackagePattern> patterns = recipeWrapper.recipe.getPatterns();
        final List<ItemStack> outputs = recipeWrapper.recipe.getOutputs();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final int index = i * 3 + j;
                stacks.init(index, true, j * 18, 10 + i * 18);
                if (index < patterns.size()) {
                    stacks.set(index, patterns.get(index).getOutput());
                }
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final int index = i * 3 + j;
                final int slot = 9 + index;
                stacks.init(slot, false, 86 + j * 18, 10 + i * 18);
                if (index < outputs.size()) {
                    stacks.set(slot, (ItemStack)outputs.get(index));
                }
            }
        }
    }
}
