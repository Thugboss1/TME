// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

import appeng.services.version.exceptions.VersionCheckerException;
import appeng.core.AELog;
import javax.annotation.Nonnull;

public final class ModVersionFetcher implements VersionFetcher
{
    private static final Version EXCEPTIONAL_VERSION;
    @Nonnull
    private final String rawModVersion;
    @Nonnull
    private final VersionParser parser;
    
    public ModVersionFetcher(@Nonnull final String rawModVersion, @Nonnull final VersionParser parser) {
        this.rawModVersion = rawModVersion;
        this.parser = parser;
    }
    
    @Override
    public Version get() {
        if (this.rawModVersion.equals("@version@") || this.rawModVersion.contains("pr")) {
            return new DoNotCheckVersion();
        }
        try {
            final Version version = this.parser.parse(this.rawModVersion);
            return version;
        }
        catch (final VersionCheckerException e) {
            AELog.debug(e);
            return ModVersionFetcher.EXCEPTIONAL_VERSION;
        }
    }
    
    static {
        EXCEPTIONAL_VERSION = new MissingVersion();
    }
}
