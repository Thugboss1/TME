// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.server.MinecraftServer;
import noppes.npcs.controllers.SyncController;
import noppes.npcs.client.AnalyticsTracking;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.Iterator;
import java.util.ArrayList;
import noppes.npcs.entity.data.DataScenes;
import noppes.npcs.controllers.MassBlockController;
import noppes.npcs.controllers.SchematicController;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ServerTickHandler
{
    public int ticks;
    
    public ServerTickHandler() {
        this.ticks = 0;
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.PlayerTickEvent event) {
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.START) {
            return;
        }
        final EntityPlayer player = event.player;
        final PlayerData data = PlayerData.get(player);
        if (data.updateClient) {
            Server.sendData((EntityPlayerMP)player, EnumPacketClient.SYNC_END, 8, data.getSyncNBT());
            data.updateClient = false;
        }
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.WorldTickEvent event) {
        if (event.side == Side.SERVER && event.phase == TickEvent.Phase.START) {
            NPCSpawning.findChunksForSpawning((WorldServer)event.world);
        }
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.side == Side.SERVER && event.phase == TickEvent.Phase.START && this.ticks++ >= 20) {
            SchematicController.Instance.updateBuilding();
            MassBlockController.Update();
            this.ticks = 0;
            for (final DataScenes.SceneState state : DataScenes.StartedScenes.values()) {
                if (!state.paused) {
                    final DataScenes.SceneState sceneState = state;
                    ++sceneState.ticks;
                }
            }
            for (final DataScenes.SceneContainer entry : DataScenes.ScenesToRun) {
                entry.update();
            }
            DataScenes.ScenesToRun = new ArrayList<DataScenes.SceneContainer>();
        }
    }
    
    @SubscribeEvent
    public void playerLogin(final PlayerEvent.PlayerLoggedInEvent event) {
        final MinecraftServer server = event.player.func_184102_h();
        if (server.func_70002_Q()) {
            String serverName = null;
            if (server.func_71262_S()) {
                serverName = "server";
            }
            else {
                serverName = (((IntegratedServer)server).func_71344_c() ? "lan" : "local");
            }
            AnalyticsTracking.sendData(event.player, "join", serverName);
        }
        SyncController.syncPlayer((EntityPlayerMP)event.player);
    }
}
