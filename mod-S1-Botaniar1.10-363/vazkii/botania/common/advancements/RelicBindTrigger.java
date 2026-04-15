// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.advancements;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.ItemPredicate;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.function.Function;
import javax.annotation.Nonnull;
import java.util.HashMap;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class RelicBindTrigger implements ICriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    public static final RelicBindTrigger INSTANCE;
    private final Map<PlayerAdvancements, PlayerTracker> playerTrackers;
    
    private RelicBindTrigger() {
        this.playerTrackers = new HashMap<PlayerAdvancements, PlayerTracker>();
    }
    
    @Nonnull
    public ResourceLocation func_192163_a() {
        return RelicBindTrigger.ID;
    }
    
    public void func_192165_a(@Nonnull final PlayerAdvancements player, @Nonnull final ICriterionTrigger.Listener<Instance> listener) {
        this.playerTrackers.computeIfAbsent(player, PlayerTracker::new).listeners.add(listener);
    }
    
    public void func_192164_b(@Nonnull final PlayerAdvancements player, @Nonnull final ICriterionTrigger.Listener<Instance> listener) {
        final PlayerTracker tracker = this.playerTrackers.get(player);
        if (tracker != null) {
            tracker.listeners.remove(listener);
            if (tracker.listeners.isEmpty()) {
                this.playerTrackers.remove(player);
            }
        }
    }
    
    public void func_192167_a(@Nonnull final PlayerAdvancements playerAdvancementsIn) {
        this.playerTrackers.remove(playerAdvancementsIn);
    }
    
    @Nonnull
    public Instance deserializeInstance(@Nonnull final JsonObject json, @Nonnull final JsonDeserializationContext context) {
        return new Instance(ItemPredicate.func_192492_a(json.get("relic")));
    }
    
    public void trigger(final EntityPlayerMP player, final ItemStack relic) {
        final PlayerTracker tracker = this.playerTrackers.get(player.func_192039_O());
        if (tracker != null) {
            tracker.trigger(relic);
        }
    }
    
    static {
        ID = new ResourceLocation("botania", "relic_bind");
        INSTANCE = new RelicBindTrigger();
    }
    
    static class PlayerTracker
    {
        private final PlayerAdvancements playerAdvancements;
        final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        PlayerTracker(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = new HashSet<ICriterionTrigger.Listener<Instance>>();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public void trigger(final ItemStack stack) {
            final List<ICriterionTrigger.Listener<Instance>> list = new ArrayList<ICriterionTrigger.Listener<Instance>>();
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(stack)) {
                    list.add(listener);
                }
            }
            for (final ICriterionTrigger.Listener<Instance> listener : list) {
                listener.func_192159_a(this.playerAdvancements);
            }
        }
    }
    
    static class Instance implements ICriterionInstance
    {
        private final ItemPredicate predicate;
        
        Instance(final ItemPredicate predicate) {
            this.predicate = predicate;
        }
        
        @Nonnull
        public ResourceLocation func_192244_a() {
            return RelicBindTrigger.ID;
        }
        
        boolean test(final ItemStack stack) {
            return this.predicate.func_192493_a(stack);
        }
    }
}
