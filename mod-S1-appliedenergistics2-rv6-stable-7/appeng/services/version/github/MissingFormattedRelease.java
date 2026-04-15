// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.github;

import appeng.services.version.MissingVersion;
import javax.annotation.Nonnull;
import appeng.services.version.Version;

public final class MissingFormattedRelease implements FormattedRelease
{
    @Nonnull
    private final Version version;
    
    public MissingFormattedRelease() {
        this.version = new MissingVersion();
    }
    
    @Override
    public String changelog() {
        return "";
    }
    
    @Override
    public Version version() {
        return this.version;
    }
}
