// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface ModConfigProperty {
    String name();
    
    String category();
    
    String comment() default "";
    
    boolean requiresMCRestart() default false;
    
    boolean requiresWorldRestart() default false;
    
    boolean requiresSync() default false;
    
    boolean autoSync() default false;
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface ListRestrictions {
        int maxLength() default Integer.MAX_VALUE;
        
        boolean fixedLength() default false;
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface ValidValues {
        String[] values();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface MinMax {
        String min() default "-2147483648";
        
        String max() default "2147483647";
    }
}
