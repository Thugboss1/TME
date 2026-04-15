// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.advancements;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.VampirismMod;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;

public class VampireActionTrigger extends AbstractCriterionTrigger<Instance>
{
    public static final ResourceLocation ID;
    
    public VampireActionTrigger() {
        super(VampireActionTrigger.ID, Listeners::new);
    }
    
    @Nonnull
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        Action action = Action.NONE;
        if (json.has("action")) {
            final String name = json.get("action").getAsString();
            try {
                action = Action.valueOf(name.toUpperCase());
            }
            catch (final IllegalArgumentException e) {
                VampirismMod.log.w("VampireActionTrigger", "Action %s does not exist", name);
            }
        }
        else {
            VampirismMod.log.w("VampireActionTrigger", "Action not specified", new Object[0]);
        }
        return new Instance(action);
    }
    
    public void trigger(final EntityPlayerMP player, final Action action) {
        final Listeners listeners = (Listeners)this.listenersForPlayers.get(player.func_192039_O());
        if (listeners != null) {
            listeners.trigger(action);
        }
    }
    
    static {
        ID = new ResourceLocation("vampirism", "vampire_action");
    }
    
    public enum Action
    {
        SNIPED_IN_BAT, 
        POISONOUS_BITE, 
        PERFORM_RITUAL_INFUSION, 
        BAT, 
        SUCK_BLOOD, 
        NONE;
    }
    
    static class Instance extends AbstractCriterionInstance
    {
        @Nonnull
        private final Action action;
        
        Instance(@Nonnull final Action action) {
            super(VampireActionTrigger.ID);
            this.action = action;
        }
        
        boolean trigger(final Action action) {
            return this.action == action;
        }
    }
    
    static class Listeners extends GenericListeners<Instance>
    {
        Listeners(final PlayerAdvancements playerAdvancementsIn) {
            super(playerAdvancementsIn);
        }
        
        void trigger(final Action action) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.playerListeners) {
                if (((Instance)listener.func_192158_a()).trigger(action)) {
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
