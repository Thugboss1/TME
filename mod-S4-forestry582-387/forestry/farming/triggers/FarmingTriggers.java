// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.triggers;

import java.util.Arrays;
import buildcraft.api.statements.ITriggerExternal;
import java.util.List;
import forestry.core.triggers.Trigger;

public class FarmingTriggers
{
    public static Trigger lowResourceLiquid50;
    public static Trigger lowResourceLiquid25;
    public static Trigger lowSoil128;
    public static Trigger lowSoil64;
    public static Trigger lowSoil32;
    public static Trigger lowFertilizer50;
    public static Trigger lowFertilizer25;
    public static Trigger lowGermlings25;
    public static Trigger lowGermlings10;
    public static List<ITriggerExternal> allExternalTriggers;
    
    public static void initialize() {
        FarmingTriggers.allExternalTriggers = Arrays.asList((ITriggerExternal)(FarmingTriggers.lowResourceLiquid50 = new TriggerLowLiquid("lowLiquid.50", 0.5f)), (ITriggerExternal)(FarmingTriggers.lowResourceLiquid25 = new TriggerLowLiquid("lowLiquid.25", 0.25f)), (ITriggerExternal)(FarmingTriggers.lowSoil128 = new TriggerLowSoil(128)), (ITriggerExternal)(FarmingTriggers.lowSoil64 = new TriggerLowSoil(64)), (ITriggerExternal)(FarmingTriggers.lowSoil32 = new TriggerLowSoil(32)), (ITriggerExternal)(FarmingTriggers.lowFertilizer50 = new TriggerLowFertilizer("lowFertilizer.50", 0.5f)), (ITriggerExternal)(FarmingTriggers.lowFertilizer25 = new TriggerLowFertilizer("lowFertilizer.25", 0.25f)), (ITriggerExternal)(FarmingTriggers.lowGermlings25 = new TriggerLowGermlings("lowGermlings.25", 0.25f)), (ITriggerExternal)(FarmingTriggers.lowGermlings10 = new TriggerLowGermlings("lowGermlings.10", 0.1f)));
    }
}
