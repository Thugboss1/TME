// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api.module;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface MagicBeesModule {
    String owner();
    
    String name();
    
    String modDependencies() default "";
}
