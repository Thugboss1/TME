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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class GameStageTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public GameStageTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return GameStageTrigger.ID;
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
        return new Instance(null);
    }
    
    public void trigger(final EntityPlayerMP player, final String stage) {
        final Listeners placedblocktrigger$listeners = this.listeners.get(player.func_192039_O());
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.trigger((EntityPlayer)player, stage);
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "gamestage");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final String gamestage;
        
        public Instance(@Nullable final String gamestage) {
            super(GameStageTrigger.ID);
            this.gamestage = gamestage;
        }
        
        public boolean test(final String stage) {
            return this.gamestage == null || stage.equals(this.gamestage);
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
        
        public void trigger(final EntityPlayer player, final String stage) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(stage)) {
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
