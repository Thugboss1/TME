// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api.module;

import net.minecraftforge.common.config.Configuration;

public interface IConfiguration
{
    default void init(final IConfigRegistry configHandler) {
    }
    
    void reload(final Configuration p0);
}
