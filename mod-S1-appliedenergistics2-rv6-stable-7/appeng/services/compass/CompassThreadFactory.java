// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.compass;

import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.concurrent.ThreadFactory;

public final class CompassThreadFactory implements ThreadFactory
{
    @Override
    public Thread newThread(@Nonnull final Runnable job) {
        Preconditions.checkNotNull((Object)job);
        return new Thread(job, "AE Compass Service");
    }
}
