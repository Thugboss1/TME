// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.utils.datastructures.WeakSet;

public class CachedRenderers
{
    private static final WeakSet<IClientClearCache> cachedRenderers;
    
    public static void register(final IClientClearCache clientClearCache) {
        synchronized (CachedRenderers.cachedRenderers) {
            CachedRenderers.cachedRenderers.add(clientClearCache);
        }
    }
    
    static {
        cachedRenderers = new WeakSet<IClientClearCache>();
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new IResourceManagerReloadListener() {
                    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
                        synchronized (CachedRenderers.cachedRenderers) {
                            for (final IClientClearCache cachedRenderer : CachedRenderers.cachedRenderers) {
                                cachedRenderer.clientClear();
                            }
                        }
                    }
                });
            }
        });
    }
}
