// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;

public interface IDrawerAttributesModifiable extends IDrawerAttributes
{
    default boolean setIsConcealed(final boolean state) {
        return false;
    }
    
    default boolean setItemLocked(final LockAttribute attr, final boolean isLocked) {
        return false;
    }
    
    default boolean setIsShowingQuantity(final boolean state) {
        return false;
    }
    
    default boolean setIsSealed(final boolean state) {
        return false;
    }
    
    default boolean setIsVoid(final boolean state) {
        return false;
    }
    
    default boolean setIsUnlimitedStorage(final boolean state) {
        return false;
    }
    
    default boolean setIsUnlimitedVending(final boolean state) {
        return false;
    }
    
    default boolean setIsDictConvertible(final boolean state) {
        return false;
    }
}
