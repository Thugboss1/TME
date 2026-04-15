// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import javax.annotation.Nonnegative;

public abstract class BaseVersion implements Version
{
    @Nonnegative
    private final int revision;
    @Nonnull
    private final Channel channel;
    @Nonnegative
    private final int build;
    
    public BaseVersion(@Nonnegative final int revision, @Nonnull final Channel channel, @Nonnegative final int build) {
        Preconditions.checkArgument(revision >= 0);
        Preconditions.checkNotNull((Object)channel);
        Preconditions.checkArgument(build >= 0);
        this.revision = revision;
        this.channel = channel;
        this.build = build;
    }
    
    @Override
    public final int revision() {
        return this.revision;
    }
    
    @Override
    public final Channel channel() {
        return this.channel;
    }
    
    @Override
    public final int build() {
        return this.build;
    }
    
    @Override
    public String formatted() {
        return "rv" + this.revision + '-' + this.channel.name().toLowerCase() + '-' + this.build;
    }
    
    @Override
    public final int hashCode() {
        int result = this.revision;
        result = 31 * result + this.channel.hashCode();
        result = 31 * result + this.build;
        return result;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Version)) {
            return false;
        }
        final Version that = (Version)o;
        return this.revision == that.revision() && this.build == that.build() && this.channel == that.channel();
    }
    
    @Override
    public final String toString() {
        return "Version{revision=" + this.revision + ", channel=" + this.channel + ", build=" + this.build + '}';
    }
}
