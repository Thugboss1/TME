// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import org.apache.logging.log4j.Level;
import java.util.HashMap;
import java.time.Duration;
import org.apache.logging.log4j.Logger;
import java.util.Map;

public class LimitedLogger
{
    private final Map<String, Long> logTimes;
    private final Logger logger;
    private final long timeBetweenLoggingMs;
    
    public LimitedLogger(final Logger logger, final Duration timeBetweenLogging) {
        this.logTimes = new HashMap<String, Long>();
        this.logger = logger;
        this.timeBetweenLoggingMs = timeBetweenLogging.toMillis();
    }
    
    public void log(final Level level, final String key, final String message, final Object... params) {
        if (this.logger.isEnabled(level)) {
            final long now = System.currentTimeMillis();
            final Long lastTime = this.logTimes.get(key);
            if (lastTime == null || now - lastTime > this.timeBetweenLoggingMs) {
                this.logTimes.put(key, now);
                this.logger.log(level, message, params);
            }
        }
    }
}
