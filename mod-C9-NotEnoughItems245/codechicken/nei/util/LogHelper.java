// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import org.apache.logging.log4j.LogManager;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.logging.log4j.Level;
import java.util.HashSet;
import org.apache.logging.log4j.Logger;

public class LogHelper
{
    private static Logger logger;
    private static HashSet<String> stackTraces;
    
    public static void log(final Level logLevel, final Object object) {
        LogHelper.logger.log(logLevel, String.valueOf(object));
    }
    
    public static void log(final Level logLevel, final Object object, final Throwable throwable) {
        LogHelper.logger.log(logLevel, String.valueOf(object), throwable);
    }
    
    public static void all(final Object object) {
        log(Level.ALL, object);
    }
    
    public static void debug(final Object object) {
        log(Level.DEBUG, object);
    }
    
    public static void error(final Object object) {
        log(Level.ERROR, object);
    }
    
    public static void fatal(final Object object) {
        log(Level.FATAL, object);
    }
    
    public static void info(final Object object) {
        log(Level.INFO, object);
    }
    
    public static void off(final Object object) {
        log(Level.OFF, object);
    }
    
    public static void trace(final Object object) {
        log(Level.TRACE, object);
    }
    
    public static void warn(final Object object) {
        log(Level.WARN, object);
    }
    
    public static void all(final String object, final Object... format) {
        log(Level.ALL, String.format(object, format));
    }
    
    public static void debug(final String object, final Object... format) {
        log(Level.DEBUG, String.format(object, format));
    }
    
    public static void error(final String object, final Object... format) {
        log(Level.ERROR, String.format(object, format));
    }
    
    public static void fatal(final String object, final Object... format) {
        log(Level.FATAL, String.format(object, format));
    }
    
    public static void info(final String object, final Object... format) {
        log(Level.INFO, String.format(object, format));
    }
    
    public static void off(final String object, final Object... format) {
        log(Level.OFF, String.format(object, format));
    }
    
    public static void trace(final String object, final Object... format) {
        log(Level.TRACE, String.format(object, format));
    }
    
    public static void warn(final String object, final Object... format) {
        log(Level.WARN, String.format(object, format));
    }
    
    public static void allError(final String object, final Throwable throwable, final Object... format) {
        log(Level.ALL, String.format(object, format), throwable);
    }
    
    public static void debugError(final String object, final Throwable throwable, final Object... format) {
        log(Level.DEBUG, String.format(object, format), throwable);
    }
    
    public static void errorError(final String object, final Throwable throwable, final Object... format) {
        log(Level.ERROR, String.format(object, format), throwable);
    }
    
    public static void fatalError(final String object, final Throwable throwable, final Object... format) {
        log(Level.FATAL, String.format(object, format), throwable);
    }
    
    public static void infoError(final String object, final Throwable throwable, final Object... format) {
        log(Level.INFO, String.format(object, format), throwable);
    }
    
    public static void offError(final String object, final Throwable throwable, final Object... format) {
        log(Level.OFF, String.format(object, format), throwable);
    }
    
    public static void traceError(final String object, final Throwable throwable, final Object... format) {
        log(Level.TRACE, String.format(object, format), throwable);
    }
    
    public static void warnError(final String object, final Throwable throwable, final Object... format) {
        log(Level.WARN, String.format(object, format), throwable);
    }
    
    public static void allError(final String object, final Throwable throwable) {
        log(Level.ALL, object, throwable);
    }
    
    public static void debugError(final String object, final Throwable throwable) {
        log(Level.DEBUG, object, throwable);
    }
    
    public static void errorError(final String object, final Throwable throwable) {
        log(Level.ERROR, object, throwable);
    }
    
    public static void fatalError(final String object, final Throwable throwable) {
        log(Level.FATAL, object, throwable);
    }
    
    public static void infoError(final String object, final Throwable throwable) {
        log(Level.INFO, object, throwable);
    }
    
    public static void offError(final String object, final Throwable throwable) {
        log(Level.OFF, object, throwable);
    }
    
    public static void traceError(final String object, final Throwable throwable) {
        log(Level.TRACE, object, throwable);
    }
    
    public static void warnError(final String object, final Throwable throwable) {
        log(Level.WARN, object, throwable);
    }
    
    public static void bigAll(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        all((Object)"****************************************");
        all("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            all("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        all((Object)"****************************************");
    }
    
    public static void bigDebug(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        debug((Object)"****************************************");
        debug("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            debug("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        debug((Object)"****************************************");
    }
    
    public static void bigError(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        error((Object)"****************************************");
        error("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            error("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        error((Object)"****************************************");
    }
    
    public static void bigFatal(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        fatal((Object)"****************************************");
        fatal("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            fatal("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        fatal((Object)"****************************************");
    }
    
    public static void bigInfo(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        info((Object)"****************************************");
        info("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            info("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        info((Object)"****************************************");
    }
    
    public static void bigOff(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        off((Object)"****************************************");
        off("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            off("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        off((Object)"****************************************");
    }
    
    public static void bigTrace(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        trace((Object)"****************************************");
        trace("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            trace("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        trace((Object)"****************************************");
    }
    
    public static void bigWarn(final String format, final Object... data) {
        final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        warn((Object)"****************************************");
        warn("* " + format, data);
        for (int i = 2; i < 8 && i < trace.length; ++i) {
            warn("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
        }
        warn((Object)"****************************************");
    }
    
    public static void errorOnce(final Throwable t, final String identifier, final String format, final Object... data) {
        final StringWriter sw = new StringWriter();
        t.printStackTrace(new PrintWriter(sw));
        final String stackTrace = identifier + sw.toString();
        if (!LogHelper.stackTraces.contains(stackTrace)) {
            errorError(format, t, data);
            LogHelper.stackTraces.add(stackTrace);
        }
    }
    
    static {
        LogHelper.logger = LogManager.getLogger("NotEnoughItems");
        LogHelper.stackTraces = new HashSet<String>();
    }
}
