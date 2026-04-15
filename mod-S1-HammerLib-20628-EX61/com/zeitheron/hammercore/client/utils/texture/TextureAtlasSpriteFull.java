// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureAtlasSpriteFull extends TextureAtlasSprite
{
    public static final TextureAtlasSpriteFull sprite;
    
    protected TextureAtlasSpriteFull(final String spriteName) {
        super(spriteName);
        this.field_130223_c = 256;
        this.func_110971_a(this.field_130224_d = 256, 256, 0, 0, false);
    }
    
    public float func_94209_e() {
        this.field_130223_c = 256;
        this.func_110971_a(this.field_130224_d = 256, 256, 0, 0, false);
        return super.func_94209_e();
    }
    
    public float func_94206_g() {
        return super.func_94206_g();
    }
    
    public float func_94212_f() {
        return super.func_94212_f();
    }
    
    public float func_94210_h() {
        return super.func_94210_h();
    }
    
    static {
        sprite = new TextureAtlasSpriteFull("full");
    }
}
