// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;

public interface ITexBindable
{
    int getGLId();
    
    default void bind() {
        GlStateManager.func_179144_i(this.getGLId());
    }
    
    default void delete() {
        GlStateManager.func_179150_h(this.getGLId());
    }
    
    default ITexBindable ofGLTex(final int tex) {
        return () -> tex;
    }
    
    default ITexBindable ofMCTex(final ResourceLocation tex) {
        ITextureObject itextureobject = Minecraft.func_71410_x().func_110434_K().field_110585_a.get(tex);
        if (itextureobject == null) {
            itextureobject = (ITextureObject)new SimpleTexture(tex);
            Minecraft.func_71410_x().func_110434_K().func_110579_a(tex, itextureobject);
        }
        final int gl = itextureobject.func_110552_b();
        return () -> gl;
    }
}
