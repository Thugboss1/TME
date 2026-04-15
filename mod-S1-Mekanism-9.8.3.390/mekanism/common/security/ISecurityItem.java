// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.security;

import net.minecraft.item.ItemStack;

public interface ISecurityItem extends IOwnerItem
{
    ISecurityTile.SecurityMode getSecurity(final ItemStack p0);
    
    void setSecurity(final ItemStack p0, final ISecurityTile.SecurityMode p1);
    
    boolean hasSecurity(final ItemStack p0);
}
