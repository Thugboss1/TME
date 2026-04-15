// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import java.util.Iterator;
import thaumcraft.api.casters.FocusPackage;
import thaumcraft.api.casters.IFocusElement;
import thaumcraft.common.items.casters.ItemFocus;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.objects.Object2DoubleOpenHashMap;

public final class AutocasterFocusRegistry
{
    private static final Object2DoubleOpenHashMap<String> DISTANCES;
    
    private AutocasterFocusRegistry() {
    }
    
    public static void registerMaxDistance(final String focusKey, final double max) {
        AutocasterFocusRegistry.DISTANCES.put((Object)focusKey, max);
    }
    
    public static double getMaxDistance(final String focusKey) {
        return (double)AutocasterFocusRegistry.DISTANCES.getOrDefault((Object)focusKey, (Object)Double.MAX_VALUE);
    }
    
    public static double getMaxDistance(final ItemStack focusStack) {
        if (focusStack.func_77973_b() instanceof ItemFocus) {
            final FocusPackage f = ItemFocus.getPackage(focusStack);
            if (f != null) {
                double min = Double.MAX_VALUE;
                for (final IFocusElement element : f.nodes) {
                    final double dist = getMaxDistance(element.getKey());
                    if (dist < min) {
                        min = dist;
                    }
                }
                return min;
            }
        }
        return 0.0;
    }
    
    static {
        DISTANCES = new Object2DoubleOpenHashMap();
    }
}
