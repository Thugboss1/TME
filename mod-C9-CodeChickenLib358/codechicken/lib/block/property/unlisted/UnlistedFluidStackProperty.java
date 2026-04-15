// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import com.google.common.base.MoreObjects;
import net.minecraftforge.fluids.FluidStack;

public class UnlistedFluidStackProperty extends UnlistedPropertyBase<FluidStack>
{
    public UnlistedFluidStackProperty(final String name) {
        super(name);
    }
    
    public Class<FluidStack> getType() {
        return FluidStack.class;
    }
    
    public String valueToString(final FluidStack value) {
        return MoreObjects.toStringHelper("FluidStack").add("Fluid", (Object)value.getFluid().getName()).add("Amount", value.amount).add("Tag", (Object)value.tag.toString()).toString();
    }
}
