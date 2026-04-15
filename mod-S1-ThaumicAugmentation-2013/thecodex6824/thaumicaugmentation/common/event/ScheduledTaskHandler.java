// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import thecodex6824.thaumicaugmentation.common.util.ISchedulableTask;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class ScheduledTaskHandler
{
    private static final Object2IntOpenHashMap<ISchedulableTask> TEMP;
    private static final Object2IntOpenHashMap<ISchedulableTask> ENTRIES;
    private static boolean iterating;
    
    public static void registerTask(final ISchedulableTask task, final int delay) {
        if (!ScheduledTaskHandler.iterating) {
            ScheduledTaskHandler.ENTRIES.put((Object)task, delay);
        }
        else {
            ScheduledTaskHandler.TEMP.put((Object)task, delay);
        }
    }
    
    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !ScheduledTaskHandler.ENTRIES.isEmpty()) {
            ScheduledTaskHandler.iterating = true;
            final Iterator<Object2IntMap.Entry<ISchedulableTask>> iterator = (Iterator<Object2IntMap.Entry<ISchedulableTask>>)ScheduledTaskHandler.ENTRIES.object2IntEntrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<ISchedulableTask, Integer> task = (Map.Entry)iterator.next();
                if (task.getValue() == 0) {
                    task.getKey().execute();
                    iterator.remove();
                }
                else {
                    ScheduledTaskHandler.ENTRIES.addTo((Object)task.getKey(), -1);
                }
            }
            if (!ScheduledTaskHandler.TEMP.isEmpty()) {
                ScheduledTaskHandler.ENTRIES.putAll((Map)ScheduledTaskHandler.TEMP);
                ScheduledTaskHandler.TEMP.clear();
            }
            ScheduledTaskHandler.iterating = false;
        }
    }
    
    static {
        TEMP = new Object2IntOpenHashMap();
        ENTRIES = new Object2IntOpenHashMap();
        ScheduledTaskHandler.iterating = false;
    }
}
