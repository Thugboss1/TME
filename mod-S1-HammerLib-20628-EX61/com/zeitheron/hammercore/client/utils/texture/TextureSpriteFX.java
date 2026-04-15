// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextureSpriteFX
{
    public int[] imageData;
    public int tileSizeBase;
    public int tileSizeSquare;
    public int tileSizeMask;
    public int tileSizeSquareMask;
    public boolean anaglyphEnabled;
    public TextureSpriteCustom texture;
    
    public TextureSpriteFX(final int spriteIndex, final SpriteSheetManager.SpriteSheet sheet) {
        this.tileSizeBase = 16;
        this.tileSizeSquare = 256;
        this.tileSizeMask = 15;
        this.tileSizeSquareMask = 255;
        this.texture = sheet.bindTextureFX(spriteIndex, this);
    }
    
    public TextureSpriteFX(final int size, final String name) {
        this.tileSizeBase = 16;
        this.tileSizeSquare = 256;
        this.tileSizeMask = 15;
        this.tileSizeSquareMask = 255;
        this.texture = new TextureSpriteCustom(name).blank(size).selfRegister().addTextureFX(this);
    }
    
    public TextureSpriteFX setAtlas(final int index) {
        this.texture.atlasIndex = index;
        return this;
    }
    
    public void setup() {
        this.imageData = new int[this.tileSizeSquare];
    }
    
    public void onTextureDimensionsUpdate(final int width, final int height) {
        if (width != height) {
            throw new IllegalArgumentException("Non-Square textureFX not supported (" + width + ":" + height + ")");
        }
        this.tileSizeBase = width;
        this.tileSizeSquare = this.tileSizeBase * this.tileSizeBase;
        this.tileSizeMask = this.tileSizeBase - 1;
        this.tileSizeSquareMask = this.tileSizeSquare - 1;
        this.setup();
    }
    
    public void update() {
        this.anaglyphEnabled = Minecraft.func_71410_x().field_71474_y.field_74337_g;
        this.onTick();
    }
    
    public void reload(final int pass) {
    }
    
    public void onTick() {
    }
    
    public boolean changed() {
        return true;
    }
}
