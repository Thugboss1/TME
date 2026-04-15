// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.registry;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemBlock;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface ModFeature {
    String name();
    
    boolean isActive() default true;
    
    boolean canBeDisabled() default true;
    
    String[] variantMap() default {};
    
    String stateOverride() default "";
    
    boolean hasItemBlock() default true;
    
    Class<? extends ItemBlock> itemBlock() default ItemBlock.class;
    
    Class<? extends TileEntity> tileEntity() default TileEntity.class;
    
    int cTab() default 0;
}
