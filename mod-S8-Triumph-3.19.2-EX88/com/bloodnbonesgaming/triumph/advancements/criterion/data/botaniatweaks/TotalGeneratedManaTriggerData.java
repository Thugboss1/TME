// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.botaniatweaks;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import quaternary.botaniatweaks.modules.botania.advancement.TotalGeneratedManaCriterionTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/botania_tweaks/total_generated_mana", classExplaination = "These are the functions which can be called on a botania_tweaks:total_generated_mana criteria trigger. This criteria is triggered by a player generating a certain amount of mana.")
public class TotalGeneratedManaTriggerData extends CriterionTriggerData
{
    private long neededMana;
    
    public TotalGeneratedManaTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.neededMana = 0L;
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        return new Criterion((ICriterionInstance)new TotalGeneratedManaCriterionTrigger.Instance(this.neededMana));
    }
    
    @ScriptMethodDocumentation(args = "long", usage = "required mana", notes = "Sets the required mana to have been generated.")
    public void setRequiredMana(final long mana) {
        this.neededMana = mana;
    }
}
