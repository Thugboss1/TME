// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.advancements;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class MultiblockTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public MultiblockTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return MultiblockTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancements, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners listeners = this.listeners.get(playerAdvancements);
        if (listeners == null) {
            listeners = new Listeners(playerAdvancements);
            this.listeners.put(playerAdvancements, listeners);
        }
        listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancements, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners listeners = this.listeners.get(playerAdvancements);
        if (listeners != null) {
            listeners.remove(listener);
            if (listeners.isEmpty()) {
                this.listeners.remove(playerAdvancements);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancements) {
        this.listeners.remove(playerAdvancements);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return new Instance(JsonUtils.func_151200_h(json, "multiblock"), ItemPredicate.func_192492_a(json.get("item")));
    }
    
    public void trigger(final EntityPlayerMP player, final MultiblockHandler.IMultiblock multiblock, final ItemStack hammer) {
        final Listeners listeners = this.listeners.get(player.func_192039_O());
        if (listeners != null) {
            listeners.trigger(multiblock, hammer);
        }
    }
    
    static {
        ID = new ResourceLocation("immersiveengineering", "multiblock_formed");
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final String multiblock;
        private final ItemPredicate hammer;
        
        public Instance(final String multiblock, final ItemPredicate hammer) {
            super(MultiblockTrigger.ID);
            this.multiblock = multiblock;
            this.hammer = hammer;
        }
        
        public boolean test(final MultiblockHandler.IMultiblock multiblock, final ItemStack hammer) {
            return this.multiblock.equals(multiblock.getUniqueName()) && this.hammer.func_192493_a(hammer);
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
        
        public void trigger(final MultiblockHandler.IMultiblock multiblock, final ItemStack hammer) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(multiblock, hammer)) {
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
