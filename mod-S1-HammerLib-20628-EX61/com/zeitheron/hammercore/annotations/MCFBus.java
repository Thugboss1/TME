// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.annotations;

import com.zeitheron.hammercore.utils.EnumSide;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface MCFBus {
    EnumSide side() default EnumSide.UNIVERSAL;
    
    boolean log() default true;
}
