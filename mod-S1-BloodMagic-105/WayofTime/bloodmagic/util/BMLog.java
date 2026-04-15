// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import WayofTime.bloodmagic.ConfigHandler;
import org.apache.commons.lang3.text.WordUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum BMLog
{
    DEFAULT("bloodmagic") {
        @Override
        boolean enabled() {
            return true;
        }
    }, 
    DEBUG {
        @Override
        boolean enabled() {
            return ConfigHandler.general.enableDebugLogging;
        }
    }, 
    API {
        @Override
        boolean enabled() {
            return ConfigHandler.general.enableAPILogging;
        }
    }, 
    API_VERBOSE {
        @Override
        boolean enabled() {
            return ConfigHandler.general.enableVerboseAPILogging;
        }
    };
    
    private final Logger logger;
    
    private BMLog(final String logName) {
        this.logger = LogManager.getLogger(logName);
    }
    
    private BMLog() {
        this.logger = LogManager.getLogger("bloodmagic|" + WordUtils.capitalizeFully(this.name().replace("_", " ")));
    }
    
    abstract boolean enabled();
    
    public void info(final String input, final Object... args) {
        if (this.enabled()) {
            this.logger.info(input, args);
        }
    }
    
    public void error(final String input, final Object... args) {
        if (this.enabled()) {
            this.logger.error(input, args);
        }
    }
    
    public void warn(final String input, final Object... args) {
        if (this.enabled()) {
            this.logger.warn(input, args);
        }
    }
}
