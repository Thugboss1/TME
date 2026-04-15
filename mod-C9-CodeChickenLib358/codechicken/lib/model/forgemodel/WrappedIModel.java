// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.forgemodel;

import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.animation.IClip;
import java.util.Optional;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

public class WrappedIModel implements IModel
{
    private IModel wrapped;
    
    public WrappedIModel(final IModel wrapped) {
        this.wrapped = wrapped;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return this.wrapped.getDependencies();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return this.wrapped.getTextures();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return this.wrapped.bake(state, format, (Function)bakedTextureGetter);
    }
    
    public IModelState getDefaultState() {
        return this.wrapped.getDefaultState();
    }
    
    public Optional<? extends IClip> getClip(final String name) {
        return this.wrapped.getClip(name);
    }
    
    public IModel process(final ImmutableMap<String, String> customData) {
        this.wrapped = this.wrapped.process((ImmutableMap)customData);
        return (IModel)this;
    }
    
    public IModel smoothLighting(final boolean value) {
        this.wrapped = this.wrapped.smoothLighting(value);
        return (IModel)this;
    }
    
    public IModel gui3d(final boolean value) {
        this.wrapped = this.wrapped.gui3d(value);
        return (IModel)this;
    }
    
    public IModel uvlock(final boolean value) {
        this.wrapped = this.wrapped.uvlock(value);
        return (IModel)this;
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        this.wrapped = this.wrapped.retexture((ImmutableMap)textures);
        return (IModel)this;
    }
}
