// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils.datastructures;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;

public class FluidMap<T> extends StackMap<Fluid, T>
{
    private static final long serialVersionUID = 15891293315299994L;
    
    @Override
    protected boolean areEqual(final Fluid a, final Object b) {
        if (b instanceof FluidStack) {
            return ((FluidStack)b).getFluid() == a;
        }
        if (b instanceof Fluid) {
            return b == a;
        }
        return b instanceof String && b.equals(a.getName());
    }
    
    @Override
    protected boolean isValidKey(final Object key) {
        return key instanceof FluidStack || key instanceof Fluid || key instanceof String;
    }
    
    @Override
    protected Fluid getStack(final Object key) {
        if (key instanceof FluidStack) {
            return ((FluidStack)key).getFluid();
        }
        if (key instanceof Fluid) {
            return (Fluid)key;
        }
        if (key instanceof String) {
            return FluidRegistry.getFluid((String)key);
        }
        return null;
    }
}
