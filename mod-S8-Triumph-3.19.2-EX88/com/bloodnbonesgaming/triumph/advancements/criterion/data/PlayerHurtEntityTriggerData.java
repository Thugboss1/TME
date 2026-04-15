// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.PlayerHurtEntityTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.triumph.config.data.DamageData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/player_hurt_entity", classExplaination = "These are the functions which can be called on a minecraft:player_hurt_entity criteria trigger.")
public class PlayerHurtEntityTriggerData extends CriterionTriggerData
{
    private final DamageData damageData;
    private final EntityData entityData;
    
    public PlayerHurtEntityTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.damageData = new DamageData();
        this.entityData = new EntityData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new PlayerHurtEntityTrigger.Instance(this.damageData.buildDamagePredicate(), this.entityData.buildPredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DamageData object so functions can be called on it.")
    public DamageData getDamageData() {
        return this.damageData;
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object so functions can be called on it.")
    public EntityData getEntityData() {
        return this.entityData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the entity type.")
    public void setEntityType(final String type) {
        this.entityData.setType(type);
    }
}
