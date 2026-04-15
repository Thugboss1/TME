// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.proxy;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import net.minecraft.item.Item;

public class ClientProxy extends CommonProxy
{
    @Override
    public void registerItemRenderer(final Item item, final int meta, final String id) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(Utils.getResourceLocationFromRegistry(item.getRegistryName()), id));
    }
}
