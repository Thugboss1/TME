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
public @interface DefaultDouble {
    double alternateValue() default 0.0;
    
    String comment() default "";
    
    boolean hasAlternate() default false;
    
    double maxValue() default Double.MAX_VALUE;
    
    double minValue() default Double.MIN_VALUE;
    
    String name() default "";
    
    double value();
}
