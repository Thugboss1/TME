// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import net.minecraftforge.fluids.Fluid;
import cofh.core.gui.GuiContainerCore;
import net.minecraftforge.fluids.FluidStack;

public class ElementFluid extends ElementBase
{
    public FluidStack fluid;
    
    public ElementFluid(final GuiContainerCore gui, final int posX, final int posY) {
        super(gui, posX, posY);
    }
    
    public ElementFluid setFluid(final FluidStack stack) {
        this.fluid = stack;
        return this;
    }
    
    public ElementFluid setFluid(final Fluid fluid) {
        this.fluid = new FluidStack(fluid, 1000);
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        this.gui.drawFluid(this.posX, this.posY, this.fluid, this.sizeX, this.sizeY);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
}
