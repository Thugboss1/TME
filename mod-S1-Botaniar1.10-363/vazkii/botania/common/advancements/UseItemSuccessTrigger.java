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
import net.minecraft.world.WorldServer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.LocationPredicate;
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

public class UseItemSuccessTrigger implements ICriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    public static final UseItemSuccessTrigger INSTANCE;
    private final Map<PlayerAdvancements, PlayerTracker> playerTrackers;
    
    private UseItemSuccessTrigger() {
        this.playerTrackers = new HashMap<PlayerAdvancements, PlayerTracker>();
    }
    
    @Nonnull
    public ResourceLocation func_192163_a() {
        return UseItemSuccessTrigger.ID;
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
        return new Instance(ItemPredicate.func_192492_a(json.get("item")), LocationPredicate.func_193454_a(json.get("location")));
    }
    
    public void trigger(final EntityPlayerMP player, final ItemStack stack, final WorldServer world, final double x, final double y, final double z) {
        final PlayerTracker tracker = this.playerTrackers.get(player.func_192039_O());
        if (tracker != null) {
            tracker.trigger(player, stack, world, x, y, z);
        }
    }
    
    static {
        ID = new ResourceLocation("botania", "use_item_success");
        INSTANCE = new UseItemSuccessTrigger();
    }
    
    static class PlayerTracker
    {
        private final PlayerAdvancements playerAdvancements;
        final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        PlayerTracker(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = new HashSet<ICriterionTrigger.Listener<Instance>>();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public void trigger(final EntityPlayerMP player, final ItemStack stack, final WorldServer world, final double x, final double y, final double z) {
            final List<ICriterionTrigger.Listener<Instance>> list = new ArrayList<ICriterionTrigger.Listener<Instance>>();
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(stack, world, x, y, z)) {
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
        private final ItemPredicate item;
        private final LocationPredicate location;
        
        Instance(final ItemPredicate count, final LocationPredicate indexPos) {
            this.item = count;
            this.location = indexPos;
        }
        
        @Nonnull
        public ResourceLocation func_192244_a() {
            return UseItemSuccessTrigger.ID;
        }
        
        boolean test(final ItemStack stack, final WorldServer world, final double x, final double y, final double z) {
            return this.item.func_192493_a(stack) && this.location.func_193452_a(world, x, y, z);
        }
    }
}
