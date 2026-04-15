// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import java.util.HashMap;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import com.brandon3055.brandonscore.handlers.FileHandler;
import java.io.File;
import java.util.Map;

public class DLRSCache
{
    public static final DLResourceLocation DOWNLOADING_TEXTURE;
    private static Map<String, DLResourceLocation> resourceCache;
    private static File cacheFolder;
    
    public static void initialize() {
        (DLRSCache.cacheFolder = new File(FileHandler.brandon3055Folder, "ResourceCache")).mkdirs();
    }
    
    public static DLResourceLocation getResource(final String url) {
        if (!DLRSCache.resourceCache.containsKey(url)) {
            final DLResourceLocation resourceLocation = new DLResourceLocation("brandonscore".toLowerCase(Locale.ENGLISH), url);
            final TextureManager texturemanager = Minecraft.func_71410_x().func_110434_K();
            final File cache = new File(DLRSCache.cacheFolder, "Cache-" + url.hashCode() + ".png");
            final ThreadedImageDownloader downloader = new ThreadedImageDownloader(cache, url, DLRSCache.DOWNLOADING_TEXTURE, null);
            downloader.setDlLocation(resourceLocation);
            texturemanager.func_110579_a((ResourceLocation)resourceLocation, (ITextureObject)downloader);
            DLRSCache.resourceCache.put(url, resourceLocation);
        }
        return DLRSCache.resourceCache.get(url);
    }
    
    public static void clearResourceCache() {
        DLRSCache.resourceCache.clear();
    }
    
    public static void clearFileCache() {
        clearResourceCache();
        final File[] files = DLRSCache.cacheFolder.listFiles();
        if (files != null) {
            for (final File file : files) {
                if (file.getName().startsWith("Cache-") || file.getName().startsWith("Cache#")) {
                    file.delete();
                }
            }
        }
    }
    
    public static void clearResourceCache(final String url) {
        DLRSCache.resourceCache.remove(url);
    }
    
    public static void clearFileCache(final String url) {
        clearResourceCache(url);
        final File[] files = DLRSCache.cacheFolder.listFiles();
        if (files != null) {
            for (final File file : files) {
                if (file.getName().equals("Cache-" + url.hashCode() + ".png") || file.getName().equals("Cache#" + url.hashCode() + ".png")) {
                    file.delete();
                    return;
                }
            }
        }
    }
    
    static {
        DOWNLOADING_TEXTURE = new DLResourceLocation("brandonscore".toLowerCase(Locale.ENGLISH), "textures/loading_texture.png");
        DLRSCache.DOWNLOADING_TEXTURE.height = 16;
        DLRSCache.DOWNLOADING_TEXTURE.width = 16;
        DLRSCache.DOWNLOADING_TEXTURE.sizeSet = true;
        DLRSCache.resourceCache = new HashMap<String, DLResourceLocation>();
    }
}
