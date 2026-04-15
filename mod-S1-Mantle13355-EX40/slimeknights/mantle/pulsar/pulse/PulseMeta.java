// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.pulse;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PulseMeta
{
    private String id;
    private String description;
    private boolean forced;
    private boolean enabled;
    private boolean defaultEnabled;
    private boolean missingDeps;
    
    public PulseMeta(final String id, @Nullable final String description, final boolean forced, final boolean enabled, final boolean defaultEnabled) {
        this.missingDeps = false;
        this.id = id;
        this.description = description;
        this.forced = forced;
        this.enabled = enabled;
        this.defaultEnabled = defaultEnabled;
    }
    
    public String getId() {
        return this.id;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public boolean isForced() {
        return !this.missingDeps && this.forced;
    }
    
    public boolean isEnabled() {
        return !this.missingDeps && this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public void setMissingDeps(final boolean missing) {
        this.missingDeps = missing;
    }
    
    public boolean isDefaultEnabled() {
        return this.defaultEnabled;
    }
}
