// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nullable;
import de.teamlapen.lib.lib.util.IInitListener;

public interface IModCompat extends IInitListener
{
    @Nullable
    default String getAcceptedVersionRange() {
        return null;
    }
    
    String getModID();
    
    void loadConfigs(final Configuration p0, final ConfigCategory p1);
}
