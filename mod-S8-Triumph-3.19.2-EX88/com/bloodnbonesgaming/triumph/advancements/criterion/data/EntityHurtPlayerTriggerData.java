// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.EntityHurtPlayerTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.DamageData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/entity_hurt_player", classExplaination = "These are the functions which can be called on a minecraft:entity_hurt_player trigger.")
public class EntityHurtPlayerTriggerData extends CriterionTriggerData
{
    private final DamageData damageData;
    
    public EntityHurtPlayerTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.damageData = new DamageData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new EntityHurtPlayerTrigger.Instance(this.damageData.buildDamagePredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DamageData object so functions can be called on it.")
    public DamageData getDamageData() {
        return this.damageData;
    }
}
