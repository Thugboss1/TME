// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore;

import com.creativemd.creativecore.common.config.sync.ConfigSynchronization;
import com.creativemd.creativecore.common.config.api.CreativeConfig;

public class CreativeCoreConfig
{
    @CreativeConfig(name = "use-stencil", type = ConfigSynchronization.CLIENT)
    public boolean useStencil;
    @CreativeConfig(name = "use-optifine-compat", type = ConfigSynchronization.CLIENT)
    public boolean useOptifineCompat;
    
    public CreativeCoreConfig() {
        this.useStencil = true;
        this.useOptifineCompat = true;
    }
}
