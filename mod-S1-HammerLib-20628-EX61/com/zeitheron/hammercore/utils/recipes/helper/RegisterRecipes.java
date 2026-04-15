// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.recipes.helper;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface RegisterRecipes {
    String modid();
}
