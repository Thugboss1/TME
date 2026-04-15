// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

public interface IntegrationModule
{
    void init();
    
    @Target({ ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Register {
        String value();
    }
}
