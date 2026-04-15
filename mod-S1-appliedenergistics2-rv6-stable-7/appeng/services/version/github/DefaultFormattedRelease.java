// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.github;

import javax.annotation.Nonnull;
import appeng.services.version.Version;

public final class DefaultFormattedRelease implements FormattedRelease
{
    @Nonnull
    private final Version version;
    @Nonnull
    private final String changelog;
    
    public DefaultFormattedRelease(@Nonnull final Version version, @Nonnull final String changelog) {
        this.version = version;
        this.changelog = changelog;
    }
    
    @Override
    public String changelog() {
        return this.changelog;
    }
    
    @Override
    public Version version() {
        return this.version;
    }
}
