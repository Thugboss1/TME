// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import org.apache.logging.log4j.LogManager;
import java.util.Random;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.BCConfig;
import codechicken.lib.reflect.ObfMapping;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Logger;

public class LogHelperBC
{
    private static Logger logger;
    public static String[] comment;
    private static long startTime;
    private static String timerName;
    private static boolean timerRunning;
    
    public static void log(final Level logLevel, final Object object) {
        LogHelperBC.logger.log(logLevel, String.valueOf(object));
    }
    
    public static void log(final Level logLevel, final Object object, final Throwable throwable) {
        LogHelperBC.logger.log(logLevel, String.valueOf(object), throwable);
    }
    
    public static void dev(final Object object) {
        if (!ObfMapping.obfuscated || BCConfig.devLog) {
            log(Level.INFO, "[DEV]: " + object);
        }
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
    
    public static void dev(final String object, final Object... format) {
        if (!ObfMapping.obfuscated || BCConfig.devLog) {
            log(Level.INFO, "[DEV]: " + String.format(object, format));
        }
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
    
    public static void bigDev(final String format, final Object... data) {
        if (!ObfMapping.obfuscated || BCConfig.devLog) {
            final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
            dev((Object)"****************************************");
            dev("* " + format, data);
            for (int i = 2; i < 8 && i < trace.length; ++i) {
                dev("*  at %s%s", trace[i].toString(), (i == 7) ? "..." : "");
            }
            dev((Object)"****************************************");
        }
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
    
    public static void logNBTDev(final NBTTagCompound compound) {
        logNBT(compound, true);
    }
    
    public static void logNBT(final NBTTagCompound compound) {
        logNBT(compound, false);
    }
    
    public static void logNBTDev(final ItemStack stack) {
        logNBTDev(stack.func_77978_p());
    }
    
    public static void logNBT(final ItemStack stack) {
        logNBTDev(stack.func_77978_p());
    }
    
    public static void logNBT(final NBTTagCompound compound, final boolean debug) {
        if (debug && ObfMapping.obfuscated && !BCConfig.devLog) {
            return;
        }
        if (compound == null || compound.func_82582_d()) {
            info((Object)("[NBT]: " + compound));
            return;
        }
        final StringBuilder builder = new StringBuilder();
        buildNBT(builder, (NBTBase)compound, "", "Tag", false);
        info((Object)builder.toString());
    }
    
    public static void buildNBT(final StringBuilder builder, final NBTBase nbt, final String indent, final String name, final boolean comma) {
        if (nbt instanceof NBTTagCompound) {
            builder.append("\n[NBT]: ").append(indent);
            if (!name.isEmpty()) {
                builder.append(name).append(":{");
            }
            else {
                builder.append("{");
            }
            final Set<String> keys = ((NBTTagCompound)nbt).func_150296_c();
            int index = 0;
            for (final String key : keys) {
                ++index;
                buildNBT(builder, ((NBTTagCompound)nbt).func_74781_a(key), indent + "|  ", key, index < keys.size());
            }
            builder.append("\n[NBT]: ").append(indent).append("}").append(comma ? "," : "");
        }
        else if (nbt instanceof NBTTagList) {
            builder.append("\n[NBT]: ").append(indent).append(name).append(":[");
            for (int tacCount = ((NBTTagList)nbt).func_74745_c(), i = 0; i < tacCount; ++i) {
                final NBTBase base = ((NBTTagList)nbt).func_179238_g(i);
                buildNBT(builder, base, indent + "|  ", "", i + 1 < tacCount);
            }
            builder.append("\n[NBT]: ").append(indent).append("]").append(comma ? "," : "");
        }
        else {
            builder.append("\n[NBT]: ").append(indent).append(name).append(":").append(nbt.toString()).append(comma ? "," : "");
        }
    }
    
    public static void fatalErrorMessage(final String error) {
        error((Object)LogHelperBC.comment[new Random(System.nanoTime()).nextInt(LogHelperBC.comment.length)]);
        error((Object)"*************************************************************************************");
        error("It looks like a fatal error occurred which has caused the game to crash... [%s]", error);
        error((Object)"Please go here for assistance: https://github.com/brandon3055/BrandonsCore/issues");
        error((Object)"You can also try the #DraconicEvolution IRC channel on espernet");
        error((Object)"*************************************************************************************");
    }
    
    public static void startTimer(final String name) {
        if (LogHelperBC.timerRunning) {
            error((Object)"The timer is already running!");
            return;
        }
        LogHelperBC.timerName = name;
        LogHelperBC.timerRunning = true;
        LogHelperBC.startTime = System.nanoTime();
    }
    
    public static void stopTimer() {
        if (!LogHelperBC.timerRunning) {
            error((Object)"The timer was not running!!!");
            return;
        }
        final long ns = System.nanoTime() - LogHelperBC.startTime;
        final long ms = 1000000L;
        final long s = ms * 1000L;
        String value;
        if (ns > s) {
            value = Utils.round(ns / (double)s, 1000.0) + "s";
        }
        else if (ns > 1000L) {
            value = Utils.round(ns / (double)ms, 10000.0) + "ms";
        }
        else {
            value = ns + "ns";
        }
        dev((Object)("[Timer]: " + LogHelperBC.timerName + " Took " + value));
        LogHelperBC.timerRunning = false;
    }
    
    static {
        LogHelperBC.logger = LogManager.getLogger("brandonscore");
        LogHelperBC.comment = new String[] { "Sorry I did not mean to do that... Please forgive me?", "KABOOM!!!! It Blew Up!!!!", "Oh Sh** what was it this time!?!?", "WHAT DID YOU DO!?!?!?!.. Oh never mind that was me...", "HA! You thought you were going to play minecraft today? NO! You get to play \"Decode the Crash Report\" ", "Hmm. That was unexpected..." };
        LogHelperBC.startTime = 0L;
        LogHelperBC.timerName = "";
        LogHelperBC.timerRunning = false;
    }
}
