// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import org.apache.logging.log4j.LogManager;
import appeng.tile.AEBaseTile;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import org.apache.logging.log4j.Level;
import appeng.core.features.AEFeature;
import appeng.util.Platform;
import org.apache.logging.log4j.Logger;

public final class AELog
{
    private static final String LOGGER_PREFIX = "AE2:";
    private static final String SERVER_SUFFIX = "S";
    private static final String CLIENT_SUFFIX = "C";
    private static final Logger SERVER;
    private static final Logger CLIENT;
    private static final String BLOCK_UPDATE = "Block Update of %s @ ( %s )";
    private static final String DEFAULT_EXCEPTION_MESSAGE = "Exception: ";
    
    private AELog() {
    }
    
    private static Logger getLogger() {
        return Platform.isServer() ? AELog.SERVER : AELog.CLIENT;
    }
    
    public static boolean isLogEnabled() {
        return AEConfig.instance() == null || AEConfig.instance().isFeatureEnabled(AEFeature.LOGGING);
    }
    
    public static void log(@Nonnull final Level level, @Nonnull final String message, final Object... params) {
        if (isLogEnabled()) {
            final String formattedMessage = String.format(message, params);
            final Logger logger = getLogger();
            logger.log(level, formattedMessage);
        }
    }
    
    public static void log(@Nonnull final Level level, @Nonnull final Throwable exception, @Nonnull final String message, final Object... params) {
        if (isLogEnabled()) {
            final String formattedMessage = String.format(message, params);
            final Logger logger = getLogger();
            logger.log(level, formattedMessage, exception);
        }
    }
    
    public static void info(@Nonnull final String format, final Object... params) {
        log(Level.INFO, format, params);
    }
    
    public static void info(@Nonnull final Throwable exception) {
        log(Level.INFO, exception, "Exception: ", new Object[0]);
    }
    
    public static void info(@Nonnull final Throwable exception, @Nonnull final String message) {
        log(Level.INFO, exception, message, new Object[0]);
    }
    
    public static void warn(@Nonnull final String format, final Object... params) {
        log(Level.WARN, format, params);
    }
    
    public static void warn(@Nonnull final Throwable exception) {
        log(Level.WARN, exception, "Exception: ", new Object[0]);
    }
    
    public static void warn(@Nonnull final Throwable exception, @Nonnull final String message) {
        log(Level.WARN, exception, message, new Object[0]);
    }
    
    public static void error(@Nonnull final String format, final Object... params) {
        log(Level.ERROR, format, params);
    }
    
    public static void error(@Nonnull final Throwable exception) {
        log(Level.ERROR, exception, "Exception: ", new Object[0]);
    }
    
    public static void error(@Nonnull final Throwable exception, @Nonnull final String message) {
        log(Level.ERROR, exception, message, new Object[0]);
    }
    
    public static void debug(@Nonnull final String format, final Object... data) {
        if (isDebugLogEnabled()) {
            log(Level.DEBUG, format, data);
        }
    }
    
    public static void debug(@Nonnull final Throwable exception) {
        if (isDebugLogEnabled()) {
            log(Level.DEBUG, exception, "Exception: ", new Object[0]);
        }
    }
    
    public static void debug(@Nonnull final Throwable exception, @Nonnull final String message) {
        if (isDebugLogEnabled()) {
            log(Level.DEBUG, exception, message, new Object[0]);
        }
    }
    
    public static boolean isDebugLogEnabled() {
        return AEConfig.instance().isFeatureEnabled(AEFeature.DEBUG_LOGGING);
    }
    
    public static void grinder(@Nonnull final String message, final Object... params) {
        if (AEConfig.instance().isFeatureEnabled(AEFeature.GRINDER_LOGGING)) {
            log(Level.DEBUG, "grinder: " + message, params);
        }
    }
    
    public static void integration(@Nonnull final Throwable exception) {
        if (AEConfig.instance().isFeatureEnabled(AEFeature.INTEGRATION_LOGGING)) {
            debug(exception);
        }
    }
    
    public static void blockUpdate(@Nonnull final BlockPos pos, @Nonnull final AEBaseTile aeBaseTile) {
        if (AEConfig.instance().isFeatureEnabled(AEFeature.UPDATE_LOGGING)) {
            info("Block Update of %s @ ( %s )", aeBaseTile.getClass().getName(), pos);
        }
    }
    
    public static boolean isCraftingLogEnabled() {
        return AEConfig.instance().isFeatureEnabled(AEFeature.CRAFTING_LOG);
    }
    
    public static void crafting(@Nonnull final String message, final Object... params) {
        if (isCraftingLogEnabled()) {
            log(Level.INFO, message, params);
        }
    }
    
    public static boolean isCraftingDebugLogEnabled() {
        return AEConfig.instance().isFeatureEnabled(AEFeature.CRAFTING_LOG) && AEConfig.instance().isFeatureEnabled(AEFeature.DEBUG_LOGGING);
    }
    
    public static void craftingDebug(@Nonnull final String message, final Object... params) {
        if (isCraftingDebugLogEnabled()) {
            log(Level.DEBUG, message, params);
        }
    }
    
    static {
        SERVER = LogManager.getFormatterLogger("AE2:S");
        CLIENT = LogManager.getFormatterLogger("AE2:C");
    }
}
