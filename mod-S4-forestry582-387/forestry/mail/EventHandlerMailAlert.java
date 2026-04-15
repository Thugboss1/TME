// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.api.mail.IMailAddress;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketPOBoxInfoResponse;
import forestry.api.mail.PostManager;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.mail.gui.GuiMailboxInfo;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class EventHandlerMailAlert
{
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onRenderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END && Minecraft.func_71410_x().field_71441_e != null && GuiMailboxInfo.instance.hasPOBoxInfo()) {
            GuiMailboxInfo.instance.render();
        }
    }
    
    @SubscribeEvent
    public void handlePlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.player;
        final IMailAddress address = PostManager.postRegistry.getMailAddress(player.func_146103_bH());
        final POBox pobox = PostRegistry.getOrCreatePOBox(player.field_70170_p, address);
        final PacketPOBoxInfoResponse packet = new PacketPOBoxInfoResponse(pobox.getPOBoxInfo());
        NetworkUtil.sendToPlayer(packet, player);
    }
}
