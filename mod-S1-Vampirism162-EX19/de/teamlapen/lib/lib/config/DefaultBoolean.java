// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface DefaultBoolean {
    boolean alternateValue() default false;
    
    String comment() default "";
    
    boolean hasAlternate() default false;
    
    String name() default "";
    
    boolean value();
}
