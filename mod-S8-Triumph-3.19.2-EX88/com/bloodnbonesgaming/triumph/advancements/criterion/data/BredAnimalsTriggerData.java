// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.BredAnimalsTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.EntityData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/bred_animals", classExplaination = "These are the functions which can be called on a minecraft:bred_animals criteria trigger.")
public class BredAnimalsTriggerData extends CriterionTriggerData
{
    private final EntityData parentData;
    private final EntityData partnerData;
    private final EntityData childData;
    
    public BredAnimalsTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.parentData = new EntityData();
        this.partnerData = new EntityData();
        this.childData = new EntityData();
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new BredAnimalsTrigger.Instance(this.parentData.buildPredicate(), this.partnerData.buildPredicate(), this.childData.buildPredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the parent so functions can be called on it.")
    public EntityData getParentData() {
        return this.parentData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the parent entity type.")
    public void setParentType(final String type) {
        this.parentData.setType(type);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the partner so functions can be called on it.")
    public EntityData getPartnerData() {
        return this.partnerData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the partner entity type.")
    public void setPartnerType(final String type) {
        this.partnerData.setType(type);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the EntityData object for the child so functions can be called on it.")
    public EntityData getChildData() {
        return this.childData;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the child entity type.")
    public void setChildType(final String type) {
        this.childData.setType(type);
    }
}
