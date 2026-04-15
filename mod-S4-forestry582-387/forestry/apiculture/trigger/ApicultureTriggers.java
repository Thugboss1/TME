// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.trigger;

import forestry.core.triggers.Trigger;

public class ApicultureTriggers
{
    public static Trigger noFrames;
    public static Trigger missingQueen;
    public static Trigger missingDrone;
    
    public static void initialize() {
        ApicultureTriggers.noFrames = new TriggerNoFrames();
        ApicultureTriggers.missingQueen = new TriggerMissingQueen();
        ApicultureTriggers.missingDrone = new TriggerMissingDrone();
    }
}
