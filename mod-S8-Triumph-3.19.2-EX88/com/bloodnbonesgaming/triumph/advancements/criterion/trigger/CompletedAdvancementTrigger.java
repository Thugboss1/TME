// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.advancements.ICriterionTrigger;

public class CompletedAdvancementTrigger implements ICriterionTrigger<Instance>
{
    private final Map<PlayerAdvancements, Listeners> listeners;
    private static final ResourceLocation ID;
    
    public CompletedAdvancementTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return CompletedAdvancementTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners craftTriggerListeners = this.listeners.get(playerAdvancementsIn);
        if (craftTriggerListeners == null) {
            craftTriggerListeners = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, craftTriggerListeners);
        }
        craftTriggerListeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners craftTriggerListeners = this.listeners.get(playerAdvancementsIn);
        if (craftTriggerListeners != null) {
            craftTriggerListeners.remove(listener);
            if (craftTriggerListeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return null;
    }
    
    public void trigger(final EntityPlayerMP player, final String advancement) {
        final Listeners craftTriggerListeners = this.listeners.get(player.func_192039_O());
        if (craftTriggerListeners != null) {
            craftTriggerListeners.trigger(player, advancement);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "completed_advancement");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        public final String advancement;
        
        public Instance(@Nullable final String advancement) {
            super(CompletedAdvancementTrigger.ID);
            this.advancement = advancement;
        }
        
        public boolean test(final EntityPlayerMP player, final String advancement) {
            return this.advancement == null || advancement.equals(this.advancement);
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
        
        public void trigger(final EntityPlayerMP player, final String advancement) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(player, advancement)) {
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
