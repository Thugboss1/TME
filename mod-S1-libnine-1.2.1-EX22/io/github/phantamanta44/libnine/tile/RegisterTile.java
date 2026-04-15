// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.tile;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface RegisterTile {
    String value();
    
    String[] deps() default {};
}
