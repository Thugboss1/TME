// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.net.InetSocketAddress;
import mekanism.common.Mekanism;
import mekanism.client.voice.VoiceClient;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientConnectionHandler
{
    @SubscribeEvent
    public void onConnection(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        if (MekanismConfig.current().general.voiceServerEnabled.val()) {
            if (event.isLocal()) {
                try {
                    (MekanismClient.voiceClient = new VoiceClient("127.0.0.1")).start();
                }
                catch (final Throwable e) {
                    Mekanism.logger.error("Unable to establish VoiceClient on local connection.", e);
                }
            }
            else {
                try {
                    MekanismClient.voiceClient = new VoiceClient(((InetSocketAddress)event.getManager().func_74430_c()).getHostString());
                }
                catch (final Throwable e) {
                    Mekanism.logger.error("Unable to establish VoiceClient on remote connection.", e);
                }
            }
        }
    }
}
