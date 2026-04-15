// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.block.properties;

import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.tileentity.TileEntity;

public class UnlistedTileEntity<T extends TileEntity> implements IUnlistedProperty<T>
{
    private final Class<T> valueClass;
    
    public static <T extends TileEntity> UnlistedTileEntity<T> create(final Class<T> clazz) {
        return new UnlistedTileEntity<T>(clazz);
    }
    
    protected UnlistedTileEntity(final Class<T> clazz) {
        this.valueClass = clazz;
    }
    
    public String getName() {
        return "tileEntity";
    }
    
    public boolean isValid(final TileEntity value) {
        return true;
    }
    
    public Class<T> getType() {
        return this.valueClass;
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
}
