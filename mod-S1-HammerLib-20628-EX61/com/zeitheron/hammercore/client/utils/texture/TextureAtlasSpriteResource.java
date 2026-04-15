// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.client.Minecraft;
import java.util.function.Function;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import net.minecraft.client.renderer.texture.PngSizeInfo;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureAtlasSpriteResource extends TextureAtlasSprite
{
    private final ResourceLocation location;
    
    protected TextureAtlasSpriteResource(final ResourceLocation location) {
        super(location.toString());
        this.location = location;
    }
    
    public void func_188538_a(final PngSizeInfo sizeInfo, final boolean p_188538_2_) throws IOException {
    }
    
    public void func_188539_a(final IResource resource, final int mipmaplevels) throws IOException {
    }
    
    public boolean load(final IResourceManager manager, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        return false;
    }
    
    public void bind() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.location);
    }
    
    public float func_94209_e() {
        return 0.0f;
    }
    
    public float func_94212_f() {
        return 1.0f;
    }
    
    public float func_94206_g() {
        return 0.0f;
    }
    
    public float func_94210_h() {
        return 1.0f;
    }
    
    public float func_94214_a(final double u) {
        final float f = this.func_94212_f() - this.func_94209_e();
        return this.func_94209_e() + f * (float)u / 16.0f;
    }
    
    public float func_188537_a(final float u) {
        final float f = this.func_94212_f() - this.func_94209_e();
        return (u - this.func_94209_e()) / f * 16.0f;
    }
    
    public float func_94207_b(final double v) {
        final float f = this.func_94210_h() - this.func_94206_g();
        return this.func_94206_g() + f * (float)v / 16.0f;
    }
    
    public float func_188536_b(final float p_188536_1_) {
        final float f = this.func_94210_h() - this.func_94206_g();
        return (p_188536_1_ - this.func_94206_g()) / f * 16.0f;
    }
}
