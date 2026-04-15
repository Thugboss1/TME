// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.BrewedPotionTrigger;
import net.minecraft.advancements.Criterion;
import net.minecraft.potion.PotionType;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/brewed_potion", classExplaination = "These are the functions which can be called on a minecraft:brewed_potion criteria trigger.")
public class BrewedPotionTriggerData extends CriterionTriggerData
{
    private PotionType potionType;
    
    public BrewedPotionTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new BrewedPotionTrigger.Instance(this.potionType));
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "potion type", notes = "Sets the potion type.")
    public void setPotionType(final String type) {
        this.potionType = PotionType.func_185168_a(type);
    }
}
