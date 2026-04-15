// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nullable;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.model.ModelBase;
import java.util.UUID;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.client.utils.rendering.WavefrontLoader;
import java.util.Map;
import com.zeitheron.hammercore.client.utils.GLList;
import net.minecraft.client.model.ModelRenderer;

public class ModelRendererWavefront extends ModelRenderer
{
    private boolean compiled;
    private GLList list;
    private final Map<String, Object> renderProperties;
    public final WavefrontLoader.WavefrontMeshProvider meshProvider;
    public float scale;
    private final ResourceLocation texture;
    UUID renderedUUID;
    
    public ModelRendererWavefront(final ModelBase model, final WavefrontLoader.WavefrontMeshProvider meshProvider) {
        this(model, meshProvider, (ResourceLocation)null);
    }
    
    public ModelRendererWavefront(final ModelBase model, final WavefrontLoader.WavefrontMeshProvider meshProvider, final ResourceLocation texture) {
        this(model, meshProvider, texture, null);
    }
    
    public ModelRendererWavefront(final ModelBase model, final WavefrontLoader.WavefrontMeshProvider meshProvider, final TextureAtlasSprite sprite) {
        this(model, meshProvider, (sprite != null) ? TextureMap.field_110575_b : null, (Map<String, Object>)((sprite != null) ? ImmutableMap.builder().put((Object)"uvTransformer", (Object)WavefrontLoader.transformUVToSprite(sprite)).build() : null));
    }
    
    public ModelRendererWavefront(final ModelBase model, final WavefrontLoader.WavefrontMeshProvider meshProvider, @Nullable final ResourceLocation texture, @Nullable final Map<String, Object> renderProperties) {
        super(model);
        this.scale = 0.0f;
        this.meshProvider = meshProvider;
        this.renderProperties = renderProperties;
        this.texture = texture;
    }
    
    public void func_78785_a(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            this.compileDisplayList(scale);
            GlStateManager.func_179109_b(this.field_82906_o, this.field_82908_p, this.field_82907_q);
            if (this.field_78795_f == 0.0f && this.field_78796_g == 0.0f && this.field_78808_h == 0.0f) {
                if (this.field_78800_c == 0.0f && this.field_78797_d == 0.0f && this.field_78798_e == 0.0f) {
                    this.render();
                }
                else {
                    GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                    this.render();
                    GlStateManager.func_179109_b(-this.field_78800_c * scale, -this.field_78797_d * scale, -this.field_78798_e * scale);
                }
            }
            else {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                if (this.field_78808_h != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.field_78796_g != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.field_78795_f != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
                this.render();
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179109_b(-this.field_82906_o, -this.field_82908_p, -this.field_82907_q);
        }
    }
    
    public void render() {
        if (this.texture != null) {
            UtilsFX.bindTexture(this.texture);
        }
        this.list.render();
    }
    
    private void compileDisplayList(final float scale) {
        if (this.compiled) {
            final WavefrontLoader.WavefrontMesh mesh;
            if (this.renderedUUID == null || (mesh = this.meshProvider.getMesh()) == null || this.renderedUUID.equals(mesh.getUniqueId())) {
                return;
            }
            this.compiled = false;
        }
        if (this.scale == 0.0f) {
            this.scale = scale;
        }
        if (this.meshProvider.getMesh() == null) {
            this.compiled = true;
            HammerCore.LOG.error("Wavefront Mesh could not be parsed!!! The model is broken!");
            return;
        }
        if (this.list == null) {
            this.list = new GLList();
        }
        this.list.store(this.meshProvider.withSurprocessor(props -> {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
            GlStateManager.func_179114_b(180.0f, -1.0f, 0.0f, 1.0f);
            return;
        }, props -> GlStateManager.func_179121_F()), this.renderProperties);
        this.compiled = true;
        this.renderedUUID = this.meshProvider.getMesh().getUniqueId();
    }
    
    public void func_78791_b(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            if (!this.compiled) {
                this.compileDisplayList(scale);
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
            if (this.field_78796_g != 0.0f) {
                GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (this.field_78795_f != 0.0f) {
                GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (this.field_78808_h != 0.0f) {
                GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            this.list.render();
            GlStateManager.func_179121_F();
        }
    }
    
    public void func_78794_c(final float scale) {
        if (!this.field_78807_k && this.field_78806_j) {
            if (this.field_78795_f == 0.0f && this.field_78796_g == 0.0f && this.field_78808_h == 0.0f) {
                if (this.field_78800_c != 0.0f || this.field_78797_d != 0.0f || this.field_78798_e != 0.0f) {
                    GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                }
            }
            else {
                GlStateManager.func_179109_b(this.field_78800_c * scale, this.field_78797_d * scale, this.field_78798_e * scale);
                if (this.field_78808_h != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78808_h * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (this.field_78796_g != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78796_g * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (this.field_78795_f != 0.0f) {
                    GlStateManager.func_179114_b(this.field_78795_f * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }
    
    public void dispose() {
        if (this.list != null) {
            this.list.delete();
        }
    }
    
    protected void finalize() throws Throwable {
        this.dispose();
        super.finalize();
    }
}
