// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.modules;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface BinnieModule {
    String moduleID();
    
    boolean coreModule() default false;
    
    String moduleContainerID();
    
    String name();
    
    String version() default "";
    
    String unlocalizedDescription() default "";
}
