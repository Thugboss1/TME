// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

import javax.annotation.Nonnull;
import javax.annotation.Nonnegative;

public final class DefaultVersion extends BaseVersion
{
    public DefaultVersion(@Nonnegative final int revision, @Nonnull final Channel channel, @Nonnegative final int build) {
        super(revision, channel, build);
    }
    
    @Override
    public boolean isNewerAs(final Version maybeOlder) {
        final boolean isNewerRevision = this.revision() > maybeOlder.revision();
        final boolean isNewerChannel = this.channel().compareTo(maybeOlder.channel()) > 0;
        final boolean isNewerBuild = this.build() > maybeOlder.build();
        return isNewerRevision || isNewerChannel || isNewerBuild;
    }
}
