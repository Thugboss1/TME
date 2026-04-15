// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CompletedAdvancementTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/triumph/completed_advancement", classExplaination = "These are the functions which can be called on a triumph:completed_advancement criteria trigger.")
public class CompletedAdvancementData extends CriterionTriggerData
{
    private String advancement;
    
    public CompletedAdvancementData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new CompletedAdvancementTrigger.Instance(this.advancement));
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "advancement location", notes = "Sets the required advancement.")
    public void setAdvancement(final String advancement) {
        this.advancement = advancement.toLowerCase();
    }
    
    public void setString(final String advancement) {
        this.setAdvancement(advancement);
    }
}
