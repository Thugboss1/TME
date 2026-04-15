// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.crushing;

import java.util.ArrayList;
import java.util.List;

public class CrushingRegistry
{
    private static List<ICrushingHandler> crushingHandlerList;
    
    public static void registerCuttingFluid(final ICrushingHandler handler) {
        CrushingRegistry.crushingHandlerList.add(handler);
    }
    
    public static List<ICrushingHandler> getCrushingHandlerList() {
        return CrushingRegistry.crushingHandlerList;
    }
    
    static {
        CrushingRegistry.crushingHandlerList = new ArrayList<ICrushingHandler>();
    }
}
