// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config;

public interface ConfigIncluder
{
    ConfigIncluder withFallback(final ConfigIncluder p0);
    
    ConfigObject include(final ConfigIncludeContext p0, final String p1);
}
