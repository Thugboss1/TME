// 
// Decompiled by Procyon v0.6.0
// 

package invtweaks.api.container;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface ChestContainer {
    boolean showButtons() default true;
    
    int rowSize() default 9;
    
    boolean isLargeChest() default false;
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD })
    public @interface IsLargeCallback {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD })
    public @interface RowSizeCallback {
    }
}
