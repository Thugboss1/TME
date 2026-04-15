// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg;

import net.minecraftforge.fml.common.Loader;
import java.io.File;
import net.minecraftforge.common.config.Configuration;

public interface IConfigReloadListener
{
    default void reloadCustom(final Configuration cfgs) {
    }
    
    default HCModConfigurations getHCMC() {
        return this.getClass().getAnnotation(HCModConfigurations.class);
    }
    
    default String getModid() {
        return this.getHCMC().modid();
    }
    
    default String getModule() {
        return this.getHCMC().isModule() ? this.getHCMC().module() : "";
    }
    
    default File getSuggestedConfigurationFile() {
        final String sub = this.getModule();
        if (!sub.isEmpty()) {
            final File f = new File(Loader.instance().getConfigDir(), this.getModid());
            if (!f.isDirectory()) {
                f.mkdirs();
            }
            return new File(f, sub + ".cfg");
        }
        return new File(Loader.instance().getConfigDir(), this.getModid() + ".cfg");
    }
}
