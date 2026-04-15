// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.MultipartBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.multipart.Selector;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.multipart.Multipart;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;

@SideOnly(Side.CLIENT)
public class MultipartModel implements IModel
{
    private final ResourceLocation location;
    private final Multipart multipart;
    private final ImmutableMap<Selector, IModel> partModels;
    
    public MultipartModel(final ResourceLocation location, final Multipart multipart) throws Exception {
        this.location = location;
        this.multipart = multipart;
        final ImmutableMap.Builder<Selector, IModel> builder = (ImmutableMap.Builder<Selector, IModel>)ImmutableMap.builder();
        for (final Selector selector : multipart.func_188136_a()) {
            builder.put((Object)selector, (Object)new SimpleModel(location, selector.func_188165_a()));
        }
        this.partModels = (ImmutableMap<Selector, IModel>)builder.build();
    }
    
    private MultipartModel(final ResourceLocation location, final Multipart multipart, final ImmutableMap<Selector, IModel> partModels) {
        this.location = location;
        this.multipart = multipart;
        this.partModels = partModels;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableSet.of();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableSet.of();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final MultipartBakedModel.Builder builder = new MultipartBakedModel.Builder();
        for (final Selector selector : this.multipart.func_188136_a()) {
            final IModel model = (IModel)this.partModels.get((Object)selector);
            final IBakedModel bakedModel = model.bake(model.getDefaultState(), format, (Function)bakedTextureGetter);
            builder.func_188648_a(selector.func_188166_a(this.multipart.func_188135_c()), bakedModel);
        }
        return builder.func_188647_a();
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        try {
            final ImmutableMap.Builder<Selector, IModel> builder = (ImmutableMap.Builder<Selector, IModel>)ImmutableMap.builder();
            for (final Selector selector : this.multipart.func_188136_a()) {
                IModel model = (IModel)new SimpleModel(this.location, selector.func_188165_a());
                model = model.retexture((ImmutableMap)textures);
                builder.put((Object)selector, (Object)model);
            }
            return (IModel)new MultipartModel(this.location, this.multipart, (ImmutableMap<Selector, IModel>)builder.build());
        }
        catch (final Exception e) {
            return (IModel)this;
        }
    }
    
    public Multipart getMultipart() {
        return this.multipart;
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
}
