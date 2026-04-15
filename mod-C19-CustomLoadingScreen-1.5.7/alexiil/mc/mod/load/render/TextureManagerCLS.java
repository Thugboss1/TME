// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.ITextureObject;
import java.util.HashSet;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import net.minecraft.client.renderer.texture.TextureManager;

public class TextureManagerCLS extends TextureManager
{
    private final Set<ResourceLocation> textures;
    
    public TextureManagerCLS(final IResourceManager resourceManager) {
        super(resourceManager);
        this.textures = new HashSet<ResourceLocation>();
    }
    
    public void func_110577_a(final ResourceLocation resource) {
        super.func_110577_a(resource);
        this.textures.add(resource);
    }
    
    public void func_147645_c(final ResourceLocation textureLocation) {
        super.func_147645_c(textureLocation);
        this.textures.remove(textureLocation);
    }
    
    public boolean func_110579_a(final ResourceLocation textureLocation, final ITextureObject textureObj) {
        this.textures.add(textureLocation);
        return super.func_110579_a(textureLocation, textureObj);
    }
    
    public boolean func_110580_a(final ResourceLocation textureLocation, final ITickableTextureObject textureObj) {
        this.textures.add(textureLocation);
        return super.func_110580_a(textureLocation, textureObj);
    }
    
    public void deleteAll() {
        for (final ResourceLocation location : this.textures.toArray(new ResourceLocation[0])) {
            this.func_147645_c(location);
        }
    }
}
