// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.debug;

import com.google.common.eventbus.Subscribe;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.Logger;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "EventSpy", description = "we iz in ur buses, monitorin ur eventz", forced = true)
public class EventSpy
{
    private final Logger log;
    
    public EventSpy() {
        this.log = LogManager.getLogger("EventSpy/" + Loader.instance().activeModContainer().getModId());
    }
    
    @Subscribe
    public void receive(final Object evt) {
        this.log.info("Received event: " + evt);
    }
}
