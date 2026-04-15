// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import com.google.common.cache.CacheBuilder;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.registry.IRegistry;
import java.util.concurrent.TimeUnit;
import java.util.Iterator;
import codechicken.lib.model.bakedmodels.PerspectiveAwareLayeredModel;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;
import codechicken.lib.model.bakery.generation.ISimpleBlockBakery;
import org.apache.logging.log4j.Level;
import codechicken.lib.model.bakedmodels.ModelProperties;
import codechicken.lib.model.PlanarFaceBakery;
import codechicken.lib.texture.IItemBlockTextureProvider;
import codechicken.lib.model.bakedmodels.PerspectiveAwareBakedModel;
import codechicken.lib.util.VertexDataUtils;
import java.util.Collection;
import codechicken.lib.model.bakery.generation.IItemBakery;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.LinkedList;
import net.minecraft.item.ItemBlock;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import codechicken.lib.internal.CCLLog;
import net.minecraft.item.ItemStack;
import codechicken.lib.model.bakery.generation.IBakery;
import codechicken.lib.model.bakery.generation.IBlockBakery;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import java.util.HashMap;
import codechicken.lib.texture.IWorldBlockTextureProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import codechicken.lib.model.ModelRegistryHelper;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import codechicken.lib.util.ResourceUtils;
import codechicken.lib.model.bakery.key.IBlockStateKeyGenerator;
import net.minecraft.block.Block;
import codechicken.lib.model.bakery.key.IItemStackKeyGenerator;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.google.common.cache.Cache;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelBakery
{
    private static boolean DEBUG;
    private static boolean FORCE_BLOCK_REBAKE;
    private static boolean FORCE_ITEM_REBAKE;
    private static Cache<String, IBakedModel> keyModelCache;
    private static Map<Item, IItemStackKeyGenerator> itemKeyGeneratorMap;
    private static Map<Block, IBlockStateKeyGenerator> blockKeyGeneratorMap;
    private static IBakedModel missingModel;
    public static final IBlockStateKeyGenerator defaultBlockKeyGenerator;
    public static final IItemStackKeyGenerator defaultItemKeyGenerator;
    
    public static void init() {
        ResourceUtils.registerReloadListener(resourceManager -> nukeModelCache());
        ModelRegistryHelper.registerCallback(modelRegistry -> ModelBakery.missingModel = ModelLoaderRegistry.getMissingModel().bake((IModelState)TransformUtils.DEFAULT_BLOCK, DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter));
    }
    
    public static IBlockStateKeyGenerator getKeyGenerator(final Block block) {
        if (ModelBakery.blockKeyGeneratorMap.containsKey(block)) {
            return ModelBakery.blockKeyGeneratorMap.get(block);
        }
        return ModelBakery.defaultBlockKeyGenerator;
    }
    
    public static IItemStackKeyGenerator getKeyGenerator(final Item item) {
        if (ModelBakery.itemKeyGeneratorMap.containsKey(item)) {
            return ModelBakery.itemKeyGeneratorMap.get(item);
        }
        return ModelBakery.defaultItemKeyGenerator;
    }
    
    public static void registerBlockKeyGenerator(final Block block, final IBlockStateKeyGenerator generator) {
        if (ModelBakery.blockKeyGeneratorMap.containsKey(block)) {
            throw new IllegalArgumentException("Unable to register IBlockStateKeyGenerator as one is already registered for block:" + block.getRegistryName());
        }
        ModelBakery.blockKeyGeneratorMap.put(block, generator);
    }
    
    public static void registerItemKeyGenerator(final Item item, final IItemStackKeyGenerator generator) {
        if (ModelBakery.itemKeyGeneratorMap.containsKey(item)) {
            throw new IllegalArgumentException("Unable to register IItemStackKeyGenerator as one is already registered for item: " + item.getRegistryName());
        }
        ModelBakery.itemKeyGeneratorMap.put(item, generator);
    }
    
    public static IBlockState handleExtendedState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final Block block = state.func_177230_c();
        if (!(block instanceof IBakeryProvider)) {
            if (block instanceof IWorldBlockTextureProvider) {
                final IWorldBlockTextureProvider provider = (IWorldBlockTextureProvider)block;
                final Map<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>> layerFaceSpriteMap = new HashMap<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>>();
                for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
                    if (block.canRenderInLayer((IBlockState)state, layer)) {
                        final Map<EnumFacing, TextureAtlasSprite> faceSpriteMap = new HashMap<EnumFacing, TextureAtlasSprite>();
                        for (final EnumFacing face : EnumFacing.field_82609_l) {
                            final TextureAtlasSprite sprite = provider.getTexture(face, (IBlockState)state, layer, world, pos);
                            if (sprite != null) {
                                faceSpriteMap.put(face, sprite);
                            }
                        }
                        layerFaceSpriteMap.put(layer, faceSpriteMap);
                    }
                }
                state = state.withProperty((IUnlistedProperty)BlockBakeryProperties.LAYER_FACE_SPRITE_MAP, (Object)layerFaceSpriteMap);
            }
            return (IBlockState)state;
        }
        final IBakery bakery = ((IBakeryProvider)block).getBakery();
        if (bakery instanceof IBlockBakery) {
            return (IBlockState)((IBlockBakery)bakery).handleState(state, world, pos);
        }
        throw new IllegalStateException("ModelBakery.handleExtendedState called for block that implements IBakeryProvider but does not return a IBlockBakery in IBakeryProvider.getBakery()!");
    }
    
    public static IBakedModel getCachedItemModel(final ItemStack stack) {
        final IItemStackKeyGenerator generator = getKeyGenerator(stack.func_77973_b());
        final String key = generator.generateKey(stack);
        IBakedModel model = (IBakedModel)ModelBakery.keyModelCache.getIfPresent((Object)key);
        if (model != null) {
            if (!ModelBakery.FORCE_ITEM_REBAKE) {
                return model;
            }
        }
        try {
            model = timeModelGeneration(ModelBakery::generateItemModel, stack, "ITEM: " + key);
        }
        catch (final Throwable t) {
            CCLLog.errorOnce(t, "ItemBaking", "Fatal exception thrown whilst baking item model for: " + stack, new Object[0]);
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            if (buffer.field_179010_r) {
                buffer.func_178977_d();
                buffer.func_178965_a();
            }
            return ModelBakery.missingModel;
        }
        if (model != ModelBakery.missingModel) {
            ModelBakery.keyModelCache.put((Object)key, (Object)model);
        }
        return model;
    }
    
    public static IBakedModel generateItemModel(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item instanceof ItemBlock) {
            final Block block = Block.func_149634_a(item);
            if (block instanceof IBakeryProvider) {
                final IBakery bakery = ((IBakeryProvider)block).getBakery();
                final List<BakedQuad> generalQuads = new LinkedList<BakedQuad>();
                final Map<EnumFacing, List<BakedQuad>> faceQuads = new HashMap<EnumFacing, List<BakedQuad>>();
                generalQuads.addAll(((IItemBakery)bakery).bakeItemQuads(null, stack));
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    final List<BakedQuad> quads = new LinkedList<BakedQuad>();
                    quads.addAll(VertexDataUtils.shadeQuadFaces(((IItemBakery)bakery).bakeItemQuads(face, stack)));
                    faceQuads.put(face, quads);
                }
                final ModelProperties.PerspectiveProperties properties = ((IItemBakery)bakery).getModelProperties(stack);
                return (IBakedModel)new PerspectiveAwareBakedModel(faceQuads, generalQuads, properties);
            }
            if (block instanceof IItemBlockTextureProvider) {
                final IItemBlockTextureProvider provider = (IItemBlockTextureProvider)block;
                final Map<EnumFacing, List<BakedQuad>> faceQuadMap = new HashMap<EnumFacing, List<BakedQuad>>();
                for (final EnumFacing face2 : EnumFacing.field_82609_l) {
                    final List<BakedQuad> faceQuads2 = new LinkedList<BakedQuad>();
                    faceQuads2.addAll(VertexDataUtils.shadeQuadFaces(PlanarFaceBakery.bakeFace(face2, provider.getTexture(face2, stack), DefaultVertexFormats.field_176599_b)));
                    faceQuadMap.put(face2, faceQuads2);
                }
                final ModelProperties properties2 = new ModelProperties(true, true, null);
                return (IBakedModel)new PerspectiveAwareBakedModel(faceQuadMap, (IModelState)TransformUtils.DEFAULT_BLOCK, properties2);
            }
        }
        else if (item instanceof IBakeryProvider) {
            final IItemBakery bakery2 = (IItemBakery)((IBakeryProvider)item).getBakery();
            final List<BakedQuad> generalQuads2 = new LinkedList<BakedQuad>();
            final Map<EnumFacing, List<BakedQuad>> faceQuads3 = new HashMap<EnumFacing, List<BakedQuad>>();
            generalQuads2.addAll(bakery2.bakeItemQuads(null, stack));
            for (final EnumFacing face2 : EnumFacing.field_82609_l) {
                final List<BakedQuad> quads2 = new LinkedList<BakedQuad>();
                quads2.addAll(bakery2.bakeItemQuads(face2, stack));
                faceQuads3.put(face2, quads2);
            }
            final ModelProperties.PerspectiveProperties properties3 = bakery2.getModelProperties(stack);
            return (IBakedModel)new PerspectiveAwareBakedModel(faceQuads3, generalQuads2, properties3);
        }
        return ModelBakery.missingModel;
    }
    
    public static IBakedModel getCachedModel(final IExtendedBlockState state) {
        if (state == null) {
            return ModelBakery.missingModel;
        }
        if (state.getUnlistedProperties().containsKey((Object)ModelErrorStateProperty.ERROR_STATE)) {
            final ModelErrorStateProperty.ErrorState errorState = (ModelErrorStateProperty.ErrorState)state.getValue((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE);
            if (errorState == null) {
                CCLLog.logOncePerTick(Level.FATAL, "A CCL controlled model has been improperly handled by someone and will NOT be rendered. No more information available.", new Object[0]);
                return ModelBakery.missingModel;
            }
            if (errorState.hasErrored()) {
                CCLLog.logOncePerTick(Level.ERROR, "A CCL controlled model has reported an error and will NOT be rendered: \n" + errorState.getReason(), new Object[0]);
                return ModelBakery.missingModel;
            }
        }
        final IBlockStateKeyGenerator keyGenerator = getKeyGenerator(state.func_177230_c());
        final String key = keyGenerator.generateKey(state);
        IBakedModel model = (IBakedModel)ModelBakery.keyModelCache.getIfPresent((Object)key);
        if (model != null) {
            if (!ModelBakery.FORCE_BLOCK_REBAKE) {
                return model;
            }
        }
        try {
            model = timeModelGeneration(ModelBakery::generateModel, state, "BLOCK: " + key);
        }
        catch (final Throwable t) {
            CCLLog.errorOnce(t, "BlockBaking", "Fatal exception thrown whilst baking block model for: " + state, new Object[0]);
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            if (buffer.field_179010_r) {
                buffer.func_178977_d();
                buffer.func_178965_a();
            }
            return ModelBakery.missingModel;
        }
        if (model != ModelBakery.missingModel) {
            ModelBakery.keyModelCache.put((Object)key, (Object)model);
        }
        return model;
    }
    
    public static IBakedModel generateModel(final IExtendedBlockState state) {
        if (state.func_177230_c() instanceof IBakeryProvider) {
            final IBlockBakery bakery = (IBlockBakery)((IBakeryProvider)state.func_177230_c()).getBakery();
            if (bakery instanceof ISimpleBlockBakery) {
                final ISimpleBlockBakery simpleBakery = (ISimpleBlockBakery)bakery;
                final List<BakedQuad> generalQuads = new LinkedList<BakedQuad>();
                final Map<EnumFacing, List<BakedQuad>> faceQuads = new HashMap<EnumFacing, List<BakedQuad>>();
                generalQuads.addAll(simpleBakery.bakeQuads(null, state));
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    final List<BakedQuad> quads = new LinkedList<BakedQuad>();
                    quads.addAll(simpleBakery.bakeQuads(face, state));
                    faceQuads.put(face, quads);
                }
                final ModelProperties properties = new ModelProperties(true, true, null);
                return (IBakedModel)new PerspectiveAwareBakedModel(faceQuads, generalQuads, (IModelState)TransformUtils.DEFAULT_BLOCK, properties);
            }
            if (bakery instanceof ILayeredBlockBakery) {
                final ILayeredBlockBakery layeredBakery = (ILayeredBlockBakery)bakery;
                final Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap = new HashMap<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>>();
                final Map<BlockRenderLayer, List<BakedQuad>> layerGeneralQuads = new HashMap<BlockRenderLayer, List<BakedQuad>>();
                for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
                    if (state.func_177230_c().canRenderInLayer((IBlockState)state, layer)) {
                        final LinkedList<BakedQuad> quads2 = new LinkedList<BakedQuad>();
                        quads2.addAll(layeredBakery.bakeLayerFace(null, layer, state));
                        layerGeneralQuads.put(layer, quads2);
                    }
                }
                for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
                    if (state.func_177230_c().canRenderInLayer((IBlockState)state, layer)) {
                        final Map<EnumFacing, List<BakedQuad>> faceQuadMap = new HashMap<EnumFacing, List<BakedQuad>>();
                        for (final EnumFacing face2 : EnumFacing.field_82609_l) {
                            final List<BakedQuad> quads3 = new LinkedList<BakedQuad>();
                            quads3.addAll(layeredBakery.bakeLayerFace(face2, layer, state));
                            faceQuadMap.put(face2, quads3);
                        }
                        layerFaceQuadMap.put(layer, faceQuadMap);
                    }
                }
                final ModelProperties properties = new ModelProperties(true, true, null);
                return (IBakedModel)new PerspectiveAwareLayeredModel(layerFaceQuadMap, layerGeneralQuads, new ModelProperties.PerspectiveProperties((IModelState)TransformUtils.DEFAULT_BLOCK, properties), BlockRenderLayer.SOLID);
            }
        }
        if (state.func_177230_c() instanceof IWorldBlockTextureProvider) {
            final Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap2 = generateLayerFaceQuadMap(state);
            final ModelProperties properties2 = new ModelProperties(true, true, null);
            return (IBakedModel)new PerspectiveAwareLayeredModel(layerFaceQuadMap2, new ModelProperties.PerspectiveProperties((IModelState)TransformUtils.DEFAULT_BLOCK, properties2));
        }
        return ModelBakery.missingModel;
    }
    
    public static Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> generateLayerFaceQuadMap(final IExtendedBlockState state) {
        final Map<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>> layerFaceSpriteMap = (Map<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>>)state.getValue((IUnlistedProperty)BlockBakeryProperties.LAYER_FACE_SPRITE_MAP);
        final Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap = new HashMap<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>>();
        for (final BlockRenderLayer layer : layerFaceSpriteMap.keySet()) {
            final Map<EnumFacing, TextureAtlasSprite> faceSpriteMap = layerFaceSpriteMap.get(layer);
            final Map<EnumFacing, List<BakedQuad>> faceQuadMap = new HashMap<EnumFacing, List<BakedQuad>>();
            for (final EnumFacing face : faceSpriteMap.keySet()) {
                final List<BakedQuad> quads = new LinkedList<BakedQuad>();
                quads.add(PlanarFaceBakery.bakeFace(face, faceSpriteMap.get(face)));
                faceQuadMap.put(face, quads);
            }
            layerFaceQuadMap.put(layer, faceQuadMap);
        }
        return layerFaceQuadMap;
    }
    
    private static <T, R> R timeModelGeneration(final Function<T, R> func, final T thing, final String logPostfix) {
        if (ModelBakery.DEBUG) {
            CCLLog.log(Level.INFO, "Baking Model.. Key: %s", logPostfix);
        }
        final long start = System.nanoTime();
        final R ret = func.apply(thing);
        final long end = System.nanoTime();
        if (ModelBakery.DEBUG) {
            final long delta = end - start;
            final long millis = TimeUnit.NANOSECONDS.toMillis(delta);
            String s;
            if (millis >= 5L) {
                s = millis + "ms";
            }
            else {
                s = delta + "ns";
            }
            CCLLog.log(Level.INFO, "Baking finished in %s.", s);
        }
        return ret;
    }
    
    public static void nukeModelCache() {
        ModelBakery.keyModelCache.invalidateAll();
    }
    
    static {
        ModelBakery.DEBUG = Boolean.parseBoolean(System.getProperty("ccl.debugBakeryLogging"));
        ModelBakery.FORCE_BLOCK_REBAKE = Boolean.parseBoolean(System.getProperty("ccl.debugForceBlockModelRebake"));
        ModelBakery.FORCE_ITEM_REBAKE = Boolean.parseBoolean(System.getProperty("ccl.debugForceItemModelRebake"));
        ModelBakery.keyModelCache = (Cache<String, IBakedModel>)CacheBuilder.newBuilder().expireAfterAccess(30L, TimeUnit.MINUTES).build();
        ModelBakery.itemKeyGeneratorMap = new HashMap<Item, IItemStackKeyGenerator>();
        ModelBakery.blockKeyGeneratorMap = new HashMap<Block, IBlockStateKeyGenerator>();
        defaultBlockKeyGenerator = (state -> {
            if (state.func_177230_c() instanceof IWorldBlockTextureProvider) {
                final Map layerFaceSpriteMap = (Map)state.getValue((IUnlistedProperty)BlockBakeryProperties.LAYER_FACE_SPRITE_MAP);
                new StringBuilder(state.func_177230_c().getRegistryName() + ",");
                final StringBuilder sb;
                final StringBuilder builder = sb;
                layerFaceSpriteMap.entrySet().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Map.Entry<BlockRenderLayer, Map<EnumFacing, TextureAtlasSprite>> layerEntry = iterator.next();
                    builder.append(layerEntry.getKey().toString()).append(",");
                    layerEntry.getValue().entrySet().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final Map.Entry<EnumFacing, TextureAtlasSprite> faceSpriteEntry = iterator2.next();
                        builder.append(faceSpriteEntry.getKey()).append(",").append(faceSpriteEntry.getValue().func_94215_i()).append(",");
                    }
                }
                return builder.toString();
            }
            else {
                return state.func_177230_c().getRegistryName().toString() + "|" + state.func_177230_c().func_176201_c((IBlockState)state);
            }
        });
        defaultItemKeyGenerator = (stack -> stack.func_77973_b().getRegistryName().toString() + "|" + stack.func_77960_j());
    }
}
