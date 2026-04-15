// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.init;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModLogger
{
    private static Logger LOGGER;
    public static String LOG_PREFIX;
    public static String LOG_SUFFIX;
    
    public static void warn(final String msg) {
        ModLogger.LOGGER.warn(msg);
    }
    
    public static void error(final String msg) {
        ModLogger.LOGGER.error(msg);
    }
    
    public static void infoBegin(final String headerInfo) {
        final String header = String.format(ModLogger.LOG_PREFIX, headerInfo);
        ModLogger.LOGGER.info(header);
    }
    
    public static void infoBegin(final String headerInfo, final String msg) {
        final String header = String.format(ModLogger.LOG_PREFIX, headerInfo);
        ModLogger.LOGGER.info(header);
        ModLogger.LOGGER.info(msg);
    }
    
    public static void infoEnd(final String footerInfo) {
        final String footer = String.format(ModLogger.LOG_SUFFIX, footerInfo);
        ModLogger.LOGGER.info(footer);
    }
    
    public static void info(final String msg) {
        ModLogger.LOGGER.info(msg);
    }
    
    public static void debug(final String msg) {
        ModLogger.LOGGER.debug(msg);
    }
    
    static {
        ModLogger.LOGGER = LogManager.getLogger("Just Enough Energistics");
        ModLogger.LOG_PREFIX = "==========[Start Just Enough Energistics %s]========";
        ModLogger.LOG_SUFFIX = "==========[End Just Enough Energistics %s]==========";
    }
}
