// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import java.util.Iterator;
import com.bloodnbonesgaming.triumph.Triumph;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.EffectsChangedTrigger;
import net.minecraft.advancements.Criterion;
import java.util.HashMap;
import com.bloodnbonesgaming.triumph.config.data.PotionEffectData;
import java.util.Map;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/effects_changed", classExplaination = "These are the functions which can be called on a minecraft:effects_changed criteria trigger.")
public class EffectsChangedTriggerData extends CriterionTriggerData
{
    private final Map<String, PotionEffectData> effectMap;
    
    public EffectsChangedTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.effectMap = new HashMap<String, PotionEffectData>();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new EffectsChangedTrigger.Instance(this.buildMobEffectsPredicate()));
    }
    
    public MobEffectsPredicate buildMobEffectsPredicate() {
        final Map<Potion, MobEffectsPredicate.InstancePredicate> effects = new HashMap<Potion, MobEffectsPredicate.InstancePredicate>();
        for (final Map.Entry<String, PotionEffectData> entry : this.effectMap.entrySet()) {
            final Potion potion = (Potion)Potion.field_188414_b.func_82594_a((Object)new ResourceLocation((String)entry.getKey()));
            if (potion != null) {
                final MobEffectsPredicate.InstancePredicate predicate = entry.getValue().buildPredicate();
                if (predicate != null) {
                    effects.put(potion, predicate);
                }
                else {
                    Triumph.instance.getLog().info((Object)("Could not build predicate for potion effect " + entry.getKey()));
                }
            }
            else {
                Triumph.instance.getLog().info((Object)("Unknown potion effect '" + entry.getKey() + "'"));
            }
        }
        return new MobEffectsPredicate((Map)effects);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "potion type", notes = "Adds a PotionEffectData for the provided potion type and returns it so functions can be called on it.")
    public PotionEffectData addEffect(final String potion) {
        final PotionEffectData data = new PotionEffectData();
        this.effectMap.put(potion, data);
        return data;
    }
}
