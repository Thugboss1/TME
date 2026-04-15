// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal;

import java.util.HashSet;
import org.apache.logging.log4j.LogManager;
import codechicken.lib.CodeChickenLib;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.logging.log4j.Level;
import java.util.Set;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "codechickenlib")
public class CCLLog
{
    public static Logger logger;
    private static final Set<String> stackTraces;
    private static final Set<String> tickMessages;
    
    public static void log(final Level logLevel, final Object object) {
        CCLLog.logger.log(logLevel, String.valueOf(object));
    }
    
    public static void log(final Level logLevel, final String format, final Object... objects) {
        CCLLog.logger.log(logLevel, String.format(format, objects));
    }
    
    public static void log(final Level logLevel, final Throwable throwable, final Object object) {
        CCLLog.logger.log(logLevel, String.valueOf(object), throwable);
    }
    
    public static void log(final Level logLevel, final Throwable throwable, final String format, final Object... objects) {
        CCLLog.logger.log(logLevel, String.format(format, objects), throwable);
    }
    
    public static void big(final Level level, final String format, final Object... data) {
        big(level, 8, format, data);
    }
    
    public static void big(final Level level, final int lines, final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        log(level, (Object)"****************************************");
        log(level, "* " + format, data);
        for (int i = 2; i < lines && i < trace.length; ++i) {
            log(level, "*  at %s%s", trace[i].toString(), (i == lines - 1) ? "..." : "");
        }
        log(level, (Object)"****************************************");
    }
    
    public static synchronized void errorOnce(final Throwable t, final String identifier, final String format, final Object... data) {
        final StringWriter sw = new StringWriter();
        t.printStackTrace(new PrintWriter(sw));
        final String stackTrace = identifier + sw.toString();
        synchronized (CCLLog.stackTraces) {
            if (!CCLLog.stackTraces.contains(stackTrace)) {
                log(Level.ERROR, t, format, data);
                CCLLog.stackTraces.add(stackTrace);
            }
        }
    }
    
    public static synchronized void logOncePerTick(final Level level, final String format, final Object... data) {
        final String l = String.format(format, data);
        synchronized (CCLLog.tickMessages) {
            if (!CCLLog.tickMessages.contains(level + l)) {
                log(level, (Object)l);
                CCLLog.tickMessages.add(level + l);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTickEnd(final TickEvent.ClientTickEvent event) {
        onTickEnd((TickEvent)event);
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTickEnd(final TickEvent.ServerTickEvent event) {
        onTickEnd((TickEvent)event);
    }
    
    public static void onTickEnd(final TickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            if (CodeChickenLib.proxy.isClient()) {
                if (event.type == TickEvent.Type.CLIENT) {
                    synchronized (CCLLog.tickMessages) {
                        CCLLog.tickMessages.clear();
                    }
                }
            }
            else if (event.type == TickEvent.Type.SERVER) {
                synchronized (CCLLog.tickMessages) {
                    CCLLog.tickMessages.clear();
                }
            }
        }
    }
    
    static {
        CCLLog.logger = LogManager.getLogger("CodeChickenLib");
        stackTraces = new HashSet<String>();
        tickMessages = new HashSet<String>();
    }
}
