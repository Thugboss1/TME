// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.compat;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import forestry.core.recipes.jei.ForestryRecipeCategory;

public class FarmingInfoRecipeCategory extends ForestryRecipeCategory<FarmingInfoRecipeWrapper>
{
    public static final String UID = "forestry.farming";
    private final IDrawable slotDrawable;
    private final IDrawable addition;
    private final IDrawable arrow;
    
    public FarmingInfoRecipeCategory(final IGuiHelper guiHelper) {
        super((IDrawable)guiHelper.createBlankDrawable(144, 90), "for.jei.farming.name");
        this.slotDrawable = (IDrawable)guiHelper.getSlotDrawable();
        final ResourceLocation resourceLocation = new ResourceLocation("forestry", "textures/gui/jei/recipes.png");
        this.addition = (IDrawable)guiHelper.createDrawable(resourceLocation, 44, 0, 15, 15);
        this.arrow = (IDrawable)guiHelper.createDrawable(resourceLocation, 59, 0, 15, 15);
    }
    
    public String getUid() {
        return "forestry.farming";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.slotDrawable.draw(minecraft, 63, 18);
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                this.slotDrawable.draw(minecraft, x * 18, 54 + y * 18);
            }
        }
        this.addition.draw(minecraft, 37, 64);
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                this.slotDrawable.draw(minecraft, 54 + x * 18, 54 + y * 18);
            }
        }
        this.arrow.draw(minecraft, 91, 64);
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                this.slotDrawable.draw(minecraft, 108 + x * 18, 54 + y * 18);
            }
        }
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final FarmingInfoRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        final List<List<ItemStack>> inputs = ingredients.getInputs(VanillaTypes.ITEM);
        final List<List<ItemStack>> outputs = ingredients.getOutputs(VanillaTypes.ITEM);
        guiItemStacks.init(0, true, 63, 18);
        guiItemStacks.set(0, (List)inputs.get(0));
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                final int index = 1 + x + y * 2;
                guiItemStacks.init(index, true, x * 18, 54 + y * 18);
                if (inputs.size() > index) {
                    final List<ItemStack> stack = inputs.get(index);
                    guiItemStacks.set(index, (List)stack);
                }
            }
        }
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                final int index = 5 + x + y * 2;
                guiItemStacks.init(index, true, 54 + x * 18, 54 + y * 18);
                if (inputs.size() > index) {
                    final List<ItemStack> stack = inputs.get(index);
                    guiItemStacks.set(index, (List)stack);
                }
            }
        }
        for (int x = 0; x < 2; ++x) {
            for (int y = 0; y < 2; ++y) {
                final int index = 9 + x + y * 2;
                guiItemStacks.init(index, false, 108 + x * 18, 54 + y * 18);
                if (outputs.size() > x + y * 2) {
                    final List<ItemStack> stack = outputs.get(x + y * 2);
                    guiItemStacks.set(index, (List)stack);
                }
            }
        }
    }
}
