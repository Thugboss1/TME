// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import java.awt.Rectangle;
import net.minecraft.client.gui.GuiScreen;
import blusunrize.immersiveengineering.common.util.IELogger;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import blusunrize.immersiveengineering.client.gui.GuiFluidSorter;
import mezz.jei.api.gui.IGhostIngredientHandler;

public class FluidSorterGhostHandler implements IGhostIngredientHandler<GuiFluidSorter>
{
    public <I> List<IGhostIngredientHandler.Target<I>> getTargets(final GuiFluidSorter gui, final I ingredient, final boolean doStart) {
        if (ingredient instanceof FluidStack) {
            final ImmutableList.Builder<IGhostIngredientHandler.Target<I>> builder = (ImmutableList.Builder<IGhostIngredientHandler.Target<I>>)ImmutableList.builder();
            for (int side = 0; side < 6; ++side) {
                for (int slot = 0; slot < 8; ++slot) {
                    builder.add((Object)new GhostFluidTarget(side, slot, gui));
                }
            }
            return (List<IGhostIngredientHandler.Target<I>>)builder.build();
        }
        IELogger.info((Object)(ingredient + " of type " + ingredient.getClass()));
        return (List<IGhostIngredientHandler.Target<I>>)ImmutableList.of();
    }
    
    public void onComplete() {
    }
    
    private static class GhostFluidTarget implements IGhostIngredientHandler.Target<FluidStack>
    {
        final int side;
        final int slot;
        final GuiFluidSorter gui;
        Rectangle area;
        int lastGuiLeft;
        int lastGuiTop;
        
        public GhostFluidTarget(final int side, final int slot, final GuiFluidSorter gui) {
            this.side = side;
            this.slot = slot;
            this.gui = gui;
            this.initRectangle();
        }
        
        private void initRectangle() {
            final int x = 4 + this.side / 2 * 58 + ((this.slot < 3) ? (this.slot * 18) : ((this.slot > 4) ? ((this.slot - 5) * 18) : ((this.slot == 3) ? 0 : 36)));
            final int y = 22 + this.side % 2 * 76 + ((this.slot < 3) ? 0 : ((this.slot > 4) ? 36 : 18));
            this.area = new Rectangle(this.gui.getGuiLeft() + x, this.gui.getGuiTop() + y, 16, 16);
            this.lastGuiLeft = this.gui.getGuiLeft();
            this.lastGuiTop = this.gui.getGuiTop();
        }
        
        public Rectangle getArea() {
            if (this.lastGuiLeft != this.gui.getGuiLeft() || this.lastGuiTop != this.gui.getGuiTop()) {
                this.initRectangle();
            }
            return this.area;
        }
        
        public void accept(final FluidStack ingredient) {
            this.gui.setFluidInSlot(this.side, this.slot, ingredient);
        }
    }
}
