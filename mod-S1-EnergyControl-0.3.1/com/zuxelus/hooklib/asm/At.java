// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface At {
    InjectionPoint point();
    
    Shift shift() default Shift.AFTER;
    
    String target() default "";
    
    int ordinal() default -1;
}
