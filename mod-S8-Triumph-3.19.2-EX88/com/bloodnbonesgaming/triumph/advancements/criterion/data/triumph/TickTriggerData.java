// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import net.minecraft.advancements.ICriterionInstance;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.TickTriggerExtended;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.PlayerData;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

public class TickTriggerData extends CriterionTriggerData
{
    private final PlayerData player;
    
    public TickTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.player = new PlayerData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new TickTriggerExtended.Instance(this.player.buildPredicate()));
    }
}
