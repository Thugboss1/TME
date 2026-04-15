// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.modules;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface ForestryModule {
    String moduleID();
    
    String containerID();
    
    String name();
    
    String author() default "";
    
    String url() default "";
    
    String help() default "";
    
    String lootTable() default "";
    
    boolean coreModule() default false;
    
    String version() default "";
    
    String unlocalizedDescription() default "";
}
