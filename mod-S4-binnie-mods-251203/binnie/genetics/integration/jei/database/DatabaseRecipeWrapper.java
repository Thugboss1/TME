// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.database;

import java.util.Collections;
import java.util.Arrays;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mezz.jei.api.gui.IDrawable;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import java.util.List;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DatabaseRecipeWrapper implements IRecipeWrapper
{
    private final ItemStack input;
    private final List<ItemStack> outputs;
    private final IDrawableAnimated arrowAnimated;
    
    public DatabaseRecipeWrapper(final ItemStack input, final List<ItemStack> outputs) {
        this.input = input;
        this.outputs = outputs;
        this.arrowAnimated = GeneticsJeiPlugin.drawables.createArrowAnimated(20);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 60, 4);
        this.arrowAnimated.draw(minecraft, 60, 4);
        final String instructions = "Open the database and pick up an empty serum. Click the serum on a Sequenced gene to apply.";
        minecraft.field_71466_p.func_78279_b(instructions, 0, 40, recipeWidth, Color.gray.getRGB());
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)Arrays.asList(this.input, new ItemStack((Item)ModuleCore.database)));
        ingredients.setOutputLists((Class)ItemStack.class, (List)Collections.singletonList(this.outputs));
    }
}
