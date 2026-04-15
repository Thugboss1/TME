// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import blusunrize.lib.manual.IManualPage;
import blusunrize.lib.manual.ManualInstance;

public class ManualHelper
{
    public static String CAT_GENERAL;
    public static String CAT_CONSTRUCTION;
    public static String CAT_ENERGY;
    public static String CAT_MACHINES;
    public static String CAT_TOOLS;
    public static String CAT_HEAVYMACHINES;
    public static String CAT_UPDATE;
    public static ManualInstance ieManualInstance;
    
    public static ManualInstance getManual() {
        return ManualHelper.ieManualInstance;
    }
    
    public static void addEntry(final String name, final String category, final IManualPage... pages) {
        ManualHelper.ieManualInstance.addEntry(name, category, pages);
    }
    
    static {
        ManualHelper.CAT_GENERAL = "general";
        ManualHelper.CAT_CONSTRUCTION = "construction";
        ManualHelper.CAT_ENERGY = "energy";
        ManualHelper.CAT_MACHINES = "machines";
        ManualHelper.CAT_TOOLS = "tools";
        ManualHelper.CAT_HEAVYMACHINES = "heavymachines";
        ManualHelper.CAT_UPDATE = "update";
    }
}
