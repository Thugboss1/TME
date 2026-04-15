// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.renderer.texture.TextureMap;
import scala.collection.mutable.StringBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;

public final class Texture$
{
    public static final Texture$ MODULE$;
    private final ResourceLocation BLOCKS;
    
    static {
        new Texture$();
    }
    
    public ResourceLocation BLOCKS() {
        return this.BLOCKS;
    }
    
    public IconWrapper apply(final ResourceLocation res, final TextureAtlasSprite i) {
        return new IconWrapper(res, i);
    }
    
    public Sprite apply(final ResourceLocation res) {
        Sprite sprite;
        if (res.func_110623_a().endsWith(".png")) {
            sprite = new Sprite(res, package$.MODULE$.Rect(0.0f, 0.0f, 1.0f, 1.0f), 1);
        }
        else {
            final ResourceLocation resource;
            sprite = new Sprite(resource, package$.MODULE$.Rect(0.0f, 0.0f, 1.0f, 1.0f), 1);
            resource = new ResourceLocation(res.func_110624_b(), new StringBuilder().append((Object)"textures/").append((Object)res.func_110623_a()).append((Object)".png").toString());
        }
        return sprite;
    }
    
    public Texture apply(final String path) {
        return this.apply(new ResourceLocation(path));
    }
    
    public Sprite apply(final ResourceLocation res, final BaseRect<Object> r) {
        return new Sprite(res, r, Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final ResourceLocation res, final BaseRect<Object> r, final int scale) {
        return new Sprite(res, r, scale);
    }
    
    public Sprite apply(final ResourceLocation res, final float u1, final float v1, final float w, final float h) {
        return new Sprite(res, package$.MODULE$.Rect(u1, v1, w, h), Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final ResourceLocation res, final float u1, final float v1, final float w, final float h, final int scale) {
        return new Sprite(res, package$.MODULE$.Rect(u1, v1, w, h), scale);
    }
    
    public Sprite apply(final String path, final BaseRect<Object> r) {
        return new Sprite(new ResourceLocation(path), r, Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final String path, final float u1, final float v1, final float w, final float h) {
        return new Sprite(new ResourceLocation(path), package$.MODULE$.Rect(u1, v1, w, h), Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final String domain, final String path, final BaseRect<Object> r) {
        return new Sprite(new ResourceLocation(domain, path), r, Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final String domain, final String path, final float u1, final float v1, final float w, final float h) {
        return new Sprite(new ResourceLocation(domain, path), package$.MODULE$.Rect(u1, v1, w, h), Sprite$.MODULE$.$lessinit$greater$default$3());
    }
    
    public Sprite apply(final String path, final BaseRect<Object> r, final int scale) {
        return new Sprite(new ResourceLocation(path), r, scale);
    }
    
    public Sprite apply(final String path, final float u1, final float v1, final float w, final float h, final int scale) {
        return new Sprite(new ResourceLocation(path), package$.MODULE$.Rect(u1, v1, w, h), scale);
    }
    
    public Sprite apply(final String domain, final String path, final BaseRect<Object> r, final int scale) {
        return new Sprite(new ResourceLocation(domain, path), r, scale);
    }
    
    public Sprite apply(final String domain, final String path, final float u1, final float v1, final float w, final float h, final int scale) {
        return new Sprite(new ResourceLocation(domain, path), package$.MODULE$.Rect(u1, v1, w, h), scale);
    }
    
    public Sprite apply(final ScaledResourceLocation res, final BaseRect<Object> r) {
        return new Sprite(res, r, res.scale());
    }
    
    public Sprite apply(final ScaledResourceLocation res, final float u1, final float v1, final float w, final float h) {
        return new Sprite(res, package$.MODULE$.Rect(u1, v1, w, h), res.scale());
    }
    
    public InterpolatedTexture interpolate(final Texture texture, final BaseRect<Object> rect) {
        return new InterpolatedTexture(texture, rect);
    }
    
    public InterpolatedTexture interpolate(final Texture texture, final float u1, final float v1, final float u2, final float v2) {
        return new InterpolatedTexture(texture, package$.MODULE$.Rect(u1, v1, u2 - u1, v2 - v1));
    }
    
    private Texture$() {
        MODULE$ = this;
        this.BLOCKS = TextureMap.field_110575_b;
    }
}
