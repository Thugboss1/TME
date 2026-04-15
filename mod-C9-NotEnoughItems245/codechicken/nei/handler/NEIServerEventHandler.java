// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import codechicken.nei.PlayerSave;
import codechicken.nei.NEIServerConfig;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class NEIServerEventHandler
{
    @SubscribeEvent(priority = EventPriority.LOW)
    public void tickEvent(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START && event.player instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.player;
            final PlayerSave save = NEIServerConfig.getSaveForPlayer(player.func_70005_c_());
            if (save == null) {
                return;
            }
            save.updateOpChange();
            save.save();
        }
    }
}
