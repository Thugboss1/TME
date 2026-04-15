// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import codechicken.lib.texture.TextureUtils;

public class CCIconRegister implements TextureUtils.IIconRegister
{
    public static ArrayList<ResourceLocation> locations;
    
    @Override
    public void registerIcons(final TextureMap textureMap) {
        for (final ResourceLocation texture : CCIconRegister.locations) {
            textureMap.func_174942_a(texture);
        }
    }
    
    public static void registerTexture(final String texture) {
        registerTexture(new ResourceLocation(texture));
    }
    
    public static void registerTexture(final ResourceLocation location) {
        CCIconRegister.locations.add(location);
    }
    
    public static void registerBlockTexture(final String string) {
        registerBlockTexture(new ResourceLocation(string));
    }
    
    public static void registerBlockTexture(final ResourceLocation location) {
        registerTexture(new ResourceLocation(location.func_110624_b(), "blocks/" + location.func_110623_a()));
    }
    
    public static void registerItemTexture(final String string) {
        registerItemTexture(new ResourceLocation(string));
    }
    
    public static void registerItemTexture(final ResourceLocation location) {
        registerTexture(new ResourceLocation(location.func_110624_b(), "items/" + location.func_110623_a()));
    }
    
    static {
        CCIconRegister.locations = new ArrayList<ResourceLocation>();
        TextureUtils.addIconRegister(new CCIconRegister());
    }
}
