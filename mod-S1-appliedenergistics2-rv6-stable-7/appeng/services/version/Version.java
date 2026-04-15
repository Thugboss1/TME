// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

public interface Version
{
    int revision();
    
    Channel channel();
    
    int build();
    
    boolean isNewerAs(final Version p0);
    
    String formatted();
}
