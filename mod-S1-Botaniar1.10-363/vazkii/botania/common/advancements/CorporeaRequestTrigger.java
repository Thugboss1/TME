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
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.function.Function;
import javax.annotation.Nonnull;
import java.util.HashMap;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class CorporeaRequestTrigger implements ICriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    public static final CorporeaRequestTrigger INSTANCE;
    private final Map<PlayerAdvancements, PlayerTracker> playerTrackers;
    
    private CorporeaRequestTrigger() {
        this.playerTrackers = new HashMap<PlayerAdvancements, PlayerTracker>();
    }
    
    @Nonnull
    public ResourceLocation func_192163_a() {
        return CorporeaRequestTrigger.ID;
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
    
    public void func_192167_a(@Nonnull final PlayerAdvancements player) {
        this.playerTrackers.remove(player);
    }
    
    @Nonnull
    public Instance deserializeInstance(@Nonnull final JsonObject json, @Nonnull final JsonDeserializationContext context) {
        return new Instance(MinMaxBounds.func_192515_a(json.get("extracted")), LocationPredicate.func_193454_a(json.get("location")));
    }
    
    public void trigger(final EntityPlayerMP player, final WorldServer world, final BlockPos pos, final int count) {
        final PlayerTracker tracker = this.playerTrackers.get(player.func_192039_O());
        if (tracker != null) {
            tracker.trigger(world, pos, count);
        }
    }
    
    static {
        ID = new ResourceLocation("botania", "corporea_index_request");
        INSTANCE = new CorporeaRequestTrigger();
    }
    
    static class PlayerTracker
    {
        private final PlayerAdvancements playerAdvancements;
        final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        PlayerTracker(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = new HashSet<ICriterionTrigger.Listener<Instance>>();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public void trigger(final WorldServer world, final BlockPos pos, final int count) {
            final List<ICriterionTrigger.Listener<Instance>> list = new ArrayList<ICriterionTrigger.Listener<Instance>>();
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(world, pos, count)) {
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
        private final MinMaxBounds count;
        private final LocationPredicate indexPos;
        
        Instance(final MinMaxBounds count, final LocationPredicate indexPos) {
            this.count = count;
            this.indexPos = indexPos;
        }
        
        @Nonnull
        public ResourceLocation func_192244_a() {
            return CorporeaRequestTrigger.ID;
        }
        
        boolean test(final WorldServer world, final BlockPos pos, final int count) {
            return this.count.func_192514_a((float)count) && this.indexPos.func_193453_a(world, (float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p());
        }
    }
}
