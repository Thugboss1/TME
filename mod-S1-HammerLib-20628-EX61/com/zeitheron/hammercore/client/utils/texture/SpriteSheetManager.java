// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public class SpriteSheetManager
{
    private static HashMap<String, SpriteSheet> spriteSheets;
    
    public static SpriteSheet getSheet(final ResourceLocation resource) {
        return getSheet(16, 16, resource);
    }
    
    public static SpriteSheet getSheet(final int tilesX, final int tilesY, final ResourceLocation resource) {
        SpriteSheet sheet = SpriteSheetManager.spriteSheets.get(resource.toString());
        if (sheet == null) {
            SpriteSheetManager.spriteSheets.put(resource.toString(), sheet = new SpriteSheet(tilesX, tilesY, resource));
        }
        return sheet;
    }
    
    static {
        SpriteSheetManager.spriteSheets = new HashMap<String, SpriteSheet>();
    }
    
    @SideOnly(Side.CLIENT)
    public static class SpriteSheet implements TextureUtils.IIconRegister
    {
        private int tilesX;
        private int tilesY;
        private ArrayList<Integer> newSprites;
        private TextureSpriteCustom[] sprites;
        private ResourceLocation resource;
        private TextureDataHolder texture;
        private int spriteWidth;
        private int spriteHeight;
        public int atlasIndex;
        
        private SpriteSheet(final int tilesX, final int tilesY, final ResourceLocation textureFile) {
            this.newSprites = new ArrayList<Integer>();
            this.tilesX = tilesX;
            this.tilesY = tilesY;
            this.resource = textureFile;
            this.sprites = new TextureSpriteCustom[tilesX * tilesY];
        }
        
        public void requestIndicies(final int... indicies) {
            for (final int i : indicies) {
                this.setupSprite(i);
            }
        }
        
        @Override
        public void registerIcons(final TextureMap textureMap) {
            if (TextureUtils.refreshTexture(textureMap, this.resource.func_110623_a())) {
                this.reloadTexture();
                for (final TextureSpriteCustom sprite : this.sprites) {
                    if (sprite != null) {
                        textureMap.setTextureEntry((TextureAtlasSprite)sprite);
                    }
                }
            }
            else {
                for (final int i : this.newSprites) {
                    textureMap.setTextureEntry((TextureAtlasSprite)this.sprites[i]);
                }
            }
            this.newSprites.clear();
        }
        
        public TextureSpriteCustom setupSprite(final int i) {
            if (this.sprites[i] == null) {
                final String name = this.resource + "_" + i;
                this.sprites[i] = new TextureSpriteCustom(name).baseFromSheet(this, i);
                this.newSprites.add(i);
            }
            return this.sprites[i];
        }
        
        private void reloadTexture() {
            this.texture = TextureUtils.loadTexture(this.resource);
            this.spriteWidth = this.texture.width / this.tilesX;
            this.spriteHeight = this.texture.height / this.tilesY;
        }
        
        public TextureAtlasSprite getSprite(final int index) {
            final TextureAtlasSprite i = this.sprites[index];
            if (i == null) {
                throw new IllegalArgumentException("Sprite at index: " + index + " from texture file " + this.resource + " was not preloaded.");
            }
            return i;
        }
        
        public TextureDataHolder createSprite(final int spriteIndex) {
            final int sx = spriteIndex % this.tilesX;
            final int sy = spriteIndex / this.tilesX;
            final TextureDataHolder sprite = new TextureDataHolder(this.spriteWidth, this.spriteHeight);
            TextureUtils.copySubImg(this.texture.data, this.texture.width, sx * this.spriteWidth, sy * this.spriteHeight, this.spriteWidth, this.spriteHeight, sprite.data, this.spriteWidth, 0, 0);
            return sprite;
        }
        
        public int spriteWidth() {
            return this.spriteWidth;
        }
        
        public int spriteHeight() {
            return this.spriteHeight;
        }
        
        public TextureSpriteCustom bindTextureFX(final int i, final TextureSpriteFX textureFX) {
            return this.setupSprite(i).addTextureFX(textureFX);
        }
        
        public SpriteSheet selfRegister(final int atlas) {
            TextureUtils.addIconRegister(this);
            return this;
        }
    }
}
