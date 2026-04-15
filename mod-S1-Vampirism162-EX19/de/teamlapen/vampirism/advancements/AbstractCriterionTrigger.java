// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.advancements;

import com.google.common.collect.Sets;
import java.util.Set;
import com.google.common.collect.Maps;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Map;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.ICriterionInstance;

public abstract class AbstractCriterionTrigger<T extends ICriterionInstance> implements ICriterionTrigger<T>
{
    protected final Map<PlayerAdvancements, GenericListeners<T>> listenersForPlayers;
    private final ResourceLocation id;
    private final Function<PlayerAdvancements, GenericListeners<T>> listenerConstructor;
    
    public AbstractCriterionTrigger(final ResourceLocation id, final Function<PlayerAdvancements, GenericListeners<T>> listenerConstructor) {
        this.listenersForPlayers = Maps.newHashMap();
        this.id = id;
        this.listenerConstructor = listenerConstructor;
    }
    
    public void func_192165_a(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<T> listener) {
        GenericListeners listeners = this.listenersForPlayers.get(playerAdvancementsIn);
        if (listeners == null) {
            listeners = this.listenerConstructor.apply(playerAdvancementsIn);
            this.listenersForPlayers.put(playerAdvancementsIn, listeners);
        }
        listeners.add(listener);
    }
    
    public ResourceLocation func_192163_a() {
        return this.id;
    }
    
    public void func_192167_a(final PlayerAdvancements playerAdvancementsIn) {
        this.listenersForPlayers.remove(playerAdvancementsIn);
    }
    
    public void func_192164_b(final PlayerAdvancements playerAdvancementsIn, final ICriterionTrigger.Listener<T> listener) {
        final GenericListeners listeners = this.listenersForPlayers.get(playerAdvancementsIn);
        if (listeners != null) {
            listeners.remove(listener);
            if (listeners.isEmpty()) {
                this.listenersForPlayers.remove(playerAdvancementsIn);
            }
        }
    }
    
    protected abstract static class GenericListeners<T extends ICriterionInstance>
    {
        protected final PlayerAdvancements playerAdvancements;
        protected final Set<ICriterionTrigger.Listener<T>> playerListeners;
        
        public GenericListeners(final PlayerAdvancements playerAdvancementsIn) {
            this.playerListeners = Sets.newHashSet();
            this.playerAdvancements = playerAdvancementsIn;
        }
        
        public void add(final ICriterionTrigger.Listener<T> listener) {
            this.playerListeners.add(listener);
        }
        
        public boolean isEmpty() {
            return this.playerListeners.isEmpty();
        }
        
        public void remove(final ICriterionTrigger.Listener<T> listener) {
            this.playerListeners.remove(listener);
        }
    }
}
