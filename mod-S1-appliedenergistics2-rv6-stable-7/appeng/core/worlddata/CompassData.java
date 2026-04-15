// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import com.google.common.base.Preconditions;
import java.io.File;
import javax.annotation.Nonnull;
import appeng.services.CompassService;

final class CompassData implements IWorldCompassData, IOnWorldStoppable
{
    @Nonnull
    private final CompassService service;
    
    public CompassData(@Nonnull final File compassDirectory, @Nonnull final CompassService service) {
        Preconditions.checkNotNull((Object)compassDirectory);
        Preconditions.checkNotNull((Object)service);
        this.service = service;
    }
    
    @Override
    public CompassService service() {
        return this.service;
    }
    
    @Override
    public void onWorldStop() {
        this.service.kill();
    }
}
