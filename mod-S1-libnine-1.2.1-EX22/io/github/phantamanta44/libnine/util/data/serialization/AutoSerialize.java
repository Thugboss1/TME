// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data.serialization;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface AutoSerialize {
    String value() default "";
    
    boolean sync() default true;
}
