// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.advancements;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.util.DamageSource;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.critereon.DamageSourcePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.function.Function;
import javax.annotation.Nonnull;
import java.util.HashMap;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class DopplegangerNoArmorTrigger implements ICriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    public static final DopplegangerNoArmorTrigger INSTANCE;
    private final Map<PlayerAdvancements, PlayerTracker> playerTrackers;
    
    private DopplegangerNoArmorTrigger() {
        this.playerTrackers = new HashMap<PlayerAdvancements, PlayerTracker>();
    }
    
    @Nonnull
    public ResourceLocation func_192163_a() {
        return DopplegangerNoArmorTrigger.ID;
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
        return new Instance(EntityPredicate.func_192481_a(json.get("guardian")), DamageSourcePredicate.func_192447_a(json.get("killing_blow")));
    }
    
    public void trigger(final EntityPlayerMP player, final EntityDoppleganger guardian, final DamageSource src) {
        final PlayerTracker tracker = this.playerTrackers.get(player.func_192039_O());
        if (tracker != null) {
            tracker.trigger(player, guardian, src);
        }
    }
    
    static {
        ID = new ResourceLocation("botania", "gaia_guardian_no_armor");
        INSTANCE = new DopplegangerNoArmorTrigger();
    }
    
    static class PlayerTracker
    {
        private final PlayerAdvancements playerAdvancements;
        final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        PlayerTracker(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = new HashSet<ICriterionTrigger.Listener<Instance>>();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public void trigger(final EntityPlayerMP player, final EntityDoppleganger guardian, final DamageSource src) {
            final List<ICriterionTrigger.Listener<Instance>> list = new ArrayList<ICriterionTrigger.Listener<Instance>>();
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test(player, guardian, src)) {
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
        private final EntityPredicate guardian;
        private final DamageSourcePredicate killingBlow;
        
        Instance(final EntityPredicate count, final DamageSourcePredicate indexPos) {
            this.guardian = count;
            this.killingBlow = indexPos;
        }
        
        @Nonnull
        public ResourceLocation func_192244_a() {
            return DopplegangerNoArmorTrigger.ID;
        }
        
        boolean test(final EntityPlayerMP player, final EntityDoppleganger guardian, final DamageSource src) {
            return this.guardian.func_192482_a(player, (Entity)guardian) && this.killingBlow.func_193418_a(player, src);
        }
    }
}
