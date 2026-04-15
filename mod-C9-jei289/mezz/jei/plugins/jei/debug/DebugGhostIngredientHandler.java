// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.debug;

import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import mezz.jei.util.Log;
import mezz.jei.Internal;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.gui.IGhostIngredientHandler;
import net.minecraft.client.gui.inventory.GuiContainer;

public class DebugGhostIngredientHandler<T extends GuiContainer> implements IGhostIngredientHandler<T>
{
    @Override
    public <I> List<Target<I>> getTargets(final T gui, final I ingredient, final boolean doStart) {
        final List<Target<I>> targets = new ArrayList<Target<I>>();
        targets.add(new DebugInfoTarget<I>("Got an Ingredient", new Rectangle(0, 0, 20, 20)));
        if (doStart) {
            final IIngredientHelper<I> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(ingredient);
            Log.get().info("Ghost Ingredient Handling Starting with {}", (Object)ingredientHelper.getErrorInfo(ingredient));
            targets.add(new DebugInfoTarget<I>("Got an Ingredient", new Rectangle(20, 20, 20, 20)));
        }
        if (ingredient instanceof ItemStack) {
            boolean even = true;
            for (final Slot slot : gui.field_147002_h.field_75151_b) {
                if (even) {
                    final Rectangle area = new Rectangle(gui.getGuiLeft() + slot.field_75223_e, gui.getGuiTop() + slot.field_75221_f, 16, 16);
                    targets.add(new DebugInfoTarget<I>("Got an Ingredient in Gui", area));
                }
                even = !even;
            }
        }
        return targets;
    }
    
    @Override
    public void onComplete() {
        Log.get().info("Ghost Ingredient Handling Complete");
    }
    
    private static class DebugInfoTarget<I> implements Target<I>
    {
        private final String message;
        private final Rectangle rectangle;
        
        public DebugInfoTarget(final String message, final Rectangle rectangle) {
            this.message = message;
            this.rectangle = rectangle;
        }
        
        @Override
        public Rectangle getArea() {
            return this.rectangle;
        }
        
        @Override
        public void accept(final I ingredient) {
            final IIngredientHelper<I> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(ingredient);
            Log.get().info("{}: {}", (Object)this.message, (Object)ingredientHelper.getErrorInfo(ingredient));
        }
    }
}
