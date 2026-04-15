// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import forestry.api.core.ForestryAPI;

public class ModuleUtils
{
    public static boolean isModuleActive(final String... moduleIDs) {
        for (final String moduleID : moduleIDs) {
            if (!ForestryAPI.moduleManager.isModuleEnabled("forestry", moduleID)) {
                return false;
            }
        }
        return true;
    }
}
