// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.typesafe.config;

public interface ConfigParseable
{
    ConfigObject parse(final ConfigParseOptions p0);
    
    ConfigOrigin origin();
    
    ConfigParseOptions options();
}
