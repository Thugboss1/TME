// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientPlayerTracker
{
    @SubscribeEvent
    public void onPlayerChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent event) {
        Mekanism.playerState.clearPlayer(event.player.func_110124_au());
        Mekanism.freeRunnerOn.remove(event.player.func_110124_au());
    }
}
