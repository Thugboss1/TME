// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.advancements;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.ICriterionTrigger;

public class AdvancementManager
{
    public static void registerTriggers() {
        registerAdvancementTrigger((net.minecraft.advancements.ICriterionTrigger<ICriterionInstance>)SpeciesDiscoveredTrigger.INSTANCE);
    }
    
    private static <T extends ICriterionInstance> ICriterionTrigger<T> registerAdvancementTrigger(final ICriterionTrigger<T> trigger) {
        CriteriaTriggers.func_192118_a((ICriterionTrigger)trigger);
        return trigger;
    }
}
