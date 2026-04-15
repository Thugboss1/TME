// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.script;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
public @interface ScriptMethodDocumentation {
    String args() default "";
    
    String usage();
    
    String defaultValues() default "";
    
    String notes() default "";
}
