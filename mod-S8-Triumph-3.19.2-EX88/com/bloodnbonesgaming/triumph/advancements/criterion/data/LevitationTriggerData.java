// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.LevitationTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.DistanceData;
import com.bloodnbonesgaming.triumph.config.data.MinMaxBoundsData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/levitation", classExplaination = "These are the functions which can be called on a minecraft:levitation criteria trigger.")
public class LevitationTriggerData extends CriterionTriggerData
{
    private MinMaxBoundsData duration;
    private final DistanceData distance;
    
    public LevitationTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.duration = new MinMaxBoundsData();
        this.distance = new DistanceData();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new LevitationTrigger.Instance(this.distance.buildDistancePredicate(), this.duration.buildBounds()));
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max duration.")
    public void setDurationMinMax(final float min, final float max) {
        this.duration.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min duration.")
    public void setDurationMin(final float min) {
        this.duration.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max duration.")
    public void setDurationMax(final float max) {
        this.duration.setMax(max);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DistanceData object so functions can be called on it.")
    public DistanceData getDistanceData() {
        return this.distance;
    }
}
