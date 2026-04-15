// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import com.bloodnbonesgaming.triumph.config.data.PlayerPredicate;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class TickTriggerExtended implements ICriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public TickTriggerExtended() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return TickTriggerExtended.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners placedblocktrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (placedblocktrigger$listeners == null) {
            placedblocktrigger$listeners = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, placedblocktrigger$listeners);
        }
        placedblocktrigger$listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners placedblocktrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.remove(listener);
            if (placedblocktrigger$listeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return new Instance(PlayerPredicate.ANY);
    }
    
    public void trigger(final EntityPlayerMP player) {
        final Listeners placedblocktrigger$listeners = this.listeners.get(player.func_192039_O());
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.trigger(player);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "tick");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final PlayerPredicate player;
        
        public Instance(final PlayerPredicate player) {
            super(TickTriggerExtended.ID);
            this.player = player;
        }
        
        public boolean test(final EntityPlayerMP player) {
            return this.player == PlayerPredicate.ANY || this.player.func_192482_a(player, (Entity)player);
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
        
        public void trigger(final EntityPlayerMP player) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(player)) {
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
