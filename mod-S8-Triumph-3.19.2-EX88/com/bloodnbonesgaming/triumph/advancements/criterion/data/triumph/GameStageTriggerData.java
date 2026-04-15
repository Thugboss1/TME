// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.GameStageTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/triumph/gamestage", classExplaination = "These are the functions which can be called on a triumph:gamestage criteria trigger.")
public class GameStageTriggerData extends CriterionTriggerData
{
    private String stage;
    
    public GameStageTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new GameStageTrigger.Instance(this.stage));
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "gamestage id", notes = "Sets the required GameStage.")
    public void setStage(final String stage) {
        this.stage = stage;
    }
}
