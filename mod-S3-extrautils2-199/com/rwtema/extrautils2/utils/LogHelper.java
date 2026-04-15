// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import java.util.Date;
import java.text.SimpleDateFormat;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.HashSet;

public class LogHelper
{
    private static final ThreadLocal<HashSet<String>> one_time_strings_set;
    private static final ArrayList<String> one_time_strings;
    public static Logger logger;
    public static boolean isDeObf;
    SimpleDateFormat format;
    
    public LogHelper() {
        this.format = new SimpleDateFormat();
    }
    
    public static ArrayList<String> getOneTimeStrings() {
        return LogHelper.one_time_strings;
    }
    
    public static void debug(final Object info, final Object... info2) {
        if (LogHelper.isDeObf) {
            final StringBuilder temp = new StringBuilder("Debug: " + info);
            for (final Object t : info2) {
                temp.append(" ").append(t);
            }
            LogHelper.logger.info(info);
        }
    }
    
    public static void info(final Object info, final Object... info2) {
        final StringBuilder temp = new StringBuilder("" + info);
        for (final Object t : info2) {
            temp.append(" ").append(t);
        }
        LogHelper.logger.info(info);
    }
    
    public static void fine(final Object info, final Object... info2) {
        final StringBuilder temp = new StringBuilder("" + info);
        for (final Object t : info2) {
            temp.append(" ").append(t);
        }
        LogHelper.logger.debug(temp.toString());
    }
    
    public static void errorThrowable(final String message, final Throwable t) {
        LogHelper.logger.error(message, t);
    }
    
    public static void error(final Object info, final Object... info2) {
        final StringBuilder temp = new StringBuilder("" + info);
        for (final Object t : info2) {
            temp.append(" ").append(t);
        }
        LogHelper.logger.error(info);
    }
    
    public static void oneTimeInfo(final String string) {
        if (LogHelper.one_time_strings_set.get().add(string)) {
            synchronized (LogHelper.one_time_strings) {
                final String now = new SimpleDateFormat("HH.mm.ss").format(new Date());
                LogHelper.one_time_strings.add("[" + Thread.currentThread().getName() + "](" + now + "): " + string);
            }
            fine("OTL: " + string, new Object[0]);
        }
    }
    
    static {
        one_time_strings_set = ThreadLocal.withInitial(() -> new HashSet());
        one_time_strings = new ArrayList<String>();
        LogHelper.logger = LogManager.getLogger("extrautils2");
        LogHelper.isDeObf = false;
        try {
            World.class.getMethod("getBlockState", BlockPos.class);
            LogHelper.isDeObf = true;
        }
        catch (final Throwable ex) {
            LogHelper.isDeObf = false;
        }
    }
}
