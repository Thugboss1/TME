// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.sequencer;

import java.util.List;
import java.util.Arrays;
import net.minecraft.item.Item;
import binnie.genetics.modules.ModuleCore;
import binnie.genetics.item.GeneticsItems;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.client.Minecraft;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import binnie.genetics.machine.sequencer.SequencerLogic;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class SequencerRecipeWrapper implements IRecipeWrapper
{
    private final ItemStack input;
    private final IDrawableAnimated arrowAnimated;
    
    public SequencerRecipeWrapper(final ItemStack input) {
        this.input = input;
        final int time = (int)(100.0f * SequencerLogic.getSequenceStrength(input));
        this.arrowAnimated = GeneticsJeiPlugin.drawables.createArrowAnimated(time);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 28, 4);
        this.arrowAnimated.draw(minecraft, 28, 4);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)Arrays.asList(this.input, GeneticsItems.FluorescentDye.get(1), new ItemStack((Item)ModuleCore.database)));
        ingredients.setOutput((Class)ItemStack.class, (Object)GeneticsItems.EmptySequencer.get(1));
    }
}
