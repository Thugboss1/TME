// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftblib")
public class FTBLibEventHandler
{
    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.player.field_70173_aa % 5 == 2 && event.player instanceof EntityPlayerMP) {
            final byte opState = event.player.getEntityData().func_74771_c("FTBLibOP");
            final byte newOpState = (byte)(ServerUtils.isOP((EntityPlayerMP)event.player) ? 2 : 1);
            if (opState != newOpState) {
                event.player.getEntityData().func_74774_a("FTBLibOP", newOpState);
                Universe.get().clearCache();
            }
        }
    }
}
