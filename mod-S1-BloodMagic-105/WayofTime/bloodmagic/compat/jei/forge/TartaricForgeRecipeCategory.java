// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.forge;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredientGroup;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.util.Constants;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import mezz.jei.api.gui.ICraftingGridHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class TartaricForgeRecipeCategory implements IRecipeCategory<TartaricForgeRecipeJEI>
{
    private static final int OUTPUT_SLOT = 0;
    private static final int GEM_SLOT = 1;
    private static final int INPUT_SLOT = 2;
    @Nonnull
    private final IDrawable background;
    @Nonnull
    private final ICraftingGridHelper craftingGridHelper;
    
    public TartaricForgeRecipeCategory() {
        this.background = (IDrawable)BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createDrawable(new ResourceLocation(Constants.Mod.DOMAIN + "gui/jei/soulForge.png"), 0, 0, 100, 40);
        this.craftingGridHelper = BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createCraftingGridHelper(2, 0);
    }
    
    @Nonnull
    public String getUid() {
        return "bloodmagic:soulForge";
    }
    
    @Nonnull
    public String getTitle() {
        return TextHelper.localize("jei.bloodmagic.recipe.soulForge", new Object[0]);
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
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final TartaricForgeRecipeJEI recipeWrapper, @Nonnull final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, false, 73, 13);
        guiItemStacks.init(1, true, 42, 0);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 2 + x + y * 3;
                guiItemStacks.init(index, true, x * 18, y * 18);
            }
        }
        final List<List<ItemStack>> inputs = ingredients.getInputs((Class)ItemStack.class);
        guiItemStacks.set(1, (List)ingredients.getInputs((Class)ItemStack.class).get(ingredients.getInputs((Class)ItemStack.class).size() - 1));
        inputs.remove(ingredients.getInputs((Class)ItemStack.class).size() - 1);
        guiItemStacks.set(0, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
        guiItemStacks.set(2, (List)ingredients.getInputs((Class)ItemStack.class).get(0));
        this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStacks, (List)inputs);
    }
    
    @Nonnull
    public String getModName() {
        return "Blood Magic: Alchemical Wizardry";
    }
}
