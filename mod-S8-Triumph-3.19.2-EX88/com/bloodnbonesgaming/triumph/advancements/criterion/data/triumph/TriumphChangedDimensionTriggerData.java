// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.ChangedDimensionTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/triumph/changed_dimension", classExplaination = "These are the functions which can be called on a triumph:changed_dimension criteria trigger.")
public class TriumphChangedDimensionTriggerData extends CriterionTriggerData
{
    private Integer from;
    private Integer to;
    
    public TriumphChangedDimensionTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.from = null;
        this.to = null;
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new ChangedDimensionTrigger.Instance(this.from, this.to));
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the origin dimension ID.")
    public void setDimensionOrigin(final int id) {
        this.from = id;
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the destination dimension ID.")
    public void setDimensionDestination(final int id) {
        this.to = id;
    }
}
