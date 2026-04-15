// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

public interface ConfigIncludeContext
{
    ConfigParseable relativeTo(final String p0);
    
    ConfigParseOptions parseOptions();
}
