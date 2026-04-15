// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.IFluidTank;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class TankRenderInfo
{
    public static final TankRenderInfo EMPTY;
    @Nullable
    private final FluidStack fluidStack;
    private final EnumTankLevel level;
    
    public TankRenderInfo(final IFluidTank fluidTank) {
        this(fluidTank.getFluid(), EnumTankLevel.rateTankLevel(fluidTank));
    }
    
    public TankRenderInfo(@Nullable final FluidStack fluidStack, final EnumTankLevel level) {
        this.fluidStack = fluidStack;
        this.level = level;
    }
    
    @Nullable
    public FluidStack getFluidStack() {
        return this.fluidStack;
    }
    
    public EnumTankLevel getLevel() {
        return this.level;
    }
    
    static {
        EMPTY = new TankRenderInfo(new FluidStack(FluidRegistry.WATER, 0), EnumTankLevel.EMPTY);
    }
}
