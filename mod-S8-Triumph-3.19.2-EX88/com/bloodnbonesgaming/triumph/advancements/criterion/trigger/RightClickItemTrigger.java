// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.world.WorldServer;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class RightClickItemTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public RightClickItemTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return RightClickItemTrigger.ID;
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
        final ItemPredicate itempredicate = ItemPredicate.func_192492_a(json.get("item"));
        final LocationPredicate locationpredicate = LocationPredicate.func_193454_a(json.get("location"));
        return new Instance(itempredicate, locationpredicate);
    }
    
    public void trigger(final EntityPlayerMP player, final BlockPos pos, final ItemStack item) {
        final Listeners placedblocktrigger$listeners = this.listeners.get(player.func_192039_O());
        if (placedblocktrigger$listeners != null) {
            placedblocktrigger$listeners.trigger(item, pos, player.func_71121_q());
        }
    }
    
    static {
        ID = new ResourceLocation("triumph", "right_click_item");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final LocationPredicate location;
        private final ItemPredicate item;
        
        public Instance(@Nullable final ItemPredicate item, final LocationPredicate location) {
            super(RightClickItemTrigger.ID);
            this.location = location;
            this.item = item;
        }
        
        public boolean test(final ItemStack item, final BlockPos pos, final WorldServer world) {
            return (this.item == null || this.item.func_192493_a(item)) && (this.location == null || this.location.func_193453_a(world, (float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p()));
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
        
        public void trigger(final ItemStack item, final BlockPos pos, final WorldServer world) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(item, pos, world)) {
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
