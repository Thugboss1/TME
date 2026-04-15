// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config;

public interface ConfigIncludeContext
{
    ConfigParseable relativeTo(final String p0);
    
    ConfigParseOptions parseOptions();
    
    ConfigIncludeContext setParseOptions(final ConfigParseOptions p0);
}
