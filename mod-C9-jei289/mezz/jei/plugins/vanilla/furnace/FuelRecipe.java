// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.config.Constants;
import java.text.NumberFormat;
import mezz.jei.util.Translator;
import java.util.Collections;
import java.util.ArrayList;
import com.google.common.base.Preconditions;
import java.util.Collection;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class FuelRecipe implements IRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final String smeltCountString;
    private final IDrawableAnimated flame;
    
    public FuelRecipe(final IGuiHelper guiHelper, final Collection<ItemStack> input, final int burnTime) {
        Preconditions.checkArgument(burnTime > 0, (Object)"burn time must be greater than 0");
        final List<ItemStack> inputList = new ArrayList<ItemStack>(input);
        this.inputs = Collections.singletonList(inputList);
        if (burnTime == 200) {
            this.smeltCountString = Translator.translateToLocal("gui.jei.category.fuel.smeltCount.single");
        }
        else {
            final NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            final String smeltCount = numberInstance.format(burnTime / 200.0f);
            this.smeltCountString = Translator.translateToLocalFormatted("gui.jei.category.fuel.smeltCount", smeltCount);
        }
        this.flame = guiHelper.drawableBuilder(Constants.RECIPE_GUI_VANILLA, 82, 114, 14, 14).buildAnimated(burnTime, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, this.inputs);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.flame.draw(minecraft, 1, 0);
        minecraft.field_71466_p.func_78276_b(this.smeltCountString, 24, 13, Color.gray.getRGB());
    }
}
