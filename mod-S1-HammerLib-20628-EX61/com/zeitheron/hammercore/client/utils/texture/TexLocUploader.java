// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.texture.AbstractTexture;
import java.util.Collection;
import java.util.Arrays;
import com.zeitheron.hammercore.client.utils.texture.def.ImagePuller;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.Minecraft;
import java.awt.image.BufferedImage;
import net.minecraft.util.ResourceLocation;
import java.util.List;

public class TexLocUploader
{
    public static final List<ResourceLocation> cleanup;
    public static final List<Runnable> cleanCallbacks;
    
    public static boolean upload(final ResourceLocation rl, final BufferedImage bi) {
        return Minecraft.func_71410_x().func_110434_K().func_110579_a(rl, (ITextureObject)new BufferedTexture(bi));
    }
    
    public static boolean upload(final ResourceLocation rl, final String url) {
        return Minecraft.func_71410_x().func_110434_K().func_110579_a(rl, (ITextureObject)new URLImageTexture(rl, url));
    }
    
    public static boolean upload(final ResourceLocation rl, final BufferedImage bi, final boolean blur, final boolean clamp) {
        return Minecraft.func_71410_x().func_110434_K().func_110579_a(rl, (ITextureObject)new BufferedTexture(bi, blur, clamp));
    }
    
    static void cleanupAll() {
        HammerCore.LOG.info("Cleaning " + (TexLocUploader.cleanup.size() + ImagePuller.GL_IMAGES.size()) + " textures from VRAM");
        ImagePuller.GL_IMAGES.values().forEach(r -> deleteGlTexture(Minecraft.func_71410_x().func_110434_K().field_110585_a.remove(r)));
        TexLocUploader.cleanup.forEach(r -> deleteGlTexture(Minecraft.func_71410_x().func_110434_K().field_110585_a.remove(r)));
        TexLocUploader.cleanCallbacks.forEach(r -> r.run());
        TexLocUploader.cleanup.clear();
        TexLocUploader.cleanCallbacks.clear();
        HammerCore.LOG.info("Interrupting " + ImagePuller.DWN.size() + " image download threads");
        ImagePuller.DWN.values().forEach(Thread::interrupt);
        ImagePuller.GL_IMAGES.clear();
        ImagePuller.DWN.clear();
    }
    
    public static void cleanupAfterLogoff(final ResourceLocation loca, final Runnable... runnables) {
        TexLocUploader.cleanup.add(loca);
        TexLocUploader.cleanCallbacks.addAll(Arrays.asList(runnables));
    }
    
    public static void deleteGlTexture(final ITextureObject tex) {
        if (tex == null) {
            return;
        }
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (tex instanceof AbstractTexture) {
                ((AbstractTexture)tex).func_147631_c();
            }
            else if (tex.func_110552_b() != -1) {
                TextureUtil.func_147942_a(tex.func_110552_b());
            }
        });
    }
    
    static {
        cleanup = new ArrayList<ResourceLocation>();
        cleanCallbacks = new ArrayList<Runnable>();
    }
}
