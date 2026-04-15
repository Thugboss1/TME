// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.ICriterionTrigger;
import de.teamlapen.vampirism.advancements.HunterActionTrigger;
import de.teamlapen.vampirism.advancements.VampireActionTrigger;
import de.teamlapen.vampirism.advancements.TriggerFaction;

public class ModAdvancements
{
    public static final TriggerFaction TRIGGER_FACTION;
    public static final VampireActionTrigger TRIGGER_VAMPIRE_ACTION;
    public static final HunterActionTrigger TRIGGER_HUNTER_ACTION;
    
    private static <T extends ICriterionTrigger> T register(final T trigger) {
        return (T)CriteriaTriggers.func_192118_a((ICriterionTrigger)trigger);
    }
    
    public static void registerAdvancements() {
    }
    
    static {
        TRIGGER_FACTION = register(new TriggerFaction());
        TRIGGER_VAMPIRE_ACTION = register(new VampireActionTrigger());
        TRIGGER_HUNTER_ACTION = register(new HunterActionTrigger());
    }
}
