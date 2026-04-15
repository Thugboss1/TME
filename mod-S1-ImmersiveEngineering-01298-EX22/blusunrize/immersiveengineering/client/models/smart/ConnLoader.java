// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.smart;

import java.util.Locale;
import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import blusunrize.immersiveengineering.client.models.multilayer.MultiLayerModel;
import com.google.gson.JsonElement;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.List;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.client.models.ModelData;
import java.util.HashMap;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraft.util.BlockRenderLayer;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;

public class ConnLoader implements ICustomModelLoader
{
    public static final String RESOURCE_LOCATION = "models/block/smartmodel/conn_";
    public static final ResourceLocation DATA_BASED_LOC;
    public static final ImmutableSet<BlockRenderLayer> ALL_LAYERS;
    public static Map<String, ImmutableMap<String, String>> textureReplacements;
    public static Map<String, ResourceLocation> baseModels;
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        ConnModelReal.cache.invalidateAll();
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return modelLocation.equals((Object)ConnLoader.DATA_BASED_LOC) || modelLocation.func_110623_a().contains("models/block/smartmodel/conn_");
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation modelLocation) {
        if (modelLocation.equals((Object)ConnLoader.DATA_BASED_LOC)) {
            return (IModel)new ConnModelBase();
        }
        final String resourcePath = modelLocation.func_110623_a();
        int pos = resourcePath.indexOf("conn_");
        if (pos >= 0) {
            pos += 5;
            final String name = resourcePath.substring(pos);
            final ResourceLocation r = ConnLoader.baseModels.get(name);
            if (r != null) {
                ImmutableMap<String, String> texRepl = (ImmutableMap<String, String>)ImmutableMap.of();
                if (ConnLoader.textureReplacements.containsKey(name)) {
                    texRepl = ConnLoader.textureReplacements.get(name);
                }
                return (IModel)new ConnModelBase(r, texRepl, (ImmutableMap<String, String>)ImmutableMap.of((Object)"flip-v", (Object)"true"), ConnLoader.ALL_LAYERS);
            }
        }
        return ModelLoaderRegistry.getMissingModel();
    }
    
    static {
        DATA_BASED_LOC = new ResourceLocation("immersiveengineering", "models/block/smartmodel/connector");
        ALL_LAYERS = ImmutableSet.copyOf((Object[])BlockRenderLayer.values());
        ConnLoader.textureReplacements = new HashMap<String, ImmutableMap<String, String>>();
        ConnLoader.baseModels = new HashMap<String, ResourceLocation>();
    }
    
    private static class ConnModelBase implements IModel
    {
        private static final ResourceLocation WIRE_LOC;
        @Nullable
        private final ModelData baseData;
        @Nonnull
        private final ImmutableSet<BlockRenderLayer> layers;
        @Nonnull
        private final ImmutableMap<String, String> externalTextures;
        private static final ImmutableSet<String> ownKeys;
        
        public ConnModelBase(@Nonnull final ResourceLocation b, @Nonnull final ImmutableMap<String, String> t, @Nonnull final ImmutableMap<String, String> customBase, @Nonnull final ImmutableSet<BlockRenderLayer> layers) {
            this(new ModelData(b, ModelData.asJsonObject((Map<String, String>)customBase), t), layers, (ImmutableMap<String, String>)ImmutableMap.of());
        }
        
        public ConnModelBase(@Nonnull final ResourceLocation b) {
            this(b, (ImmutableMap<String, String>)ImmutableMap.of(), (ImmutableMap<String, String>)ImmutableMap.of(), ConnLoader.ALL_LAYERS);
        }
        
        public ConnModelBase() {
            this.baseData = null;
            this.layers = ConnLoader.ALL_LAYERS;
            this.externalTextures = (ImmutableMap<String, String>)ImmutableMap.of();
        }
        
        public ConnModelBase(@Nullable final ModelData newData, @Nonnull final ImmutableSet<BlockRenderLayer> layers, @Nonnull final ImmutableMap<String, String> externalTextures) {
            this.baseData = newData;
            this.layers = layers;
            this.externalTextures = externalTextures;
        }
        
        @Nonnull
        public Collection<ResourceLocation> getDependencies() {
            if (this.baseData == null) {
                return (Collection<ResourceLocation>)ImmutableList.of();
            }
            this.baseData.attemptToLoad(false);
            if (this.baseData.getModel() != null) {
                final List<ResourceLocation> ret = new ArrayList<ResourceLocation>(this.baseData.getModel().getDependencies());
                ret.add(0, this.baseData.location);
                return ret;
            }
            return (Collection<ResourceLocation>)ImmutableList.of((Object)this.baseData.location);
        }
        
        @Nonnull
        public Collection<ResourceLocation> getTextures() {
            if (this.baseData == null) {
                return (Collection<ResourceLocation>)ImmutableList.of();
            }
            this.baseData.attemptToLoad(false);
            if (this.baseData.getModel() != null) {
                final List<ResourceLocation> ret = new ArrayList<ResourceLocation>(this.baseData.getModel().getTextures());
                ret.add(ConnModelBase.WIRE_LOC);
                return ret;
            }
            return (Collection<ResourceLocation>)ImmutableList.of((Object)ConnModelBase.WIRE_LOC);
        }
        
        @Nonnull
        public IBakedModel bake(@Nonnull final IModelState state, @Nonnull final VertexFormat format, @Nonnull final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            assert this.baseData != null;
            this.baseData.attemptToLoad(true);
            assert this.baseData.getModel() != null;
            return (IBakedModel)new ConnModelReal(this.baseData.getModel().bake(state, format, (Function)bakedTextureGetter), this.layers);
        }
        
        @Nonnull
        public IModel process(final ImmutableMap<String, String> customData) {
            if (customData == null || customData.isEmpty() || !customData.containsKey((Object)"base")) {
                return (IModel)this;
            }
            final JsonObject obj = ModelData.asJsonObject((Map<String, String>)customData);
            final ModelData newData = ModelData.fromJson(obj, (Collection<String>)ConnModelBase.ownKeys, "base", this.externalTextures);
            Collection<BlockRenderLayer> layers = (Collection<BlockRenderLayer>)ConnLoader.ALL_LAYERS;
            if (obj.has("layers") && obj.get("layers").isJsonArray()) {
                final JsonArray arr = obj.get("layers").getAsJsonArray();
                layers = new ArrayList<BlockRenderLayer>(arr.size());
                for (final JsonElement ele : arr) {
                    if (!ele.isJsonPrimitive() || !ele.getAsJsonPrimitive().isString()) {
                        throw new RuntimeException("Layers in wire models must be strings! Invalid value: " + ele.toString());
                    }
                    final String layerAsStr = ele.getAsString();
                    if (!MultiLayerModel.LAYERS_BY_NAME.containsKey(layerAsStr)) {
                        throw new RuntimeException("Invalid layer \"" + layerAsStr + "\" in wire model");
                    }
                    layers.add(MultiLayerModel.LAYERS_BY_NAME.get(layerAsStr));
                }
            }
            layers = (Collection<BlockRenderLayer>)ImmutableSet.copyOf((Collection)layers);
            if (!newData.equals(this.baseData) || !layers.equals(this.layers)) {
                return (IModel)new ConnModelBase(newData, (ImmutableSet<BlockRenderLayer>)layers, this.externalTextures);
            }
            return (IModel)this;
        }
        
        @Nonnull
        public IModel retexture(final ImmutableMap<String, String> textures) {
            if (this.baseData != null) {
                if (!textures.equals((Object)this.baseData.textures) && (!textures.isEmpty() || this.baseData.textures.isEmpty())) {
                    return (IModel)new ConnModelBase(new ModelData(this.baseData.location, this.baseData.data, textures), this.layers, textures);
                }
            }
            else if (!this.externalTextures.equals((Object)textures)) {
                return (IModel)new ConnModelBase(null, this.layers, textures);
            }
            return (IModel)this;
        }
        
        static {
            WIRE_LOC = new ResourceLocation("immersiveengineering".toLowerCase(Locale.ENGLISH) + ":blocks/wire");
            ownKeys = ImmutableSet.of((Object)"base", (Object)"custom", (Object)"textures", (Object)"layers");
        }
    }
}
