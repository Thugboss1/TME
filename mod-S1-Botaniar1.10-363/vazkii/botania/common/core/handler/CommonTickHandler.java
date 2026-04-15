// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.corporea.CorporeaHelper;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class CommonTickHandler
{
    private CommonTickHandler() {
    }
    
    @SubscribeEvent
    public static void onTick(final TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            CorporeaHelper.clearCache();
        }
    }
}
