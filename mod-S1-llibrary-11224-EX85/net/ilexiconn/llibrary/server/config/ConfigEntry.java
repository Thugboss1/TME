// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Deprecated
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface ConfigEntry {
    String name() default "";
    
    String comment() default "";
    
    String category() default "general";
    
    String minValue() default "";
    
    String maxValue() default "";
    
    String[] validValues() default { "" };
}
