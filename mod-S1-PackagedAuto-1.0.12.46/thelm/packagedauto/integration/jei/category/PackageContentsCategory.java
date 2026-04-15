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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.item.ItemPackage;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class PackageContentsCategory implements IRecipeCategory<PackageContentsWrapper>
{
    public static final String UID = "packagedauto:package_contents";
    private final IDrawable background;
    private final IDrawable icon;
    
    public PackageContentsCategory(final IGuiHelper guiHelper) {
        this.background = (IDrawable)guiHelper.createDrawable(PackagedAutoJEIPlugin.BACKGROUND, 144, 172, 104, 54);
        this.icon = guiHelper.createDrawableIngredient((Object)new ItemStack((Item)ItemPackage.INSTANCE));
    }
    
    public String getUid() {
        return "packagedauto:package_contents";
    }
    
    public String getTitle() {
        return I18n.func_74838_a("jei.category.packagedauto.package_contents");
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
    
    public void setRecipe(final IRecipeLayout recipeLayout, final PackageContentsWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup stacks = recipeLayout.getItemStacks();
        final List<ItemStack> inputs = recipeWrapper.pattern.getInputs();
        stacks.init(0, true, 0, 18);
        stacks.set(0, recipeWrapper.pattern.getOutput());
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                final int index = i * 3 + j;
                final int slot = 1 + index;
                stacks.init(slot, false, 50 + j * 18, i * 18);
                if (index < inputs.size()) {
                    stacks.set(slot, (ItemStack)inputs.get(index));
                }
            }
        }
    }
}
