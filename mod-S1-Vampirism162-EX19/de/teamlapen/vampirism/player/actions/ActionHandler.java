// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.actions;

import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.nbt.NBTBase;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.Collection;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import de.teamlapen.vampirism.core.VampirismRegistries;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public class ActionHandler<T extends IFactionPlayer> implements IActionHandler<T>
{
    private static final String TAG = "ActionHandler";
    private final Object2IntMap<ResourceLocation> cooldownTimers;
    private final Object2IntMap<ResourceLocation> activeTimers;
    private final T player;
    private final List<IAction> unlockedActions;
    private boolean dirty;
    
    public ActionHandler(final T player) {
        this.unlockedActions = new ArrayList<IAction>();
        this.dirty = false;
        this.player = player;
        final List<IAction> actions = VampirismAPI.actionManager().getActionsForFaction(player.getFaction());
        this.cooldownTimers = (Object2IntMap<ResourceLocation>)new Object2IntOpenHashMap(actions.size(), 0.9f);
        this.activeTimers = (Object2IntMap<ResourceLocation>)new Object2IntOpenHashMap(actions.size(), 0.9f);
    }
    
    @Override
    public void deactivateAllActions() {
        for (final ResourceLocation r : this.activeTimers.keySet()) {
            final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue(r);
            assert action != null;
            final int cooldown = action.getCooldown();
            this.cooldownTimers.put((Object)r, cooldown);
            action.onDeactivated(this.player);
        }
    }
    
    @Override
    public List<IAction> getAvailableActions() {
        final ArrayList<IAction> actions = new ArrayList<IAction>();
        for (final IAction action : this.unlockedActions) {
            if (action.canUse(this.player) == IAction.PERM.ALLOWED) {
                actions.add(action);
            }
        }
        return actions;
    }
    
    @Override
    public float getPercentageForAction(@Nonnull final IAction action) {
        if (this.activeTimers.containsKey((Object)action.getRegistryName())) {
            return (int)this.activeTimers.get((Object)action.getRegistryName()) / (float)((ILastingAction)action).getDuration(this.player.getLevel());
        }
        if (this.cooldownTimers.containsKey((Object)action.getRegistryName())) {
            return -(int)this.cooldownTimers.get((Object)action.getRegistryName()) / (float)action.getCooldown();
        }
        return 0.0f;
    }
    
    @Override
    public boolean isActionActive(@Nonnull final ILastingAction action) {
        return this.activeTimers.containsKey((Object)action.getRegistryName());
    }
    
    @Override
    public boolean isActionActive(final ResourceLocation id) {
        return this.activeTimers.containsKey((Object)id);
    }
    
    @Override
    public boolean isActionUnlocked(final IAction action) {
        return this.unlockedActions.contains(action);
    }
    
    public void loadFromNbt(final NBTTagCompound nbt) {
        this.activeTimers.clear();
        this.cooldownTimers.clear();
        if (nbt.func_74764_b("actions_active")) {
            this.loadTimerMapFromNBT(nbt.func_74775_l("actions_active"), this.activeTimers);
        }
        if (nbt.func_74764_b("actions_cooldown")) {
            this.loadTimerMapFromNBT(nbt.func_74775_l("actions_cooldown"), this.cooldownTimers);
        }
    }
    
    public void onActionsReactivated() {
        if (!this.player.isRemote()) {
            for (final ResourceLocation id : this.activeTimers.keySet()) {
                final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue(id);
                assert action != null;
                action.onReActivated(this.player);
            }
        }
    }
    
    public void readUpdateFromServer(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("actions_active")) {
            final NBTTagCompound active = nbt.func_74775_l("actions_active");
            final ObjectIterator<Object2IntMap.Entry<ResourceLocation>> it = (ObjectIterator<Object2IntMap.Entry<ResourceLocation>>)this.activeTimers.object2IntEntrySet().iterator();
            while (it.hasNext()) {
                final Object2IntMap.Entry<ResourceLocation> client_active = (Object2IntMap.Entry<ResourceLocation>)it.next();
                final String key = ((ResourceLocation)client_active.getKey()).toString();
                if (active.func_74764_b(key)) {
                    client_active.setValue(active.func_74762_e(key));
                    nbt.func_82580_o(key);
                }
                else {
                    final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue((ResourceLocation)client_active.getKey());
                    assert action != null;
                    action.onDeactivated(this.player);
                    it.remove();
                }
            }
            for (final String key2 : active.func_150296_c()) {
                final ResourceLocation id = new ResourceLocation(key2);
                final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue(id);
                if (action == null) {
                    VampirismMod.log.e("ActionHandler", "Action %s is not available client side", key2);
                }
                else {
                    action.onActivatedClient(this.player);
                    this.activeTimers.put((Object)id, active.func_74762_e(key2));
                }
            }
        }
        if (nbt.func_74764_b("actions_cooldown")) {
            this.cooldownTimers.clear();
            this.loadTimerMapFromNBT(nbt.func_74775_l("actions_cooldown"), this.cooldownTimers);
        }
    }
    
    @Override
    public void relockActions(final Collection<IAction> actions) {
        this.unlockedActions.removeAll(actions);
        for (final IAction action : actions) {
            if (action instanceof ILastingAction && this.isActionActive((ILastingAction)action)) {
                this.toggleAction(action);
            }
        }
    }
    
    @Override
    public void resetTimers() {
        for (final ResourceLocation id : this.activeTimers.keySet()) {
            final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue(id);
            assert action != null;
            action.onDeactivated(this.player);
        }
        this.activeTimers.clear();
        this.cooldownTimers.clear();
        this.dirty = true;
    }
    
    public void saveToNbt(final NBTTagCompound nbt) {
        nbt.func_74782_a("actions_active", (NBTBase)this.writeTimersToNBT((ObjectSet<Object2IntMap.Entry<ResourceLocation>>)this.activeTimers.object2IntEntrySet()));
        nbt.func_74782_a("actions_cooldown", (NBTBase)this.writeTimersToNBT((ObjectSet<Object2IntMap.Entry<ResourceLocation>>)this.cooldownTimers.object2IntEntrySet()));
    }
    
    @Override
    public IAction.PERM toggleAction(final IAction action) {
        final ResourceLocation id = action.getRegistryName();
        if (this.activeTimers.containsKey((Object)id)) {
            int cooldown = action.getCooldown();
            if (((ILastingAction)action).allowReducedCooldown()) {
                cooldown -= (int)this.activeTimers.get((Object)id);
            }
            ((ILastingAction)action).onDeactivated(this.player);
            this.activeTimers.remove((Object)id);
            this.cooldownTimers.put((Object)id, Math.max(cooldown, 1));
            this.dirty = true;
            return IAction.PERM.ALLOWED;
        }
        if (this.cooldownTimers.containsKey((Object)id)) {
            return IAction.PERM.COOLDOWN;
        }
        if (!this.isActionUnlocked(action)) {
            return IAction.PERM.NOT_UNLOCKED;
        }
        if (!this.isActionAllowedPermission(action)) {
            return IAction.PERM.DISALLOWED;
        }
        final IAction.PERM r = action.canUse(this.player);
        if (r == IAction.PERM.ALLOWED) {
            if (action.onActivated(this.player)) {
                if (action instanceof ILastingAction) {
                    this.activeTimers.put((Object)id, ((ILastingAction)action).getDuration(this.player.getLevel()));
                }
                else {
                    this.cooldownTimers.put((Object)id, action.getCooldown());
                }
                this.dirty = true;
            }
            return IAction.PERM.ALLOWED;
        }
        return r;
    }
    
    @Override
    public void unlockActions(final Collection<IAction> actions) {
        for (final IAction action : actions) {
            if (!VampirismRegistries.ACTIONS.containsValue((IForgeRegistryEntry)action)) {
                throw new ActionNotRegisteredException(action);
            }
        }
        this.unlockedActions.addAll(actions);
    }
    
    private boolean isActionAllowedPermission(final IAction action) {
        final ResourceLocation id = action.getRegistryName();
        return this.player.getRepresentingEntity().field_70170_p.field_72995_K || PermissionAPI.hasPermission(this.player.getRepresentingPlayer(), "vampirism.action." + id.func_110624_b() + "." + id.func_110623_a());
    }
    
    public boolean updateActions() {
        Iterator<Object2IntMap.Entry<ResourceLocation>> it = (Iterator<Object2IntMap.Entry<ResourceLocation>>)this.cooldownTimers.object2IntEntrySet().iterator();
        while (it.hasNext()) {
            final Object2IntMap.Entry<ResourceLocation> entry = it.next();
            final int value = entry.getIntValue();
            if (value <= 1) {
                it.remove();
            }
            else {
                entry.setValue(value - 1);
            }
        }
        it = (Iterator<Object2IntMap.Entry<ResourceLocation>>)this.activeTimers.object2IntEntrySet().iterator();
        while (it.hasNext()) {
            final Object2IntMap.Entry<ResourceLocation> entry = it.next();
            final int newtimer = entry.getIntValue() - 1;
            final ILastingAction<T> action = (ILastingAction<T>)VampirismRegistries.ACTIONS.getValue((ResourceLocation)entry.getKey());
            assert action != null;
            if (newtimer == 0) {
                action.onDeactivated(this.player);
                this.cooldownTimers.put(entry.getKey(), action.getCooldown());
                it.remove();
                this.dirty = true;
            }
            else if (action.onUpdate(this.player)) {
                entry.setValue(1);
            }
            else {
                entry.setValue(newtimer);
            }
        }
        if (this.dirty) {
            this.dirty = false;
            return true;
        }
        return false;
    }
    
    public void writeUpdateForClient(final NBTTagCompound nbt) {
        nbt.func_74782_a("actions_active", (NBTBase)this.writeTimersToNBT((ObjectSet<Object2IntMap.Entry<ResourceLocation>>)this.activeTimers.object2IntEntrySet()));
        nbt.func_74782_a("actions_cooldown", (NBTBase)this.writeTimersToNBT((ObjectSet<Object2IntMap.Entry<ResourceLocation>>)this.cooldownTimers.object2IntEntrySet()));
    }
    
    private void loadTimerMapFromNBT(final NBTTagCompound nbt, final Object2IntMap<ResourceLocation> map) {
        for (final String key : nbt.func_150296_c()) {
            final ResourceLocation id = new ResourceLocation(key);
            final IAction action = (IAction)VampirismRegistries.ACTIONS.getValue(id);
            if (action == null) {
                VampirismMod.log.w("ActionHandler", "Did not find action with key %s", key);
            }
            else {
                map.put((Object)id, nbt.func_74762_e(key));
            }
        }
    }
    
    private NBTTagCompound writeTimersToNBT(final ObjectSet<Object2IntMap.Entry<ResourceLocation>> set) {
        final NBTTagCompound nbt = new NBTTagCompound();
        for (final Object2IntMap.Entry<ResourceLocation> entry : set) {
            nbt.func_74768_a(((ResourceLocation)entry.getKey()).toString(), entry.getIntValue());
        }
        return nbt;
    }
    
    public static class ActionNotRegisteredException extends RuntimeException
    {
        public ActionNotRegisteredException(final String name) {
            super("Action " + name + " is not registered. You cannot use it otherwise");
        }
        
        public ActionNotRegisteredException(final IAction action) {
            this(action.toString());
        }
    }
}
