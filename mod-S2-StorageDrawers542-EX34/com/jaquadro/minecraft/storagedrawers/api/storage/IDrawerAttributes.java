// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;

public interface IDrawerAttributes
{
    default boolean canItemLock(final LockAttribute attr) {
        return false;
    }
    
    default boolean isItemLocked(final LockAttribute attr) {
        return false;
    }
    
    default boolean isConcealed() {
        return false;
    }
    
    default boolean isSealed() {
        return false;
    }
    
    default boolean isShowingQuantity() {
        return false;
    }
    
    default boolean isVoid() {
        return false;
    }
    
    default boolean isUnlimitedStorage() {
        return false;
    }
    
    default boolean isUnlimitedVending() {
        return false;
    }
    
    default boolean isDictConvertible() {
        return false;
    }
}
