// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.ChangeDimensionTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.DimensionData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/changed_dimension", classExplaination = "These are the functions which can be called on a minecraft:changed_dimension criteria trigger.")
public class ChangedDimensionTriggerData extends CriterionTriggerData
{
    private final DimensionData originData;
    private final DimensionData destinationData;
    
    public ChangedDimensionTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.originData = new DimensionData();
        this.destinationData = new DimensionData();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new ChangeDimensionTrigger.Instance(this.originData.buildDimensionType(), this.destinationData.buildDimensionType()));
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "dimension type", notes = "Sets the origin dimension type. Vanilla options are \"overworld\", \"the_nether\", \"the_end\"")
    public void setDimensionOrigin(final String type) {
        this.originData.setDimensionType(type);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "dimension type", notes = "Sets the destination dimension type. Vanilla options are \"overworld\", \"the_nether\", \"the_end\"")
    public void setDimensionDestination(final String type) {
        this.destinationData.setDimensionType(type);
    }
}
