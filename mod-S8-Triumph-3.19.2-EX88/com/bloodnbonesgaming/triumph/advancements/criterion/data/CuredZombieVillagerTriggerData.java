// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.CuredZombieVillagerTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/cured_zombie_villager", classExplaination = "These are the functions which can be called on a minecraft:cured_zombie_villager criteria trigger.")
public class CuredZombieVillagerTriggerData extends CriterionTriggerData
{
    private final EntityData zombie;
    private final EntityData villager;
    
    public CuredZombieVillagerTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.zombie = new EntityData();
        this.villager = new EntityData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new CuredZombieVillagerTrigger.Instance(this.zombie.buildPredicate(), this.villager.buildPredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the zombie so functions can be called on it.")
    public EntityData getZombieData() {
        return this.zombie;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the zombie entity type.")
    public void setZombieType(final String type) {
        this.zombie.setType(type);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the villager so functions can be called on it.")
    public EntityData getVillagerData() {
        return this.villager;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the villager entity type.")
    public void setVillagerType(final String type) {
        this.villager.setType(type);
    }
}
