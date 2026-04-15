// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.mod;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleLoader {
    String value() default "";
    
    String requiredModid() default "hammercore";
}
