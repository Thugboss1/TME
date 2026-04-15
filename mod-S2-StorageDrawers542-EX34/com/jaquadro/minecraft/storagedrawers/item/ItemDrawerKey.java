// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;

public class ItemDrawerKey extends ItemKey
{
    public ItemDrawerKey(final String registryName, final String unlocalizedName) {
        this.setRegistryName(registryName);
        this.func_77655_b(unlocalizedName);
        this.func_77637_a(ModCreativeTabs.tabStorageDrawers);
        this.func_77656_e(0);
    }
    
    @Override
    protected void handleDrawerAttributes(final IDrawerAttributesModifiable attrs) {
        final boolean locked = attrs.isItemLocked(LockAttribute.LOCK_POPULATED);
        attrs.setItemLocked(LockAttribute.LOCK_EMPTY, !locked);
        attrs.setItemLocked(LockAttribute.LOCK_POPULATED, !locked);
    }
}
