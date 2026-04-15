// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraft.item.ItemStack;

public interface IToolModelProvider
{
    @SideOnly(Side.CLIENT)
    PairKV<TextureAtlasSprite, ResourceLocation> getModels(final ItemStack p0);
}
