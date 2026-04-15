// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.obj;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;
import com.google.common.collect.ImmutableMap;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.annotation.Nonnull;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.obj.OBJModel;

public class MekanismOBJModel extends OBJModel
{
    private OBJModelType modelType;
    private ResourceLocation location;
    
    public MekanismOBJModel(final OBJModelType type, final OBJModel.MaterialLibrary matLib, final ResourceLocation modelLocation) {
        super(matLib, modelLocation);
        this.modelType = type;
        this.location = modelLocation;
    }
    
    @Nonnull
    public IBakedModel bake(@Nonnull final IModelState state, @Nonnull final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IBakedModel preBaked = super.bake(state, format, (Function)bakedTextureGetter);
        if (this.modelType == OBJModelType.GLOW_PANEL) {
            return (IBakedModel)new GlowPanelModel(preBaked, this, state, format, OBJBakedModelBase.getTexturesForOBJModel(preBaked), null);
        }
        if (this.modelType == OBJModelType.TRANSMITTER) {
            return (IBakedModel)new TransmitterModel(preBaked, this, state, format, OBJBakedModelBase.getTexturesForOBJModel(preBaked), null);
        }
        return preBaked;
    }
    
    @Nonnull
    public IModel process(@Nonnull final ImmutableMap<String, String> customData) {
        return (IModel)new MekanismOBJModel(this.modelType, this.getMatLib(), this.location);
    }
    
    @Nonnull
    public IModel retexture(@Nonnull final ImmutableMap<String, String> textures) {
        return (IModel)new MekanismOBJModel(this.modelType, this.getMatLib().makeLibWithReplacements((ImmutableMap)textures), this.location);
    }
    
    @Nonnull
    public Collection<ResourceLocation> getTextures() {
        return super.getTextures().stream().filter(r -> !r.func_110623_a().startsWith("#")).collect((Collector<? super Object, ?, Collection<ResourceLocation>>)Collectors.toList());
    }
    
    public enum OBJModelType
    {
        GLOW_PANEL, 
        TRANSMITTER;
    }
}
