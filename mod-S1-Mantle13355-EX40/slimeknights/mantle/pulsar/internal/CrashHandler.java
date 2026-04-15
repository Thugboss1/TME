// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.internal;

import java.util.Iterator;
import slimeknights.mantle.pulsar.pulse.PulseMeta;
import slimeknights.mantle.pulsar.control.PulseManager;
import net.minecraftforge.fml.common.ICrashCallable;

public class CrashHandler implements ICrashCallable
{
    private String id;
    private PulseManager manager;
    
    public CrashHandler(final String modId, final PulseManager manager) {
        this.id = "Pulsar/" + modId + " loaded Pulses";
        this.manager = manager;
    }
    
    public String getLabel() {
        return this.id;
    }
    
    public String call() throws Exception {
        String out = "\n";
        for (final PulseMeta meta : this.manager.getAllPulseMetadata()) {
            final String state = getStateFromMeta(meta);
            out = out + "\t\t- " + meta.getId() + " (" + state + ")\n";
        }
        return out;
    }
    
    private static String getStateFromMeta(final PulseMeta meta) {
        if (meta.isForced()) {
            return "Enabled/Forced";
        }
        if (meta.isEnabled()) {
            return "Enabled/Not Forced";
        }
        return "Disabled/Not Forced";
    }
}
