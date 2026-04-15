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
public @interface DefaultInt {
    int alternateValue() default 0;
    
    String comment() default "";
    
    boolean hasAlternate() default false;
    
    int maxValue() default Integer.MAX_VALUE;
    
    int minValue() default Integer.MIN_VALUE;
    
    String name() default "";
    
    int value();
}
