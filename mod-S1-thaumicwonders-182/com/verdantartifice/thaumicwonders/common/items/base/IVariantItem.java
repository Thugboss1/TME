// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.base;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;

public interface IVariantItem
{
    Item getItem();
    
    default String[] getVariantNames() {
        return new String[] { "normal" };
    }
    
    default int[] getVariantMeta() {
        return new int[] { 0 };
    }
    
    default ModelResourceLocation getCustomModelResourceLocation(final String variant) {
        return new ModelResourceLocation("thaumicwonders:" + variant);
    }
}
