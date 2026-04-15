// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenBarrel;

public class TileEntityMetalBarrel extends TileEntityWoodenBarrel
{
    @Override
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K || this.field_145850_b.func_175687_A(this.func_174877_v()) > 0) {
            return;
        }
        super.func_73660_a();
    }
    
    @Override
    public boolean isFluidValid(final FluidStack fluid) {
        return fluid != null && fluid.getFluid() != null;
    }
}
