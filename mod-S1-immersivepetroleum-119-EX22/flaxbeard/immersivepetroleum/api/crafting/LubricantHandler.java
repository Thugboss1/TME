// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.crafting;

import net.minecraftforge.fluids.Fluid;
import java.util.HashMap;

public class LubricantHandler
{
    static final HashMap<String, Integer> lubricantAmounts;
    
    public static void registerLubricant(final Fluid lube, final int amount) {
        if (lube != null) {
            LubricantHandler.lubricantAmounts.put(lube.getName(), amount);
        }
    }
    
    public static int getLubeAmount(final Fluid toCheck) {
        if (toCheck != null) {
            final String s = toCheck.getName();
            if (LubricantHandler.lubricantAmounts.containsKey(s)) {
                return LubricantHandler.lubricantAmounts.get(s);
            }
        }
        return 0;
    }
    
    public static boolean isValidLube(final Fluid toCheck) {
        return toCheck != null && LubricantHandler.lubricantAmounts.containsKey(toCheck.getName());
    }
    
    static {
        lubricantAmounts = new HashMap<String, Integer>();
    }
}
