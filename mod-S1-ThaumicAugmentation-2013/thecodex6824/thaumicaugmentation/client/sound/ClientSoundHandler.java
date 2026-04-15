// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.sound;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.EnumHelperClient;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.client.audio.MusicTicker;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber({ Side.CLIENT })
public class ClientSoundHandler
{
    public static MusicTicker.MusicType EMPTINESS_MUSIC_NOOP;
    private static EmptinessSoundTicker emptinessSound;
    
    public static void init() {
        if (!TAConfig.disableEmptiness.getValue()) {
            ClientSoundHandler.EMPTINESS_MUSIC_NOOP = EnumHelperClient.addMusicType("thaumicaugmentation:emptiness_music_noop", TASounds.EMPTINESS_AMBIENCE, 2147483646, Integer.MAX_VALUE);
        }
    }
    
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        if (!TAConfig.disableEmptiness.getValue() && event.phase == TickEvent.Phase.START) {
            if (ClientSoundHandler.emptinessSound == null) {
                ClientSoundHandler.emptinessSound = new EmptinessSoundTicker(Minecraft.func_71410_x());
            }
            ClientSoundHandler.emptinessSound.func_73660_a();
        }
    }
    
    static {
        ClientSoundHandler.emptinessSound = null;
    }
}
