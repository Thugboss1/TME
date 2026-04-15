// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.altar;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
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

public class AltarRecipeCategory implements IRecipeCategory<AltarRecipeJEI>
{
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    @Nonnull
    private final IDrawable background;
    
    public AltarRecipeCategory() {
        this.background = (IDrawable)BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createDrawable(new ResourceLocation(Constants.Mod.DOMAIN + "gui/jei/altar.png"), 3, 4, 155, 65);
    }
    
    @Nonnull
    public String getUid() {
        return "bloodmagic:altar";
    }
    
    @Nonnull
    public String getTitle() {
        return TextHelper.localize("jei.bloodmagic.recipe.altar", new Object[0]);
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
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final AltarRecipeJEI recipeWrapper, @Nonnull final IIngredients ingredients) {
        recipeLayout.getItemStacks().init(0, true, 31, 0);
        recipeLayout.getItemStacks().init(1, false, 125, 30);
        recipeLayout.getItemStacks().set(0, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        recipeLayout.getItemStacks().set(1, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
    }
    
    @Nonnull
    public String getModName() {
        return "Blood Magic: Alchemical Wizardry";
    }
}
