// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.alchemyArray;

import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.util.Constants;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class AlchemyArrayCraftingCategory implements IRecipeCategory
{
    private static final int INPUT_SLOT = 0;
    private static final int CATALYST_SLOT = 1;
    private static final int OUTPUT_SLOT = 2;
    @Nonnull
    private final IDrawable background;
    @Nonnull
    private final String localizedName;
    
    public AlchemyArrayCraftingCategory() {
        this.background = (IDrawable)BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createDrawable(new ResourceLocation(Constants.Mod.DOMAIN + "gui/jei/binding.png"), 0, 0, 100, 30);
        this.localizedName = TextHelper.localize("jei.bloodmagic.recipe.alchemyArrayCrafting", new Object[0]);
    }
    
    @Nonnull
    public String getUid() {
        return "bloodmagic:alchemyArray";
    }
    
    @Nonnull
    public String getTitle() {
        return this.localizedName;
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(final Minecraft minecraft) {
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 0, 5);
        recipeLayout.getItemStacks().init(1, true, 29, 3);
        recipeLayout.getItemStacks().init(2, false, 73, 5);
        if (recipeWrapper instanceof AlchemyArrayCraftingRecipeJEI) {
            recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
            recipeLayout.getItemStacks().set(1, (List)ingredients.getInputs((Class)ItemStack.class).get(1));
            recipeLayout.getItemStacks().set(2, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
        }
    }
    
    public String getModName() {
        return "Blood Magic: Alchemical Wizardry";
    }
}
