// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.triggers;

import forestry.core.triggers.Trigger;

public class FactoryTriggers
{
    public static Trigger lowResource25;
    public static Trigger lowResource10;
    public static Trigger lowFuel25;
    public static Trigger lowFuel10;
    
    public static void initialize() {
        FactoryTriggers.lowResource25 = new TriggerLowResource("lowResources.25", 0.25f);
        FactoryTriggers.lowResource10 = new TriggerLowResource("lowResources.10", 0.1f);
        FactoryTriggers.lowFuel25 = new TriggerLowFuel("lowFuel.25", 0.25f);
        FactoryTriggers.lowFuel10 = new TriggerLowFuel("lowFuel.10", 0.1f);
    }
}
