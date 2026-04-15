// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import mezz.jei.api.IModRegistry;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class IERecipeCategory<T, W extends IRecipeWrapper> implements IRecipeCategory<W>, IRecipeWrapperFactory<T>
{
    public String uniqueName;
    public String localizedName;
    private final IDrawable background;
    private final Class<T> recipeClass;
    private final ItemStack[] displayStacks;
    
    public IERecipeCategory(final String uniqueName, final String localKey, final IDrawable background, final Class<T> recipeClass, final ItemStack... displayStacks) {
        this.uniqueName = uniqueName;
        this.localizedName = I18n.func_135052_a(localKey, new Object[0]);
        this.background = background;
        this.recipeClass = recipeClass;
        this.displayStacks = displayStacks;
    }
    
    public void addCatalysts(final IModRegistry registry) {
        for (final ItemStack stack : this.displayStacks) {
            registry.addRecipeCategoryCraftingItem(stack, new String[] { this.getUid() });
        }
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public String getUid() {
        return "ie." + this.uniqueName;
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
    
    public Class<T> getRecipeClass() {
        return this.recipeClass;
    }
    
    public String getRecipeCategoryUid() {
        return "ie." + this.uniqueName;
    }
    
    public boolean isRecipeValid(final T recipe) {
        return true;
    }
    
    public String getModName() {
        return "Immersive Engineering";
    }
}
