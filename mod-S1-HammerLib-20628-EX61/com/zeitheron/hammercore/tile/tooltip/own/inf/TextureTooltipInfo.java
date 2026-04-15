// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own.inf;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.client.utils.texture.TextureAtlasSpriteFull;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.tile.tooltip.own.IRenderableInfo;

public class TextureTooltipInfo implements IRenderableInfo
{
    public ResourceLocation texture;
    public int width;
    public int height;
    
    public TextureTooltipInfo(final ResourceLocation texture, final int width, final int height) {
        this.texture = texture;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public int getWidth() {
        return this.width;
    }
    
    @Override
    public int getHeight() {
        return this.height;
    }
    
    @Override
    public void render(final float x, final float y, final float partialTime) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.texture);
        RenderUtil.drawTexturedModalRect(x, y, TextureAtlasSpriteFull.sprite, this.width, this.height);
    }
}
