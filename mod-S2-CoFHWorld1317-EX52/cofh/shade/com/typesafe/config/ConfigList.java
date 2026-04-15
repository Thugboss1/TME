// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

import java.util.List;

public interface ConfigList extends List<ConfigValue>, ConfigValue
{
    List<Object> unwrapped();
}
