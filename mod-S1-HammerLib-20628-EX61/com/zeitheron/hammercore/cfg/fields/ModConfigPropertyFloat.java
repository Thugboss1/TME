// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.fields;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface ModConfigPropertyFloat {
    String category();
    
    String name();
    
    String comment();
    
    float defaultValue();
    
    float min();
    
    float max();
}
