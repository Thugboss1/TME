// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.plugins.vanilla.ingredients.fluid.FluidStackRenderer;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import net.minecraftforge.fluids.FluidStack;

public class GuiFluidStackGroup extends GuiIngredientGroup<FluidStack> implements IGuiFluidStackGroup
{
    public GuiFluidStackGroup(@Nullable final IFocus<FluidStack> focus, final int cycleOffset) {
        super(VanillaTypes.FLUID, focus, cycleOffset);
    }
    
    @Override
    public void init(final int slotIndex, final boolean input, final int xPosition, final int yPosition, final int width, final int height, final int capacityMb, final boolean showCapacity, @Nullable final IDrawable overlay) {
        final FluidStackRenderer renderer = new FluidStackRenderer(capacityMb, showCapacity, width, height, overlay);
        this.init(slotIndex, input, renderer, xPosition, yPosition, width, height, 0, 0);
    }
}
