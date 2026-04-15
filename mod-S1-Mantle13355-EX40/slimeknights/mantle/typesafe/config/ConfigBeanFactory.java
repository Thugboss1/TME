// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config;

import slimeknights.mantle.typesafe.config.impl.ConfigBeanImpl;

public class ConfigBeanFactory
{
    public static <T> T create(final Config config, final Class<T> clazz) {
        return ConfigBeanImpl.createInternal(config, clazz);
    }
}
