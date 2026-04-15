// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config;

import java.util.List;
import java.net.URL;

public interface ConfigOrigin
{
    String description();
    
    String filename();
    
    URL url();
    
    String resource();
    
    int lineNumber();
    
    List<String> comments();
}
