// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

public interface IItemUpgradeable
{
    int getDefaultMaxCharge();
    
    int getDefaultTier();
    
    int getDefaultTransferLimit();
    
    int getItemTier();
    
    int getMaxUpgradeableCharge();
    
    int getMaxUpgradeableTransfer();
}
