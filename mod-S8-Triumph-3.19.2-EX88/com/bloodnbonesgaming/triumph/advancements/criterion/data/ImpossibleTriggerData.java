// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.ImpossibleTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/impossible", classExplaination = "These are the functions which can be called on a minecraft:impossible trigger. Hint: It's none, because it's impossible.")
public class ImpossibleTriggerData extends CriterionTriggerData
{
    public ImpossibleTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new ImpossibleTrigger.Instance());
    }
}
