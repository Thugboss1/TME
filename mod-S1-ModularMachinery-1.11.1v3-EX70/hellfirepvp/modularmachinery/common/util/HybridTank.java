// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import net.minecraftforge.fml.common.Optional;
import net.minecraftforge.fluids.FluidTank;

@Optional.Interface(iface = "mekanism.api.gas.IGasHandler", modid = "mekanism")
public class HybridTank extends FluidTank
{
    public HybridTank(final int capacity) {
        super(capacity);
    }
}
