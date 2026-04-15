// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class SleepingHandler
{
    private SleepingHandler() {
    }
    
    @SubscribeEvent
    public static void trySleep(final PlayerSleepInBedEvent event) {
        final World world = event.getEntityPlayer().field_70170_p;
        for (final EntityDoppleganger guardian : world.func_175644_a((Class)EntityDoppleganger.class, e -> true)) {
            if (guardian.getPlayersAround().contains(event.getEntityPlayer())) {
                event.setResult(EntityPlayer.SleepResult.NOT_SAFE);
            }
        }
    }
}
