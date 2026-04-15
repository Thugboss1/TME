// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;

public class IconUtil
{
    public static TextureAtlasSprite getIconFromStack(final ItemStack stack) {
        if (stack == null) {
            return null;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (block == null) {
            return null;
        }
        final IBlockState matState = block.func_176203_a(stack.func_77960_j());
        final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
        final IBakedModel model = dispatcher.func_175023_a().func_178125_b(matState);
        return model.func_177554_e();
    }
}
