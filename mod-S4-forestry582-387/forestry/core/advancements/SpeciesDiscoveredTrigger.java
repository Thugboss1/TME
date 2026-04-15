// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.advancements;

import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.advancements.critereon.AbstractCriterionInstance;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.api.genetics.IAllele;
import com.google.gson.JsonSyntaxException;
import forestry.api.genetics.AlleleManager;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.common.collect.Maps;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.ICriterionTrigger;

public class SpeciesDiscoveredTrigger implements ICriterionTrigger<Instance>
{
    private static final ResourceLocation ID;
    public static final SpeciesDiscoveredTrigger INSTANCE;
    private final Map<PlayerAdvancements, Listeners> listeners;
    
    public SpeciesDiscoveredTrigger() {
        this.listeners = Maps.newHashMap();
    }
    
    public ResourceLocation func_192163_a() {
        return SpeciesDiscoveredTrigger.ID;
    }
    
    public void func_192165_a(final PlayerAdvancements advancements, final ICriterionTrigger.Listener<Instance> listener) {
        Listeners listeners = this.listeners.get(advancements);
        if (listeners == null) {
            listeners = new Listeners(advancements);
            this.listeners.put(advancements, listeners);
        }
        listeners.add(listener);
    }
    
    public void func_192164_b(final PlayerAdvancements advancements, final ICriterionTrigger.Listener<Instance> listener) {
        final Listeners listeners = this.listeners.get(advancements);
        if (listeners != null) {
            listeners.remove(listener);
            if (listeners.isEmpty()) {
                this.listeners.remove(advancements);
            }
        }
    }
    
    public void func_192167_a(final PlayerAdvancements advancements) {
        this.listeners.remove(advancements);
    }
    
    public Instance deserializeInstance(final JsonObject json, final JsonDeserializationContext context) {
        final String uid = JsonUtils.func_151200_h(json, "uid");
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(uid);
        if (allele == null) {
            throw new JsonSyntaxException("Unknown allele '" + uid + "'");
        }
        return new Instance(allele);
    }
    
    public void trigger(final EntityPlayerMP player, final IAllele allele) {
        final Listeners listeners = this.listeners.get(player.func_192039_O());
        if (listeners != null) {
            listeners.trigger(allele);
        }
    }
    
    static {
        ID = new ResourceLocation("forestry", "species_discovered");
        INSTANCE = new SpeciesDiscoveredTrigger();
    }
    
    public static class Instance extends AbstractCriterionInstance
    {
        private final IAllele allele;
        
        public Instance(final IAllele allele) {
            super(SpeciesDiscoveredTrigger.ID);
            this.allele = allele;
        }
        
        public boolean test(final IAllele allele) {
            return this.allele == allele;
        }
    }
    
    private static class Listeners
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
        
        public void trigger(final IAllele allele) {
            List<ICriterionTrigger.Listener<Instance>> list = null;
            for (final ICriterionTrigger.Listener<Instance> listener : this.listeners) {
                final Instance instance = (Instance)listener.func_192158_a();
                if (instance.test(allele)) {
                    if (list == null) {
                        list = Lists.newArrayList();
                    }
                    list.add(listener);
                }
            }
            if (list != null) {
                for (final ICriterionTrigger.Listener<Instance> listener : list) {
                    listener.func_192159_a(this.playerAdvancements);
                }
            }
        }
    }
}
