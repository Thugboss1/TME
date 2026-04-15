// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;

final class CraftTweakerActions
{
    private static final boolean DEBUG;
    
    static void apply(final IAction action) {
        if (CraftTweakerActions.DEBUG) {
            CraftTweakerAPI.apply(action);
        }
        else {
            action.apply();
        }
    }
    
    static {
        DEBUG = Boolean.getBoolean("ic2-tweaker.debug");
    }
}
