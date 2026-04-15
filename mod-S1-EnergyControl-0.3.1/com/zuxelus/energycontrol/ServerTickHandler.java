// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol;

import java.util.Iterator;
import com.zuxelus.energycontrol.websockets.SocketClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.zuxelus.energycontrol.network.PacketOreHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.zuxelus.energycontrol.network.PacketAlarm;
import com.zuxelus.energycontrol.network.NetworkHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import java.util.HashMap;
import com.google.gson.JsonObject;
import java.util.Map;

public class ServerTickHandler
{
    public static final ServerTickHandler instance;
    public Map<String, JsonObject> cards;
    public int updateTicker;
    
    public ServerTickHandler() {
        this.cards = new HashMap<String, JsonObject>();
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        EnergyControl.instance.screenManager.clearWorld(event.getWorld());
    }
    
    @SubscribeEvent
    public void onPlayerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EnergyControl.altPressed.put(event.player, false);
        NetworkHelper.network.sendTo((IMessage)new PacketAlarm(EnergyControlConfig.howlerAlarmRange, EnergyControlConfig.allowedAlarms), (EntityPlayerMP)event.player);
        if (EnergyControl.oreHelper != null) {
            NetworkHelper.network.sendTo((IMessage)new PacketOreHelper(EnergyControl.oreHelper), (EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && EnergyControlConfig.webSocket.wsEnabled && this.updateTicker-- < 0) {
            this.updateTicker = EnergyControlConfig.webSocket.wsRefreshRate - 1;
            if (!this.cards.isEmpty()) {
                final JsonObject json = new JsonObject();
                json.addProperty("id", EnergyControlConfig.webSocket.wsServerID);
                final JsonArray array = new JsonArray();
                for (final Map.Entry<String, JsonObject> card : this.cards.entrySet()) {
                    array.add((JsonElement)card.getValue());
                }
                json.add("cards", (JsonElement)array);
                SocketClient.sendMessage(json.toString());
                this.cards.clear();
            }
        }
    }
    
    static {
        instance = new ServerTickHandler();
    }
}
