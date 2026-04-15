// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.cube;

import net.minecraftforge.common.model.TRSRTransformation;
import codechicken.lib.model.bakedmodels.PerspectiveAwareLayeredModelWrapper;
import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.List;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.BlockRenderLayer;
import java.util.Map;
import net.minecraftforge.client.model.IModel;

public class CCModelCube implements IModel
{
    public static String[] layerNames;
    public static Map<String, BlockRenderLayer> nameToLayer;
    public static CCModelCube INSTANCE;
    private final ImmutableMap<BlockRenderLayer, Map<EnumFacing, String>> layerFaceSpriteMap;
    private boolean isAO;
    private boolean gui3d;
    
    public CCModelCube() {
        this(new HashMap<BlockRenderLayer, Map<EnumFacing, String>>());
    }
    
    public CCModelCube(final Map<BlockRenderLayer, Map<EnumFacing, String>> layerFaceSpriteMap) {
        this.layerFaceSpriteMap = (ImmutableMap<BlockRenderLayer, Map<EnumFacing, String>>)ImmutableMap.copyOf((Map)layerFaceSpriteMap);
    }
    
    public Collection<ResourceLocation> getDependencies() {
        return Collections.singletonList(new ResourceLocation("minecraft:block/cube"));
    }
    
    public Collection<ResourceLocation> getTextures() {
        final List<ResourceLocation> textures = new ArrayList<ResourceLocation>();
        for (final Map.Entry<BlockRenderLayer, Map<EnumFacing, String>> layerEnrty : this.layerFaceSpriteMap.entrySet()) {
            for (final Map.Entry<EnumFacing, String> faceEntry : layerEnrty.getValue().entrySet()) {
                textures.add(new ResourceLocation((String)faceEntry.getValue()));
            }
        }
        return (Collection<ResourceLocation>)ImmutableList.copyOf((Collection)textures);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final Map<BlockRenderLayer, IBakedModel> layerModelMap = new HashMap<BlockRenderLayer, IBakedModel>();
        TextureAtlasSprite particle = TextureUtils.getMissingSprite();
        for (final Map.Entry<BlockRenderLayer, Map<EnumFacing, String>> layerEntry : this.layerFaceSpriteMap.entrySet()) {
            final Map<String, String> kvTextures = new HashMap<String, String>();
            for (final Map.Entry<EnumFacing, String> faceEntry : layerEntry.getValue().entrySet()) {
                if (faceEntry.getKey() == null) {
                    kvTextures.put("particle", faceEntry.getValue());
                }
                else {
                    kvTextures.put(faceEntry.getKey().func_176610_l(), faceEntry.getValue());
                }
            }
            IModel vanillaModel = ModelLoaderRegistry.getModelOrLogError(new ResourceLocation("minecraft:block/cube"), "Unable to get vanilla model wrapper..");
            vanillaModel = vanillaModel.retexture(ImmutableMap.copyOf((Map)addMissing(kvTextures)));
            final IBakedModel model = vanillaModel.bake(state, format, (Function)bakedTextureGetter);
            if (layerEntry.getKey() == BlockRenderLayer.SOLID) {
                particle = model.func_177554_e();
            }
            layerModelMap.put(layerEntry.getKey(), model);
        }
        final ModelProperties.Builder builder = ModelProperties.builder();
        builder.withAO(this.isAO).withGui3D(this.gui3d);
        builder.withParticle(particle);
        return (IBakedModel)new PerspectiveAwareLayeredModelWrapper(layerModelMap, builder.withState(state).build());
    }
    
    private static Map<String, String> addMissing(final Map<String, String> textures) {
        final Map<String, String> newTextures = new HashMap<String, String>(textures);
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (!textures.containsKey(face.func_176610_l())) {
                newTextures.put("#" + face.func_176610_l(), "");
            }
        }
        return newTextures;
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        final Map<BlockRenderLayer, Map<EnumFacing, String>> layerFaceSpriteMap = new HashMap<BlockRenderLayer, Map<EnumFacing, String>>();
        for (final Map.Entry<String, String> entry : textures.entrySet()) {
            final EnumFacing face = getFaceForKey(entry.getKey());
            final BlockRenderLayer layer = getLayerForTexKey(entry.getKey());
            final Map<EnumFacing, String> faceMap = layerFaceSpriteMap.computeIfAbsent(layer, k -> new HashMap());
            faceMap.put(face, entry.getValue());
        }
        return (IModel)new CCModelCube(layerFaceSpriteMap);
    }
    
    private static BlockRenderLayer getLayerForTexKey(final String key) {
        String layerName = "solid";
        for (final String l : CCModelCube.layerNames) {
            if (key.endsWith(l)) {
                layerName = l;
            }
        }
        return CCModelCube.nameToLayer.get(layerName);
    }
    
    public static EnumFacing getFaceForKey(final String key) {
        String faceName = key;
        if (key.contains("_")) {
            faceName = key.substring(0, key.indexOf("_"));
        }
        return EnumFacing.func_176739_a(faceName);
    }
    
    public IModel smoothLighting(final boolean value) {
        this.isAO = value;
        return (IModel)this;
    }
    
    public IModel gui3d(final boolean value) {
        this.gui3d = value;
        return (IModel)this;
    }
    
    static {
        CCModelCube.layerNames = new String[] { "solid", "cutout_mipped", "cutout", "translucent" };
        CCModelCube.nameToLayer = new HashMap<String, BlockRenderLayer>() {
            {
                this.put("solid", BlockRenderLayer.SOLID);
                this.put("cutout_mipped", BlockRenderLayer.CUTOUT_MIPPED);
                this.put("cutout", BlockRenderLayer.CUTOUT);
                this.put("translucent", BlockRenderLayer.TRANSLUCENT);
            }
        };
        CCModelCube.INSTANCE = new CCModelCube();
    }
}
