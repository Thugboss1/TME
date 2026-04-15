// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.model;

import java.util.concurrent.ExecutionException;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import io.github.phantamanta44.libnine.util.world.WorldUtils;
import net.minecraft.client.Minecraft;
import io.github.phantamanta44.libnine.util.render.model.BakedQuadList;
import java.util.Iterator;
import com.google.gson.JsonObject;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import io.github.phantamanta44.libnine.util.helper.ResourceUtils;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;
import java.util.stream.Stream;
import com.google.common.collect.ImmutableMap;
import java.util.function.UnaryOperator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.List;
import net.minecraftforge.client.model.IModel;

public class SumItemModel implements IModel
{
    private final List<ModelPart> parts;
    
    public SumItemModel(final List<ModelPart> parts) {
        this.parts = parts;
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return this.parts.stream().map(p -> p.path).collect((Collector<? super Object, ?, Collection<ResourceLocation>>)Collectors.toList());
    }
    
    public Collection<ResourceLocation> getTextures() {
        return this.parts.stream().flatMap(p -> p.model.getTextures().stream()).collect((Collector<? super Object, ?, Collection<ResourceLocation>>)Collectors.toList());
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new BakedSumModel((List<IBakedModel>)this.parts.stream().map(p -> p.model.bake(state, format, bakedTextureGetter)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    private IModel map(final UnaryOperator<IModel> mapper) {
        return (IModel)new SumItemModel((List<ModelPart>)this.parts.stream().map(p -> new ModelPart((IModel)mapper.apply(p.model), p.path)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public IModel process(final ImmutableMap<String, String> customData) {
        return this.map(m -> m.process(customData));
    }
    
    public IModel smoothLighting(final boolean value) {
        return this.map(m -> m.smoothLighting(value));
    }
    
    public IModel gui3d(final boolean value) {
        return this.map(m -> m.gui3d(value));
    }
    
    public IModel uvlock(final boolean value) {
        return this.map(m -> m.uvlock(value));
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        return this.map(m -> m.retexture(textures));
    }
    
    public static class ModelPart
    {
        final IModel model;
        final ResourceLocation path;
        
        public ModelPart(final IModel model, final ResourceLocation path) {
            this.model = model;
            this.path = path;
        }
    }
    
    public static class Loader implements ICustomModelLoader
    {
        public void func_110549_a(final IResourceManager resourceManager) {
        }
        
        public boolean accepts(final ResourceLocation modelLocation) {
            return L9Models.isOfType(L9Models.getRealModelLocation(modelLocation), "sum");
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            final JsonObject dto = ResourceUtils.getAsJson(L9Models.getRealModelLocation(modelLocation)).getAsJsonObject();
            final List<ModelPart> parts = new ArrayList<ModelPart>();
            for (final JsonElement partDto : dto.getAsJsonArray("parts")) {
                final ResourceLocation partPath = new ResourceLocation(partDto.getAsString());
                parts.add(new ModelPart(ModelLoaderRegistry.getModel(partPath), partPath));
            }
            return (IModel)new SumItemModel(parts);
        }
    }
    
    private static class BakedSumModel implements IBakedModel
    {
        private final List<IBakedModel> parts;
        private final boolean ambientOcclusion;
        private final boolean gui3d;
        private final TextureAtlasSprite particleTexture;
        private final SumOverrideCache overrideCache;
        private final BakedQuadList quads;
        
        private BakedSumModel(final List<IBakedModel> parts, final SumOverrideCache overrideCache) {
            this.quads = new BakedQuadList();
            this.parts = parts;
            this.ambientOcclusion = parts.stream().anyMatch(IBakedModel::func_177555_b);
            this.gui3d = parts.stream().anyMatch(IBakedModel::func_177556_c);
            this.particleTexture = parts.stream().map((Function<? super Object, ? extends TextureAtlasSprite>)IBakedModel::func_177554_e).findFirst().orElseGet(() -> Minecraft.func_71410_x().func_147117_R().func_174944_f());
            this.overrideCache = overrideCache;
            for (final IBakedModel part : parts) {
                for (final EnumFacing face : WorldUtils.FACES_AND_NULL) {
                    for (final BakedQuad quad : part.func_188616_a((IBlockState)null, face, 0L)) {
                        this.quads.addQuad(face, quad);
                    }
                }
            }
        }
        
        BakedSumModel(final List<IBakedModel> parts) {
            this(parts, new SumOverrideCache());
        }
        
        public ItemOverrideList func_188617_f() {
            return this.overrideCache;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return this.quads.getQuads(side);
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.particleTexture;
        }
        
        public boolean func_188618_c() {
            return false;
        }
        
        public boolean func_177555_b() {
            return this.ambientOcclusion;
        }
        
        public boolean func_177556_c() {
            return this.gui3d;
        }
        
        public ItemCameraTransforms func_177552_f() {
            return this.parts.get(0).func_177552_f();
        }
        
        private static class SumOverrideCache extends ItemOverrideList
        {
            private final Cache<NBTTagCompound, BakedSumModel> overrideCache;
            
            public SumOverrideCache() {
                super((List)Collections.emptyList());
                this.overrideCache = (Cache<NBTTagCompound, BakedSumModel>)CacheBuilder.newBuilder().maximumSize(1000L).expireAfterWrite(5L, TimeUnit.MINUTES).build();
            }
            
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, @Nullable final World world, @Nullable final EntityLivingBase entity) {
                if (!(originalModel instanceof BakedSumModel)) {
                    return originalModel;
                }
                final NBTTagCompound tag = stack.func_77978_p();
                if (tag == null) {
                    return originalModel;
                }
                try {
                    return (IBakedModel)this.overrideCache.get((Object)tag, () -> new BakedSumModel((List)((BakedSumModel)originalModel).parts.stream().map(p -> p.func_188617_f().handleItemState(p, stack, world, entity)).collect(Collectors.toList()), this));
                }
                catch (final ExecutionException e) {
                    return originalModel;
                }
            }
        }
    }
}
