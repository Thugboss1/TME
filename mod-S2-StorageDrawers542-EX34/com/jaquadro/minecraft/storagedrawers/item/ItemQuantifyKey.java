// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.core.ModCreativeTabs;

public class ItemQuantifyKey extends ItemKey
{
    public ItemQuantifyKey(final String registryName, final String unlocalizedName) {
        this.setRegistryName(registryName);
        this.func_77655_b(unlocalizedName);
        this.func_77637_a(ModCreativeTabs.tabStorageDrawers);
        this.func_77656_e(0);
    }
    
    @Override
    protected void handleDrawerAttributes(final IDrawerAttributesModifiable attrs) {
        attrs.setIsShowingQuantity(!attrs.isShowingQuantity());
    }
}
