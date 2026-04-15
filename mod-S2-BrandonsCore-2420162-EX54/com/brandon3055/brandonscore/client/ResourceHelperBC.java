// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client;

import java.util.Locale;
import java.util.HashMap;
import net.minecraft.client.Minecraft;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class ResourceHelperBC
{
    private static ResourceLocation vanillaParticles;
    private static Map<String, ResourceLocation> cachedResources;
    public static final String RESOURCE_PREFIX;
    
    public static void bindTexture(final ResourceLocation texture) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
    }
    
    public static ResourceLocation getResource(final String rs) {
        if (!ResourceHelperBC.cachedResources.containsKey(rs)) {
            ResourceHelperBC.cachedResources.put(rs, new ResourceLocation(ResourceHelperBC.RESOURCE_PREFIX + rs));
        }
        return ResourceHelperBC.cachedResources.get(rs);
    }
    
    public static ResourceLocation getResourceRAW(final String rs) {
        if (!ResourceHelperBC.cachedResources.containsKey(rs)) {
            ResourceHelperBC.cachedResources.put(rs, new ResourceLocation(rs));
        }
        return ResourceHelperBC.cachedResources.get(rs);
    }
    
    public static void bindTexture(final String rs) {
        bindTexture(getResource(rs));
    }
    
    static {
        ResourceHelperBC.cachedResources = new HashMap<String, ResourceLocation>();
        RESOURCE_PREFIX = "brandonscore".toLowerCase(Locale.ENGLISH) + ":";
    }
}
