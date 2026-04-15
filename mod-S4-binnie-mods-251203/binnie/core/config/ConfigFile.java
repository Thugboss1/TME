// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.config;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface ConfigFile {
    String filename();
}
