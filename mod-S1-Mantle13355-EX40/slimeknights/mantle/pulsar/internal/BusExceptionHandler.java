// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.internal;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.annotation.ParametersAreNonnullByDefault;
import slimeknights.mantle.pulsar.flightpath.IExceptionHandler;

@ParametersAreNonnullByDefault
public final class BusExceptionHandler implements IExceptionHandler
{
    private final String id;
    private final Logger logger;
    
    public BusExceptionHandler(final String id) {
        this.id = id;
        this.logger = LogManager.getLogger(id + "-Pulsar-Flightpath");
    }
    
    @Override
    public void handle(final Exception ex) {
        this.logger.error("Exception caught from a pulse on flightpath for mod ID " + this.id + ": ", (Throwable)ex);
        if (ex instanceof RuntimeException) {
            throw (RuntimeException)ex;
        }
        throw new Error(ex);
    }
    
    @Override
    public void flush() {
    }
}
