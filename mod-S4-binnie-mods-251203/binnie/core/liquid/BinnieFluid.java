// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraftforge.fluids.FluidStack;
import java.awt.Color;
import net.minecraftforge.fluids.Fluid;

class BinnieFluid extends Fluid
{
    private final FluidType fluidType;
    private final int color;
    
    BinnieFluid(final FluidType fluid) {
        super(fluid.getIdentifier(), fluid.getStill(), fluid.getFlowing());
        this.fluidType = fluid;
        this.color = new Color(this.fluidType.getColor()).getRGB();
    }
    
    public String getLocalizedName(final FluidStack stack) {
        return this.fluidType.getDisplayName();
    }
    
    public int getColor() {
        return this.color;
    }
    
    public FluidType getType() {
        return this.fluidType;
    }
}
