// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.alchemyTable;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredientGroup;
import net.minecraft.item.ItemStack;
import java.util.List;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.util.Constants;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import mezz.jei.api.gui.ICraftingGridHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class AlchemyTableRecipeCategory implements IRecipeCategory<AlchemyTableRecipeJEI>
{
    private static final int OUTPUT_SLOT = 0;
    private static final int ORB_SLOT = 1;
    private static final int INPUT_SLOT = 2;
    @Nonnull
    private final IDrawable background;
    @Nonnull
    private final ICraftingGridHelper craftingGridHelper;
    
    public AlchemyTableRecipeCategory() {
        this.background = (IDrawable)BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createDrawable(new ResourceLocation(Constants.Mod.DOMAIN + "gui/jei/alchemyTable.png"), 0, 0, 118, 40);
        this.craftingGridHelper = BloodMagicJEIPlugin.jeiHelper.getGuiHelper().createCraftingGridHelper(2, 0);
    }
    
    @Nonnull
    public String getUid() {
        return "bloodmagic:salchemyTable";
    }
    
    @Nonnull
    public String getTitle() {
        return TextHelper.localize("jei.bloodmagic.recipe.alchemyTable", new Object[0]);
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final AlchemyTableRecipeJEI recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, false, 91, 13);
        guiItemStacks.init(1, true, 60, 0);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 2 + x + y * 3;
                guiItemStacks.init(index, true, x * 18, y * 18 - 18);
            }
        }
        guiItemStacks.set(1, (List)OrbRegistry.getOrbsDownToTier(recipeWrapper.getTier()));
        guiItemStacks.set(0, (List)ingredients.getOutputs((Class)ItemStack.class).get(0));
        this.craftingGridHelper.setInputs((IGuiIngredientGroup)guiItemStacks, ingredients.getInputs((Class)ItemStack.class), 3, 2);
    }
    
    public String getModName() {
        return "Blood Magic: Alchemical Wizardry";
    }
}
