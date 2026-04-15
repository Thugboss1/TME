// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.function.Consumer;
import net.minecraft.util.EnumFacing;

public interface IMultipartBaked
{
    default boolean acceptsFacing(final EnumFacing facing) {
        return facing != null;
    }
    
    @SideOnly(Side.CLIENT)
    default void generateBakedQuads(final Consumer<BakedQuad> quadConsumer, final Function<String, TextureAtlasSprite> spriteFunction, final FaceBakery bakery, @Nullable final EnumFacing side, final long rand, final int startTintIndex) {
    }
    
    default int getBakedModelTintCount() {
        return 0;
    }
    
    default int getColorByTint(final int tintIndex) {
        return 16777215;
    }
}
