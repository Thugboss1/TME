// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.util;

import org.apache.logging.log4j.LogManager;
import amerifrance.guideapi.ConfigHandler;
import org.apache.logging.log4j.Logger;

public class LogHelper
{
    private static Logger logger;
    
    public static void info(final Object info) {
        if (ConfigHandler.enableLogging) {
            LogHelper.logger.info(info);
        }
    }
    
    public static void error(final Object error) {
        if (ConfigHandler.enableLogging) {
            LogHelper.logger.error(error);
        }
    }
    
    public static void debug(final Object debug) {
        if (ConfigHandler.enableLogging) {
            LogHelper.logger.debug(debug);
        }
    }
    
    static {
        LogHelper.logger = LogManager.getLogger("Guide-API");
    }
}
