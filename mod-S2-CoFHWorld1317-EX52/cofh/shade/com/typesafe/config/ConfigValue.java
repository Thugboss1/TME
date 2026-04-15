// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

public interface ConfigValue extends ConfigMergeable
{
    ConfigOrigin origin();
    
    ConfigValueType valueType();
    
    Object unwrapped();
    
    String render();
    
    String render(final ConfigRenderOptions p0);
    
    ConfigValue withFallback(final ConfigMergeable p0);
    
    Config atPath(final String p0);
    
    Config atKey(final String p0);
}
