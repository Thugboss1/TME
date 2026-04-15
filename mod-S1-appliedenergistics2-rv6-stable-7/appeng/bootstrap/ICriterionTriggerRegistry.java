// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.ICriterionTrigger;

@FunctionalInterface
public interface ICriterionTriggerRegistry
{
    void register(final ICriterionTrigger<? extends ICriterionInstance> p0);
}
