// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.multilayer;

import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.common.collect.UnmodifiableIterator;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.Iterator;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.stream.Stream;
import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import com.google.common.collect.ImmutableMap;
import blusunrize.immersiveengineering.client.models.ModelData;
import java.util.List;
import net.minecraft.util.BlockRenderLayer;
import java.util.Map;
import net.minecraftforge.client.model.IModel;

public class MultiLayerModel implements IModel
{
    public static MultiLayerModel INSTANCE;
    public static final Map<String, BlockRenderLayer> LAYERS_BY_NAME;
    private final Map<BlockRenderLayer, List<ModelData>> subModels;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public MultiLayerModel(final Map<BlockRenderLayer, List<ModelData>> subModels) {
        this.subModels = subModels;
    }
    
    public MultiLayerModel() {
        this.subModels = (Map<BlockRenderLayer, List<ModelData>>)ImmutableMap.of();
    }
    
    @Nonnull
    public Collection<ResourceLocation> getDependencies() {
        return this.subModels.values().stream().flatMap((Function<? super List<ModelData>, ? extends Stream<?>>)Collection::stream).map(modelData -> {
            modelData.attemptToLoad(false);
            if (modelData.getModel() != null) {
                final ArrayList<ResourceLocation> ret = new ArrayList<ResourceLocation>(modelData.getModel().getDependencies());
                ret.add(modelData.location);
                return ret;
            }
            else {
                return ImmutableList.of((Object)modelData.location);
            }
        }).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, Object, Collection<ResourceLocation>>)ImmutableList.toImmutableList());
    }
    
    @Nonnull
    public Collection<ResourceLocation> getTextures() {
        return this.subModels.values().stream().flatMap((Function<? super List<ModelData>, ? extends Stream<?>>)Collection::stream).map(modelData -> {
            modelData.attemptToLoad(false);
            if (modelData.getModel() != null) {
                return modelData.getModel().getTextures();
            }
            else {
                return ImmutableList.of();
            }
        }).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, Object, Collection<ResourceLocation>>)ImmutableList.toImmutableList());
    }
    
    @Nonnull
    public IBakedModel bake(@Nonnull final IModelState state, @Nonnull final VertexFormat format, @Nonnull final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final Map<BlockRenderLayer, List<IBakedModel>> baked = new HashMap<BlockRenderLayer, List<IBakedModel>>();
        for (final BlockRenderLayer layer : this.subModels.keySet()) {
            baked.put(layer, (List<IBakedModel>)this.subModels.get(layer).stream().map(modelData -> {
                modelData.attemptToLoad(false);
                if (!MultiLayerModel.$assertionsDisabled && modelData.getModel() == null) {
                    throw new AssertionError();
                }
                else {
                    return modelData.getModel().bake(state, format, bakedTextureGetter);
                }
            }).collect(ImmutableList.toImmutableList()));
        }
        return (IBakedModel)new BakedMultiLayerModel(baked);
    }
    
    @Nonnull
    public IModel process(final ImmutableMap<String, String> customData) {
        final Map<BlockRenderLayer, List<ModelData>> newSubs = new HashMap<BlockRenderLayer, List<ModelData>>();
        final JsonParser parser = new JsonParser();
        final Map<String, String> unused = new HashMap<String, String>();
        for (final String layerStr : customData.keySet()) {
            if (MultiLayerModel.LAYERS_BY_NAME.containsKey(layerStr)) {
                final BlockRenderLayer layer = MultiLayerModel.LAYERS_BY_NAME.get(layerStr);
                final JsonElement ele = parser.parse((String)customData.get((Object)layerStr));
                if (ele.isJsonObject()) {
                    final ModelData data = ModelData.fromJson(ele.getAsJsonObject(), (Collection<String>)ImmutableList.of(), (ImmutableMap<String, String>)ImmutableMap.of());
                    newSubs.put(layer, (List<ModelData>)ImmutableList.of((Object)data));
                }
                else {
                    if (!ele.isJsonArray()) {
                        continue;
                    }
                    final JsonArray array = ele.getAsJsonArray();
                    final List<ModelData> models = new ArrayList<ModelData>();
                    for (final JsonElement subEle : array) {
                        if (subEle.isJsonObject()) {
                            models.add(ModelData.fromJson(ele.getAsJsonObject(), (Collection<String>)ImmutableList.of(), (ImmutableMap<String, String>)ImmutableMap.of()));
                        }
                    }
                    newSubs.put(layer, models);
                }
            }
            else {
                unused.put(layerStr, (String)customData.get((Object)layerStr));
            }
        }
        final JsonObject unusedJson = ModelData.asJsonObject(unused);
        for (final Map.Entry<BlockRenderLayer, List<ModelData>> entry : newSubs.entrySet()) {
            for (final ModelData d : entry.getValue()) {
                for (final Map.Entry<String, JsonElement> entryJ : unusedJson.entrySet()) {
                    if (!d.data.has((String)entryJ.getKey())) {
                        d.data.add((String)entryJ.getKey(), (JsonElement)entryJ.getValue());
                    }
                }
            }
        }
        if (!newSubs.equals(this.subModels)) {
            return (IModel)new MultiLayerModel(newSubs);
        }
        return (IModel)this;
    }
    
    static {
        MultiLayerModel.INSTANCE = new MultiLayerModel();
        final ImmutableMap.Builder<String, BlockRenderLayer> builder = (ImmutableMap.Builder<String, BlockRenderLayer>)new ImmutableMap.Builder();
        for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
            builder.put((Object)layer.name(), (Object)layer);
        }
        LAYERS_BY_NAME = (Map)builder.build();
    }
}
