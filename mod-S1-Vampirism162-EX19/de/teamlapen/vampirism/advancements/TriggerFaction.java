// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.advancements;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.advancements.ICriterionTrigger;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.advancements.PlayerAdvancements;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;

public class TriggerFaction extends AbstractCriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    
    public TriggerFaction() {
        super(TriggerFaction.ID, Listeners::new);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        IPlayableFaction faction = null;
        if (json.has("faction")) {
            final String name = json.get("faction").getAsString();
            if (!"any".equals(name)) {
                final IFaction faction2 = VampirismAPI.factionRegistry().getFactionByName(name);
                if (faction2 == null || !(faction2 instanceof IPlayableFaction)) {
                    VampirismMod.log.w("TriggerFaction", "Given faction name does not exist or is not a playable faction: %s", name);
                }
                else {
                    faction = (IPlayableFaction)faction2;
                }
            }
        }
        final int level = json.has("level") ? json.get("level").getAsInt() : 1;
        return new Instance(faction, level);
    }
    
    @Override
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listenersForPlayers.remove(playerAdvancementsIn);
    }
    
    public void trigger(final EntityPlayerMP playerMP, final IPlayableFaction faction, final int level) {
        final Listeners listeners = (Listeners)this.listenersForPlayers.get(playerMP.func_192039_O());
        if (listeners != null) {
            listeners.trigger(faction, level);
        }
    }
    
    static {
        ID = new ResourceLocation("vampirism", "faction");
    }
    
    static class Instance extends AbstractCriterionInstance
    {
        @Nullable
        private final IPlayableFaction faction;
        private final int level;
        
        public Instance(@Nullable final IPlayableFaction faction, final int level) {
            super(TriggerFaction.ID);
            this.faction = faction;
            this.level = level;
        }
        
        public boolean trigger(final IPlayableFaction faction, final int level) {
            return (this.faction == null || this.faction.equals(faction)) && level >= this.level;
        }
    }
    
    static class Listeners extends GenericListeners<Instance>
    {
        Listeners(final PlayerAdvancements playerAdvancementsIn) {
            super(playerAdvancementsIn);
        }
        
        void trigger(final IPlayableFaction faction, final int level) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.playerListeners) {
                if (((Instance)listener.func_192158_a()).trigger(faction, level)) {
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
