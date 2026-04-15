// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.vertex;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public abstract class SpriteTexture
{
    public abstract void bind();
    
    public abstract TextureAtlasSprite getSprite();
    
    public abstract void setSprite(final TextureAtlasSprite p0);
    
    public static class BlockSpriteTexture extends SpriteTexture
    {
        private TextureAtlasSprite sprite;
        
        @Override
        public void bind() {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        }
        
        @Override
        public TextureAtlasSprite getSprite() {
            return this.sprite;
        }
        
        @Override
        public void setSprite(final TextureAtlasSprite sprite) {
            this.sprite = sprite;
        }
    }
}
