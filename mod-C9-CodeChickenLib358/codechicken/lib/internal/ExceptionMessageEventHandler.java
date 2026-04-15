// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal;

import java.util.HashSet;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.concurrent.TimeUnit;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "codechickenlib")
public class ExceptionMessageEventHandler
{
    public static Set<String> exceptionMessageCache;
    private static long lastExceptionClear;
    
    @SubscribeEvent
    public static void clientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final long time = System.nanoTime();
            if (TimeUnit.NANOSECONDS.toSeconds(time - ExceptionMessageEventHandler.lastExceptionClear) > 5L) {
                ExceptionMessageEventHandler.lastExceptionClear = time;
                ExceptionMessageEventHandler.exceptionMessageCache.clear();
            }
        }
    }
    
    static {
        ExceptionMessageEventHandler.exceptionMessageCache = new HashSet<String>();
    }
}
