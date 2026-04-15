// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.triumph.config.data.DamageSourceData;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/player_killed_entity", classExplaination = "These are the functions which can be called on a minecraft:player_killed_entity criteria trigger.")
public class PlayerKilledEntityTriggerData extends CriterionTriggerData
{
    private static final ResourceLocation location;
    private final DamageSourceData damageSourceData;
    private final EntityData entityData;
    
    public PlayerKilledEntityTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.damageSourceData = new DamageSourceData();
        this.entityData = new EntityData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new KilledTrigger.Instance(PlayerKilledEntityTriggerData.location, this.entityData.buildPredicate(), this.damageSourceData.buildPredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DamageSourceData object so functions can be called on it.")
    public DamageSourceData getDamageSourceData() {
        return this.damageSourceData;
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object so functions can be called on it.")
    public EntityData getEntityData() {
        return this.entityData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the entity type.")
    public void setEntityType(final String type) {
        this.entityData.setType(type);
    }
    
    static {
        location = new ResourceLocation("minecraft:player_killed_entity");
    }
}
