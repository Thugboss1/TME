// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;

@Retention(AnnotationRetention.RUNTIME)
@Target(allowedTargets = { AnnotationTarget.FIELD, AnnotationTarget.PROPERTY })
@java.lang.annotation.Retention(RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({ ElementType.FIELD })
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u001c\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006R\t\u0010\u0004\u001a\u00020\u0003¢\u0006\u0000R\t\u0010\u0005\u001a\u00020\u0006¢\u0006\u0000R\t\u0010\u0002\u001a\u00020\u0003¢\u0006\u0000¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/config/ConfigFlag;", "", "description", "", "category", "default", "", "tesla-core-lib" })
public @interface ConfigFlag {
    String description();
    
    String category() default "flags";
    
    boolean default() default false;
}
