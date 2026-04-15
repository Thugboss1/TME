// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block.properties;

import net.minecraftforge.common.property.IUnlistedProperty;
import com.jaquadro.minecraft.chameleon.model.ModelData;

public class UnlistedModelData<T extends ModelData> implements IUnlistedProperty<T>
{
    private final Class<T> valueClass;
    
    public static <T extends ModelData> UnlistedModelData<T> create(final Class<T> clazz) {
        return new UnlistedModelData<T>(clazz);
    }
    
    protected UnlistedModelData(final Class<T> clazz) {
        this.valueClass = clazz;
    }
    
    public String getName() {
        return "modelData";
    }
    
    public boolean isValid(final ModelData value) {
        return true;
    }
    
    public Class<T> getType() {
        return this.valueClass;
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
}
