// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.DamageSourcePredicate;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.advancements.ICriterionTrigger;

public class PlayerDeathTrigger implements ICriterionTrigger<Instance>
{
    private final Map<PlayerAdvancements, Listeners> listeners;
    private static final ResourceLocation ID;
    
    public PlayerDeathTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return PlayerDeathTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners killedtrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (killedtrigger$listeners == null) {
            killedtrigger$listeners = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, killedtrigger$listeners);
        }
        killedtrigger$listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners killedtrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (killedtrigger$listeners != null) {
            killedtrigger$listeners.remove(listener);
            if (killedtrigger$listeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return new Instance(DamageSourcePredicate.func_192447_a(json.get("killing_blow")));
    }
    
    public void trigger(final EntityPlayerMP player, final DamageSource source) {
        final Listeners killedtrigger$listeners = this.listeners.get(player.func_192039_O());
        if (killedtrigger$listeners != null) {
            killedtrigger$listeners.trigger(player, source);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "player_death");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final DamageSourcePredicate killingBlow;
        
        public Instance(final DamageSourcePredicate killingBlow) {
            super(PlayerDeathTrigger.ID);
            this.killingBlow = killingBlow;
        }
        
        public boolean test(final EntityPlayerMP player, final DamageSource source) {
            return this.killingBlow.func_193418_a(player, source);
        }
    }
    
    static class Listeners
    {
        private final PlayerAdvancements playerAdvancements;
        private final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        public Listeners(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = Sets.newHashSet();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public boolean isEmpty() {
            return this.listeners.isEmpty();
        }
        
        public void add(final ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.add(listener);
        }
        
        public void remove(final ICriterionTrigger.Listener<Instance> listener) {
            this.listeners.remove(listener);
        }
        
        public void trigger(final EntityPlayerMP player, final DamageSource source) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(player, source)) {
                    if (list == null) {
                        list = Lists.newArrayList();
                    }
                    list.add(listener);
                }
            }
            if (list != null) {
                for (final ICriterionTrigger.Listener<Instance> listener2 : list) {
                    listener2.func_192159_a(this.playerAdvancements);
                }
            }
        }
    }
}
