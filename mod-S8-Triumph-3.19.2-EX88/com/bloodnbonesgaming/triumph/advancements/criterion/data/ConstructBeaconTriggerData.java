// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.ConstructBeaconTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.MinMaxBoundsData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/construct_beacon", classExplaination = "These are the functions which can be called on a minecraft:construct_beacon criteria trigger.")
public class ConstructBeaconTriggerData extends CriterionTriggerData
{
    private MinMaxBoundsData levels;
    
    public ConstructBeaconTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.levels = new MinMaxBoundsData();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new ConstructBeaconTrigger.Instance(this.levels.buildBounds()));
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max levels for the beacon.")
    public void setLevelsMinMax(final float min, final float max) {
        this.levels.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min levels for the beacon.")
    public void setLevelsMin(final float min) {
        this.levels.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max levels for the beacon.")
    public void setLevelsMax(final float max) {
        this.levels.setMax(max);
    }
}
