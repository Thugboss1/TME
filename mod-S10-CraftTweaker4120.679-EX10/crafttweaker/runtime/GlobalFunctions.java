// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime;

import crafttweaker.CraftTweakerAPI;

public class GlobalFunctions
{
    private GlobalFunctions() {
    }
    
    public static void print(final String message) {
        CraftTweakerAPI.logInfo(message);
    }
    
    public static int totalActions() {
        return CraftTweakerAPI.tweaker.getActions().size();
    }
    
    public static void enableDebug() {
        CraftTweakerAPI.tweaker.enableDebug();
    }
    
    public static boolean isNull(final Object any) {
        return any == null;
    }
}
