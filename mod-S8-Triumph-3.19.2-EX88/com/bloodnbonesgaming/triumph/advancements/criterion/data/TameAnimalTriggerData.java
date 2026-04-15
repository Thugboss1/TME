// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.TameAnimalTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/tame_animal", classExplaination = "These are the functions which can be called on a minecraft:tame_animal criteria trigger.")
public class TameAnimalTriggerData extends CriterionTriggerData
{
    private final EntityData entityData;
    
    public TameAnimalTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.entityData = new EntityData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new TameAnimalTrigger.Instance(this.entityData.buildPredicate()));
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
