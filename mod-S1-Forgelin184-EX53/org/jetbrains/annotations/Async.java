// 
// Decompiled by Procyon v0.6.0
// 

package org.jetbrains.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

public interface Async
{
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER })
    public @interface Execute {
    }
    
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER })
    public @interface Schedule {
    }
}
