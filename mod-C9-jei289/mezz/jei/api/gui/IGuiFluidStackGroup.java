// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public interface IGuiFluidStackGroup extends IGuiIngredientGroup<FluidStack>
{
    void init(final int p0, final boolean p1, final int p2, final int p3, final int p4, final int p5, final int p6, final boolean p7, @Nullable final IDrawable p8);
    
    void set(final int p0, @Nullable final FluidStack p1);
    
    void addTooltipCallback(final ITooltipCallback<FluidStack> p0);
}
