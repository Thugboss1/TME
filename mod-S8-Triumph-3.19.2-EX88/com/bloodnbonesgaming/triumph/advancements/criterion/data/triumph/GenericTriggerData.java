// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data.triumph;

import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.ICriterionTrigger;
import com.google.gson.JsonDeserializationContext;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import java.util.Iterator;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;
import com.bloodnbonesgaming.triumph.advancements.criterion.data.CriterionTriggerData;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/UnsupportedMods", classExplaination = "When a mod has criteria which are not directly supported by Triumph, they can still be used in script advancements by calling script methods to add JSON conditions. Simply add the criteria with its Resource Location as usual, then call one of the methods listed below to add conditions to the criteria.")
public class GenericTriggerData extends CriterionTriggerData
{
    private final ResourceLocation triggerID;
    private final JsonObject conditions;
    
    public GenericTriggerData(final String criterionName, final String advancementName, final String triggerID) {
        super(criterionName, advancementName);
        this.conditions = new JsonObject();
        this.triggerID = new ResourceLocation(triggerID);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "condition JSON", notes = "Adds a single JSON condition to the criteria.")
    public void addCondition(final String conditionJson) throws Exception {
        final JsonObject obj = new JsonParser().parse("{" + conditionJson + "}").getAsJsonObject();
        for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            this.conditions.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "condition JSON", notes = "Adds multiple JSON conditions to the criteria at once.")
    public void addConditions(final String conditionJson) throws Exception {
        final JsonObject obj = new JsonParser().parse(conditionJson).getAsJsonObject();
        for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            this.conditions.add((String)entry.getKey(), (JsonElement)entry.getValue());
        }
    }
    
    @Override
    public Criterion buildCriterion() throws Exception {
        final ICriterionTrigger<?> trigger = (ICriterionTrigger<?>)CriteriaTriggers.func_192119_a(this.triggerID);
        if (trigger != null) {
            final ICriterionInstance instance = trigger.func_192166_a(this.conditions, (JsonDeserializationContext)null);
            if (instance != null) {
                return new Criterion(instance);
            }
        }
        return null;
    }
}
