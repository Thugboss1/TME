// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.stats;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.HashMap;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class AppEngAdvancementTrigger implements ICriterionTrigger<Instance>, IAdvancementTrigger
{
    private final ResourceLocation ID;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public AppEngAdvancementTrigger(final String parString) {
        this.listeners = new HashMap<PlayerAdvancements, Listeners>();
        this.ID = new ResourceLocation("appliedenergistics2", parString);
    }
    
    public ResourceLocation func_192163_a() {
        return this.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners l = this.listeners.get(playerAdvancementsIn);
        if (l == null) {
            l = new Listeners(playerAdvancementsIn);
            this.listeners.put(playerAdvancementsIn, l);
        }
        l.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners l = this.listeners.get(playerAdvancementsIn);
        if (l != null) {
            l.remove(listener);
            if (l.isEmpty()) {
                this.listeners.remove(playerAdvancementsIn);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listeners.remove(playerAdvancementsIn);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        return new Instance(this.func_192163_a());
    }
    
    public void trigger(final EntityPlayerMP parPlayer) {
        final Listeners l = this.listeners.get(parPlayer.func_192039_O());
        if (l != null) {
            l.trigger(parPlayer);
        }
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        public Instance(final ResourceLocation parID) {
            super(parID);
        }
        
        public boolean test() {
            return true;
        }
    }
    
    static class Listeners
    {
        private final PlayerAdvancements playerAdvancements;
        private final Set<ICriterionTrigger.Listener<Instance>> listeners;
        
        Listeners(final PlayerAdvancements playerAdvancementsIn) {
            this.listeners = new HashSet<ICriterionTrigger.Listener<Instance>>();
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
        
        public void trigger(final EntityPlayerMP player) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                if (((Instance)listener.func_192158_a()).test()) {
                    if (list == null) {
                        list = new ArrayList<ICriterionTrigger.Listener<Instance>>();
                    }
                    list.add(listener);
                }
            }
            if (list != null) {
                for (final ICriterionTrigger.Listener<Instance> l : list) {
                    l.func_192159_a(this.playerAdvancements);
                }
            }
        }
    }
}
