// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.utils;

import java.text.SimpleDateFormat;
import org.apache.commons.io.FileUtils;
import java.nio.charset.StandardCharsets;
import org.apache.commons.lang3.exception.ExceptionUtils;
import java.util.Date;
import mcp.mobius.waila.Waila;
import java.util.List;
import java.text.DateFormat;
import java.io.File;
import java.util.ArrayList;

public class WailaExceptionHandler
{
    private static final ArrayList<String> ERRORS;
    private static final File ERROR_OUTPUT;
    private static final DateFormat DATE_FORMAT;
    
    public static List<String> handleErr(final Throwable e, final String className, final List<String> currenttip) {
        if (!WailaExceptionHandler.ERRORS.contains(className)) {
            WailaExceptionHandler.ERRORS.add(className);
            Waila.LOGGER.error("Caught unhandled exception : [{}] {}", (Object)className, (Object)e);
            Waila.LOGGER.error("See WailaErrorOutput.txt for more information");
            try {
                FileUtils.writeStringToFile(WailaExceptionHandler.ERROR_OUTPUT, WailaExceptionHandler.DATE_FORMAT.format(new Date()) + "\n" + className + "\n" + ExceptionUtils.getStackTrace(e) + "\n", StandardCharsets.UTF_8, true);
            }
            catch (final Exception ex) {}
        }
        if (currenttip != null) {
            currenttip.add("<ERROR>");
        }
        return currenttip;
    }
    
    static {
        ERRORS = new ArrayList<String>();
        ERROR_OUTPUT = new File("WailaErrorOutput.txt");
        DATE_FORMAT = new SimpleDateFormat("MM/dd/yyyy - HH:mm:ss");
    }
}
