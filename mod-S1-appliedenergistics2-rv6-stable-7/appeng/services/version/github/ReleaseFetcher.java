// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version.github;

import com.google.gson.reflect.TypeToken;
import appeng.services.version.Version;
import java.util.Iterator;
import appeng.services.version.Channel;
import org.apache.commons.io.IOUtils;
import java.lang.reflect.Type;
import java.io.IOException;
import java.net.MalformedURLException;
import appeng.services.version.exceptions.VersionCheckerException;
import appeng.core.AELog;
import java.util.List;
import java.net.URL;
import com.google.gson.Gson;
import appeng.services.version.VersionParser;
import javax.annotation.Nonnull;
import appeng.services.version.VersionCheckerConfig;

public final class ReleaseFetcher
{
    private static final String GITHUB_RELEASES_URL = "https://api.github.com/repos/AppliedEnergistics/Applied-Energistics-2/releases";
    private static final FormattedRelease EXCEPTIONAL_RELEASE;
    @Nonnull
    private final VersionCheckerConfig config;
    @Nonnull
    private final VersionParser parser;
    
    public ReleaseFetcher(@Nonnull final VersionCheckerConfig config, @Nonnull final VersionParser parser) {
        this.config = config;
        this.parser = parser;
    }
    
    public FormattedRelease get() {
        final Gson gson = new Gson();
        final Type type = new ReleasesTypeToken().getType();
        try {
            final URL releasesURL = new URL("https://api.github.com/repos/AppliedEnergistics/Applied-Energistics-2/releases");
            final String rawReleases = this.getRawReleases(releasesURL);
            this.config.updateLastCheck();
            final List<Release> releases = (List<Release>)gson.fromJson(rawReleases, type);
            final FormattedRelease latestFitRelease = this.getLatestFitRelease(releases);
            return latestFitRelease;
        }
        catch (final VersionCheckerException e) {
            AELog.debug(e);
        }
        catch (final MalformedURLException e2) {
            AELog.debug(e2);
        }
        catch (final IOException e3) {
            AELog.debug(e3);
        }
        return ReleaseFetcher.EXCEPTIONAL_RELEASE;
    }
    
    private String getRawReleases(final URL url) throws IOException {
        return IOUtils.toString(url);
    }
    
    private FormattedRelease getLatestFitRelease(final Iterable<Release> releases) throws VersionCheckerException {
        final String levelInConfig = this.config.level();
        final Channel level = Channel.valueOf(levelInConfig);
        final int levelOrdinal = level.ordinal();
        for (final Release release : releases) {
            final String rawVersion = release.tag_name;
            final String changelog = release.body;
            final Version version = this.parser.parse(rawVersion);
            if (version.channel().ordinal() >= levelOrdinal) {
                return new DefaultFormattedRelease(version, changelog);
            }
        }
        return ReleaseFetcher.EXCEPTIONAL_RELEASE;
    }
    
    static {
        EXCEPTIONAL_RELEASE = new MissingFormattedRelease();
    }
    
    private static final class ReleasesTypeToken extends TypeToken<List<Release>>
    {
    }
}
