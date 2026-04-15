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
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class ChangedDimensionTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public ChangedDimensionTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return ChangedDimensionTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners changedimensiontrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (changedimensiontrigger$listeners == null) {
            changedimensiontrigger$listeners = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, changedimensiontrigger$listeners);
        }
        changedimensiontrigger$listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners changedimensiontrigger$listeners = this.listeners.get(playerAdvancementsIn);
        if (changedimensiontrigger$listeners != null) {
            changedimensiontrigger$listeners.remove(listener);
            if (changedimensiontrigger$listeners.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return new Instance(null, null);
    }
    
    public void trigger(final EntityPlayerMP player, final Integer from, final Integer to) {
        final Listeners changedimensiontrigger$listeners = this.listeners.get(player.func_192039_O());
        if (changedimensiontrigger$listeners != null) {
            changedimensiontrigger$listeners.trigger(from, to);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "changed_dimension");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        @Nullable
        private final Integer from;
        @Nullable
        private final Integer to;
        
        public Instance(@Nullable final Integer from, @Nullable final Integer to) {
            super(ChangedDimensionTrigger.ID);
            this.from = from;
            this.to = to;
        }
        
        public boolean test(final Integer from, final Integer to) {
            return (this.from == null || this.from == from) && (this.to == null || this.to == to);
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
        
        public void trigger(final Integer from, final Integer to) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(from, to)) {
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
