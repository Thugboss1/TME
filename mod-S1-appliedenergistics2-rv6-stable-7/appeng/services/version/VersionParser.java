// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

import java.util.Scanner;
import appeng.services.version.exceptions.InvalidBuildException;
import appeng.services.version.exceptions.InvalidChannelException;
import appeng.services.version.exceptions.InvalidRevisionException;
import appeng.services.version.exceptions.InvalidVersionException;
import appeng.services.version.exceptions.MissingSeparatorException;
import appeng.services.version.exceptions.VersionCheckerException;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.regex.Pattern;

public final class VersionParser
{
    private static final Pattern PATTERN_DOT;
    private static final Pattern PATTERN_DASH;
    private static final Pattern PATTERN_REVISION;
    private static final Pattern PATTERN_BUILD;
    private static final Pattern PATTERN_NATURAL;
    private static final Pattern PATTERN_VALID_REVISION;
    
    public Version parse(@Nonnull final String raw) throws VersionCheckerException {
        Preconditions.checkNotNull((Object)raw);
        final String transformed = this.transformDelimiter(raw);
        final String[] split = transformed.split("_");
        return this.parseVersion(split);
    }
    
    private String transformDelimiter(@Nonnull final String raw) throws MissingSeparatorException {
        if (!raw.contains(".") && !raw.contains("-")) {
            throw new MissingSeparatorException();
        }
        final String withoutDot = VersionParser.PATTERN_DOT.matcher(raw).replaceAll("_");
        final String withoutDash = VersionParser.PATTERN_DASH.matcher(withoutDot).replaceAll("_");
        return withoutDash;
    }
    
    private Version parseVersion(@Nonnull final String[] splitRaw) throws InvalidVersionException, InvalidRevisionException, InvalidChannelException, InvalidBuildException {
        if (splitRaw.length != 3) {
            throw new InvalidVersionException();
        }
        final String rawRevision = splitRaw[0];
        final String rawChannel = splitRaw[1];
        final String rawBuild = splitRaw[2];
        final int revision = this.parseRevision(rawRevision);
        final Channel channel = this.parseChannel(rawChannel);
        final int build = this.parseBuild(rawBuild);
        return new DefaultVersion(revision, channel, build);
    }
    
    private int parseRevision(@Nonnull final String rawRevision) throws InvalidRevisionException {
        if (!VersionParser.PATTERN_VALID_REVISION.matcher(rawRevision).matches()) {
            throw new InvalidRevisionException();
        }
        final Scanner scanner = new Scanner(rawRevision);
        final int revision = scanner.useDelimiter(VersionParser.PATTERN_REVISION).nextInt();
        scanner.close();
        return revision;
    }
    
    private Channel parseChannel(@Nonnull final String rawChannel) throws InvalidChannelException {
        if (!rawChannel.equalsIgnoreCase(Channel.Alpha.name()) && !rawChannel.equalsIgnoreCase(Channel.Beta.name()) && !rawChannel.equalsIgnoreCase(Channel.Stable.name())) {
            throw new InvalidChannelException();
        }
        for (final Channel channel : Channel.values()) {
            if (channel.name().equalsIgnoreCase(rawChannel)) {
                return channel;
            }
        }
        throw new InvalidChannelException();
    }
    
    private int parseBuild(@Nonnull final String rawBuild) throws InvalidBuildException {
        if (!VersionParser.PATTERN_NATURAL.matcher(rawBuild).matches()) {
            throw new InvalidBuildException();
        }
        final Scanner scanner = new Scanner(rawBuild);
        final int build = scanner.useDelimiter(VersionParser.PATTERN_BUILD).nextInt();
        scanner.close();
        return build;
    }
    
    static {
        PATTERN_DOT = Pattern.compile("\\.");
        PATTERN_DASH = Pattern.compile("-");
        PATTERN_REVISION = Pattern.compile("[^0-9]+");
        PATTERN_BUILD = Pattern.compile("[^0-9]+");
        PATTERN_NATURAL = Pattern.compile("[0-9]+");
        PATTERN_VALID_REVISION = Pattern.compile("^rv\\d+$");
    }
}
