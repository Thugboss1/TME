// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.util;

import net.minecraft.util.ResourceLocation;

public class TextureUtils
{
    public static final String TEXTURES_BASE_PATH = "textures";
    
    public static ResourceLocation completeResourceLocation(final ResourceLocation location, final int mode) {
        return (mode == 0) ? new ResourceLocation(location.func_110624_b(), String.format("%s/%s%s", "textures", location.func_110623_a(), ".png")) : new ResourceLocation(location.func_110624_b(), String.format("%s/mipmaps/%s.%d%s", "textures", location.func_110623_a(), mode, ".png"));
    }
}
