// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayerMP;
import com.zeitheron.hammercore.event.PlayerLoadReadyEvent;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.transport.NetTransport;
import com.zeitheron.hammercore.net.internal.PacketUpdateDirtyVariables;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class VariableManager
{
    static final List<IVariable<?>> VARIABLES;
    static final Map<ResourceLocation, IVariable<?>> DIRTY_VARS;
    
    private VariableManager() {
        throw new AssertionError((Object)("No " + this.getClass().getName() + " instances for you!"));
    }
    
    public static <T> IVariable<T> getVariable(final ResourceLocation id) {
        for (int i = 0; i < VariableManager.VARIABLES.size(); ++i) {
            if (VariableManager.VARIABLES.get(i).getId().equals((Object)id)) {
                return Cast.cast(VariableManager.VARIABLES.get(i));
            }
        }
        return null;
    }
    
    public static void registerVariable(final IVariable<?> var) {
        if (VariableManager.VARIABLES.contains(var) || getVariable(var.getId()) != null) {
            return;
        }
        VariableManager.VARIABLES.add(var);
    }
    
    @SubscribeEvent
    public static void serverTick(final TickEvent.ServerTickEvent evt) {
        updateManager();
    }
    
    static void updateManager() {
        VariableManager.DIRTY_VARS.clear();
        for (int i = 0; i < VariableManager.VARIABLES.size(); ++i) {
            final IVariable<?> var = VariableManager.VARIABLES.get(i);
            if (var.hasChanged()) {
                VariableManager.DIRTY_VARS.put(var.getId(), var);
                var.setNotChanged();
            }
        }
        if (!VariableManager.DIRTY_VARS.isEmpty()) {
            NetTransport.wrap(new PacketUpdateDirtyVariables(VariableManager.DIRTY_VARS)).sendToAll();
        }
    }
    
    @SubscribeEvent
    public static void playerJoin(final PlayerLoadReadyEvent evt) {
        sendVarsTo(evt.playerMP);
    }
    
    public static void sendVarsTo(final EntityPlayerMP mp) {
        VariableManager.DIRTY_VARS.clear();
        for (int i = 0; i < VariableManager.VARIABLES.size(); ++i) {
            final IVariable<?> var = VariableManager.VARIABLES.get(i);
            VariableManager.DIRTY_VARS.put(var.getId(), var);
            var.setNotChanged();
        }
        if (!VariableManager.DIRTY_VARS.isEmpty()) {
            NetTransport.wrap(new PacketUpdateDirtyVariables(VariableManager.DIRTY_VARS)).sendTo(mp);
        }
    }
    
    static {
        VARIABLES = new ArrayList<IVariable<?>>();
        DIRTY_VARS = new HashMap<ResourceLocation, IVariable<?>>();
    }
}
