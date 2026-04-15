// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

public interface IFractionalDrawer extends IDrawer
{
    int getConversionRate();
    
    int getStoredItemRemainder();
    
    boolean isSmallestUnit();
}
