// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import it.unimi.dsi.fastutil.Hash;
import net.minecraftforge.fluids.FluidStack;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenCustomHashMap;

public class FluidRenderMap<V> extends Object2ObjectOpenCustomHashMap<FluidStack, V>
{
    public FluidRenderMap() {
        super((Hash.Strategy)FluidHashStrategy.INSTANCE);
    }
    
    public static class FluidHashStrategy implements Hash.Strategy<FluidStack>
    {
        public static FluidHashStrategy INSTANCE;
        
        public int hashCode(final FluidStack stack) {
            if (stack == null) {
                return 0;
            }
            int code = 1;
            code = 31 * code + stack.getFluid().hashCode();
            if (stack.tag != null) {
                code = 31 * code + stack.tag.hashCode();
            }
            return code;
        }
        
        public boolean equals(final FluidStack a, final FluidStack b) {
            return (a == null) ? (b == null) : a.isFluidEqual(b);
        }
        
        static {
            FluidHashStrategy.INSTANCE = new FluidHashStrategy();
        }
    }
}
