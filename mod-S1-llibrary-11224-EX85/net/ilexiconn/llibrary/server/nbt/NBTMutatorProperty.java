// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.nbt;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface NBTMutatorProperty {
    Class<?> type();
    
    String name() default "";
    
    String setter() default "";
    
    String getter() default "";
}
