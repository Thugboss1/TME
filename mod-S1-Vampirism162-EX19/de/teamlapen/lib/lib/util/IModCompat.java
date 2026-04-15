// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;

public interface IModCompat extends IInitListener
{
    String getModID();
    
    void loadConfigs(final Configuration p0, final ConfigCategory p1);
}
