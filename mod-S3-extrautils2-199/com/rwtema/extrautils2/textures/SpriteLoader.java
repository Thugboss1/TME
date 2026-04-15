// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import net.minecraft.client.renderer.texture.PngSizeInfo;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.resources.data.AnimationFrame;
import com.google.common.collect.Lists;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import java.awt.image.BufferedImage;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import com.rwtema.extrautils2.compatibility.TextureAtlasSpriteCompat;

public abstract class SpriteLoader extends TextureAtlasSpriteCompat
{
    public SpriteLoader(final String spriteName) {
        super(spriteName);
    }
    
    public final boolean hasCustomLoader(final IResourceManager manager, final ResourceLocation location) {
        return true;
    }
    
    @Override
    public abstract boolean load(final IResourceManager p0, final ResourceLocation p1);
    
    protected void loadSprite(final BufferedImage[] images, final AnimationMetadataSection meta) {
        final int i = images[0].getWidth();
        final int j = images[0].getHeight();
        this.field_130223_c = i;
        this.field_130224_d = j;
        final int[][] aint = new int[images.length][];
        for (int k = 0; k < images.length; ++k) {
            final BufferedImage bufferedimage = images[k];
            if (bufferedimage != null) {
                if (k > 0 && (bufferedimage.getWidth() != i >> k || bufferedimage.getHeight() != j >> k)) {
                    throw new RuntimeException(String.format("Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", k, bufferedimage.getWidth(), bufferedimage.getHeight(), i >> k, j >> k));
                }
                aint[k] = new int[bufferedimage.getWidth() * bufferedimage.getHeight()];
                bufferedimage.getRGB(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight(), aint[k], 0, bufferedimage.getWidth());
            }
        }
        if (meta == null) {
            if (j != i) {
                throw new RuntimeException("broken aspect ratio and not an animation");
            }
            this.field_110976_a.add(aint);
        }
        else {
            final int j2 = j / i;
            this.field_130224_d = this.field_130223_c;
            if (meta.func_110473_c() > 0) {
                for (final int i2 : meta.func_130073_e()) {
                    if (i2 >= j2) {
                        throw new RuntimeException("invalid frameindex " + i2);
                    }
                    this.func_130099_d(i2);
                    this.field_110976_a.set(i2, func_147962_a(aint, i, i, i2));
                }
                this.field_110982_k = meta;
            }
            else {
                final List<AnimationFrame> list = Lists.newArrayList();
                for (int l1 = 0; l1 < j2; ++l1) {
                    this.field_110976_a.add(func_147962_a(aint, i, i, l1));
                    list.add(new AnimationFrame(l1, -1));
                }
                this.field_110982_k = new AnimationMetadataSection((List)list, this.field_130223_c, this.field_130224_d, meta.func_110469_d(), meta.func_177219_e());
            }
        }
    }
    
    public void func_188538_a(final PngSizeInfo sizeInfo, final boolean p_188538_2_) throws IOException {
        super.func_188538_a(sizeInfo, p_188538_2_);
    }
    
    public void func_188539_a(final IResource resource, final int p_188539_2_) throws IOException {
        final BufferedImage bufferedimage = TextureUtil.func_177053_a(resource.func_110527_b());
        final int[][] aint = new int[p_188539_2_][];
        aint[0] = new int[bufferedimage.getWidth() * bufferedimage.getHeight()];
        bufferedimage.getRGB(0, 0, bufferedimage.getWidth(), bufferedimage.getHeight(), aint[0], 0, bufferedimage.getWidth());
        this.field_110976_a.add(aint);
    }
}
