// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.version;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class AdaptorNotifier
{
    private static boolean triedToWarnPlayer;
    
    private AdaptorNotifier() {
    }
    
    @SubscribeEvent
    public static void onTick(final TickEvent.ClientTickEvent event) {
        if (!AdaptorNotifier.triedToWarnPlayer && Minecraft.func_71410_x().field_71439_g != null) {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            ConfigHandler.adaptor.tellChanges(player);
            AdaptorNotifier.triedToWarnPlayer = true;
        }
    }
}
