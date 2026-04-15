// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Iterator;
import java.util.function.Function;
import net.minecraft.client.settings.GameSettings;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResourceManager;
import java.io.IOException;
import net.minecraft.client.renderer.texture.PngSizeInfo;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureSpriteCustom extends TextureAtlasSprite implements TextureUtils.IIconRegister
{
    private int spriteIndex;
    private SpriteSheetManager.SpriteSheet spriteSheet;
    private TextureSpriteFX textureFX;
    private int mipmapLevels;
    private int rawWidth;
    private int rawHeight;
    private int blankSize;
    private ArrayList<TextureDataHolder> baseTextures;
    private boolean selfRegister;
    public int atlasIndex;
    
    public static TextureSpriteCustom createSprite(final ResourceLocation path) {
        final TextureSpriteCustom sprite = SpriteSheetManager.getSheet(path).setupSprite(0);
        TextureFXManager.INSTANCE.registerIcon(path.toString(), sprite);
        return sprite;
    }
    
    public void resetFX(final int pass) {
        if (this.textureFX != null) {
            this.textureFX.reload(pass);
        }
    }
    
    protected TextureSpriteCustom(final String par1) {
        super(par1);
        this.blankSize = -1;
    }
    
    public TextureSpriteCustom addTexture(final TextureDataHolder t) {
        if (this.baseTextures == null) {
            this.baseTextures = new ArrayList<TextureDataHolder>();
        }
        this.baseTextures.add(t);
        return this;
    }
    
    public TextureSpriteCustom baseFromSheet(final SpriteSheetManager.SpriteSheet spriteSheet, final int spriteIndex) {
        this.spriteSheet = spriteSheet;
        this.spriteIndex = spriteIndex;
        return this;
    }
    
    public TextureSpriteCustom addTextureFX(final TextureSpriteFX fx) {
        this.textureFX = fx;
        return this;
    }
    
    public void func_110971_a(final int sheetWidth, final int sheetHeight, final int originX, final int originY, final boolean rotated) {
        super.func_110971_a(sheetWidth, sheetHeight, originX, originY, rotated);
        if (this.textureFX != null) {
            this.textureFX.onTextureDimensionsUpdate(this.field_130223_c, this.field_130224_d);
        }
    }
    
    public void func_94219_l() {
        if (this.textureFX != null) {
            this.textureFX.update();
            if (this.textureFX.changed()) {
                int[][] mipmaps = new int[this.mipmapLevels + 1][];
                mipmaps[0] = this.textureFX.imageData;
                mipmaps = TextureUtil.func_147949_a(this.mipmapLevels, this.field_130223_c, mipmaps);
                TextureUtil.func_147955_a(mipmaps, this.field_130223_c, this.field_130224_d, this.field_110975_c, this.field_110974_d, false, false);
            }
        }
    }
    
    public void func_188538_a(final PngSizeInfo sizeInfo, final boolean animationMeta) {
        this.rawWidth = sizeInfo.field_188533_a;
        this.rawHeight = sizeInfo.field_188534_b;
        try {
            super.func_188538_a(sizeInfo, false);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void func_147963_d(final int p_147963_1_) {
        super.func_147963_d(p_147963_1_);
        this.mipmapLevels = p_147963_1_;
    }
    
    public boolean hasCustomLoader(final IResourceManager manager, final ResourceLocation location) {
        return true;
    }
    
    public void addFrame(final int[] data, final int width, final int height) {
        final GameSettings settings = Minecraft.func_71410_x().field_71474_y;
        final BufferedImage[] images = new BufferedImage[settings.field_151442_I + 1];
        (images[0] = new BufferedImage(width, height, 2)).setRGB(0, 0, width, height, data, 0, width);
        this.func_130102_n();
        this.field_130223_c = images[0].getWidth();
        this.field_130224_d = images[0].getHeight();
        final int[][] aInt = new int[settings.field_151442_I + 1][];
        aInt[0] = new int[images[0].getWidth() * images[0].getHeight()];
        images[0].getRGB(0, 0, images[0].getWidth(), images[0].getHeight(), aInt[0], 0, images[0].getWidth());
        this.field_110976_a.add(aInt);
    }
    
    public boolean load(final IResourceManager manager, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        if (this.baseTextures != null) {
            for (final TextureDataHolder tex : this.baseTextures) {
                this.addFrame(tex.data, tex.width, tex.height);
            }
        }
        else if (this.spriteSheet != null) {
            final TextureDataHolder tex2 = this.spriteSheet.createSprite(this.spriteIndex);
            this.addFrame(tex2.data, tex2.width, tex2.height);
        }
        else if (this.blankSize > 0) {
            this.addFrame(new int[this.blankSize * this.blankSize], this.blankSize, this.blankSize);
        }
        if (this.field_110976_a.isEmpty()) {
            throw new RuntimeException("No base frame for texture: " + this.func_94215_i());
        }
        return false;
    }
    
    public boolean func_130098_m() {
        return this.textureFX != null || super.func_130098_m();
    }
    
    public int func_110970_k() {
        if (this.textureFX != null) {
            return 1;
        }
        return super.func_110970_k();
    }
    
    public TextureSpriteCustom blank(final int size) {
        this.blankSize = size;
        return this;
    }
    
    public TextureSpriteCustom selfRegister() {
        this.selfRegister = true;
        TextureUtils.addIconRegister(this);
        return this;
    }
    
    public void registerIcons(final TextureMap textureMap) {
        textureMap.setTextureEntry((TextureAtlasSprite)this);
    }
}
