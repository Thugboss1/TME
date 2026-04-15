// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

public interface ConfigParseable
{
    ConfigObject parse(final ConfigParseOptions p0);
    
    ConfigOrigin origin();
    
    ConfigParseOptions options();
}
