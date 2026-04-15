// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.nullity;

import javax.annotation.meta.TypeQualifierNickname;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import javax.annotation.Nonnull;
import java.lang.annotation.ElementType;
import javax.annotation.meta.TypeQualifierDefault;
import java.lang.annotation.Documented;

@Documented
@TypeQualifierDefault({ ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER })
@Nonnull
@Target({ ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@TypeQualifierNickname
public @interface NothingIsNullByDefault {
}
