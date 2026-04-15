// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.handlers;

import net.minecraftforge.fml.common.network.handshake.NetworkDispatcher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Map;
import mcp.mobius.waila.network.MessageServerPing;
import mcp.mobius.waila.Waila;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "waila")
public class NetworkHandler
{
    @SubscribeEvent
    public static void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        Waila.LOGGER.info(String.format("Player %s connected. Sending ping", event.player));
        Waila.NETWORK_WRAPPER.sendTo((IMessage)new MessageServerPing(null), (EntityPlayerMP)event.player);
    }
    
    private static boolean hasWaila(final EntityPlayer player) {
        return NetworkDispatcher.get(((EntityPlayerMP)player).field_71135_a.func_147362_b()).getModList().containsKey("waila");
    }
}
