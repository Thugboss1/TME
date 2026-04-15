// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import mekanism.common.network.PacketFreeRunnerData;
import mekanism.common.network.PacketFlamethrowerData;
import mekanism.common.network.PacketScubaTankData;
import mekanism.common.network.PacketJetpackData;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.server.MinecraftServer;
import mekanism.common.security.SecurityData;
import java.util.UUID;
import mekanism.common.network.PacketSecurityUpdate;
import mekanism.common.network.PacketBoxBlacklist;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketConfigSync;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.common.MinecraftForge;

public class CommonPlayerTracker
{
    public CommonPlayerTracker() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onPlayerLoginEvent(final PlayerEvent.PlayerLoggedInEvent event) {
        final MinecraftServer server = event.player.func_184102_h();
        if (!event.player.field_70170_p.field_72995_K) {
            if (server == null || !server.func_71264_H()) {
                Mekanism.packetHandler.sendTo((IMessage)new PacketConfigSync.ConfigSyncMessage(MekanismConfig.local()), (EntityPlayerMP)event.player);
                Mekanism.logger.info("Sent config to '" + event.player.getDisplayNameString() + ".'");
            }
            Mekanism.packetHandler.sendTo((IMessage)new PacketBoxBlacklist.BoxBlacklistMessage(), (EntityPlayerMP)event.player);
            this.syncChangedData((EntityPlayerMP)event.player);
            Mekanism.packetHandler.sendTo((IMessage)new PacketSecurityUpdate.SecurityUpdateMessage(PacketSecurityUpdate.SecurityPacket.FULL, null, null), (EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public void onPlayerLogoutEvent(final PlayerEvent.PlayerLoggedOutEvent event) {
        Mekanism.playerState.clearPlayer(event.player.func_110124_au());
        Mekanism.freeRunnerOn.remove(event.player.func_110124_au());
    }
    
    @SubscribeEvent
    public void onPlayerDimChangedEvent(final PlayerEvent.PlayerChangedDimensionEvent event) {
        Mekanism.playerState.clearPlayer(event.player.func_110124_au());
        Mekanism.freeRunnerOn.remove(event.player.func_110124_au());
        if (!event.player.field_70170_p.field_72995_K) {
            this.syncChangedData((EntityPlayerMP)event.player);
        }
    }
    
    private void syncChangedData(final EntityPlayerMP player) {
        Mekanism.packetHandler.sendTo((IMessage)PacketJetpackData.JetpackDataMessage.FULL(Mekanism.playerState.getActiveJetpacks()), player);
        Mekanism.packetHandler.sendTo((IMessage)PacketScubaTankData.ScubaTankDataMessage.FULL(Mekanism.playerState.getActiveGasmasks()), player);
        Mekanism.packetHandler.sendTo((IMessage)PacketFlamethrowerData.FlamethrowerDataMessage.FULL(Mekanism.playerState.getActiveFlamethrowers()), player);
        Mekanism.packetHandler.sendTo((IMessage)new PacketFreeRunnerData.FreeRunnerDataMessage(PacketFreeRunnerData.FreeRunnerPacket.FULL, null, false), player);
    }
}
