// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import java.util.HashMap;
import java.util.Iterator;
import mekanism.common.base.IModule;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import mekanism.api.MekanismAPI;
import mekanism.client.render.obj.TransmitterModel;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketKey;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import mekanism.client.voice.VoiceClient;
import mekanism.common.security.SecurityData;
import java.util.UUID;
import java.util.Map;
import mekanism.common.Mekanism;

public class MekanismClient extends Mekanism
{
    public static Map<UUID, SecurityData> clientSecurityMap;
    public static Map<UUID, String> clientUUIDMap;
    public static VoiceClient voiceClient;
    public static long ticksPassed;
    
    public static void updateKey(final KeyBinding key, final int type) {
        final boolean down = Minecraft.func_71410_x().field_71462_r == null && key.func_151470_d();
        if (down != MekanismClient.keyMap.has((EntityPlayer)Minecraft.func_71410_x().field_71439_g, type)) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketKey.KeyMessage(type, down));
            MekanismClient.keyMap.update((EntityPlayer)Minecraft.func_71410_x().field_71439_g, type, down);
        }
    }
    
    public static void reset() {
        MekanismClient.clientSecurityMap.clear();
        MekanismClient.clientUUIDMap.clear();
        if (MekanismConfig.current().general.voiceServerEnabled.val() && MekanismClient.voiceClient != null) {
            MekanismClient.voiceClient.disconnect();
            MekanismClient.voiceClient = null;
        }
        ClientTickHandler.tickingSet.clear();
        ClientTickHandler.portableTeleports.clear();
        TransmitterModel.clearCache();
        MekanismAPI.getBoxIgnore().clear();
        MekanismAPI.getBoxModIgnore().clear();
        MinecraftForge.EVENT_BUS.post((Event)new MekanismAPI.BoxBlacklistEvent());
        Mekanism.playerState.clear();
        Mekanism.activeVibrators.clear();
        Mekanism.freeRunnerOn.clear();
        SynchronizedBoilerData.clientHotMap.clear();
        MekanismConfig.setSyncedConfig(null);
        Mekanism.proxy.onConfigSync(false);
        for (final IModule module : Mekanism.modulesLoaded) {
            module.resetClient();
        }
    }
    
    static {
        MekanismClient.clientSecurityMap = new HashMap<UUID, SecurityData>();
        MekanismClient.clientUUIDMap = new HashMap<UUID, String>();
        MekanismClient.ticksPassed = 0L;
    }
}
