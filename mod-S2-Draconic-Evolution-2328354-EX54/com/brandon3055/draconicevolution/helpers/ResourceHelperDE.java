// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.helpers;

import java.util.Locale;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class ResourceHelperDE
{
    private static ResourceLocation vanillaParticles;
    private static Map<String, ResourceLocation> cachedResources;
    public static final String RESOURCE_PREFIX;
    
    public static void bindTexture(final ResourceLocation texture) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
    }
    
    public static ResourceLocation getResource(final String rs) {
        if (!ResourceHelperDE.cachedResources.containsKey(rs)) {
            ResourceHelperDE.cachedResources.put(rs, new ResourceLocation(ResourceHelperDE.RESOURCE_PREFIX + rs));
        }
        return ResourceHelperDE.cachedResources.get(rs);
    }
    
    public static ResourceLocation getResourceRAW(final String rs) {
        if (!ResourceHelperDE.cachedResources.containsKey(rs)) {
            ResourceHelperDE.cachedResources.put(rs, new ResourceLocation(rs));
        }
        return ResourceHelperDE.cachedResources.get(rs);
    }
    
    public static void bindTexture(final String rs) {
        bindTexture(getResource(rs));
    }
    
    static {
        ResourceHelperDE.cachedResources = new HashMap<String, ResourceLocation>();
        RESOURCE_PREFIX = "draconicevolution".toLowerCase(Locale.ENGLISH) + ":";
    }
}
