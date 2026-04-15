// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model.tool;

import codechicken.lib.util.TransformUtils;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.IResourceManager;
import codechicken.lib.util.ResourceUtils;
import com.brandon3055.draconicevolution.utils.LogHelper;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.obj.OBJLoader;
import java.util.List;
import codechicken.lib.model.bakedmodels.PerspectiveAwareBakedModel;
import codechicken.lib.model.ItemQuadBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import codechicken.lib.model.bakery.ModelBakery;
import codechicken.lib.model.bakedmodels.ModelProperties;
import codechicken.lib.model.bakery.key.IItemStackKeyGenerator;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Map;

public class ToolModelBakery
{
    private static Map<String, IBakedModel> modelCache;
    private static Map<Item, IItemStackKeyGenerator> itemKeyGeneratorMap;
    private static ModelProperties.PerspectiveProperties props2D;
    
    public static IItemStackKeyGenerator getKeyGenerator(final Item item) {
        if (ToolModelBakery.itemKeyGeneratorMap.containsKey(item)) {
            return ToolModelBakery.itemKeyGeneratorMap.get(item);
        }
        return ModelBakery.defaultItemKeyGenerator;
    }
    
    public static void registerItemKeyGenerator(final Item item, final IItemStackKeyGenerator generator) {
        if (ToolModelBakery.itemKeyGeneratorMap.containsKey(item)) {
            throw new IllegalArgumentException("Unable to register IItemStackKeyGenerator as one is already registered for item: " + item.getRegistryName());
        }
        ToolModelBakery.itemKeyGeneratorMap.put(item, generator);
    }
    
    public static IBakedModel get2DModel(final ItemStack stack) {
        Preconditions.checkArgument(stack.func_77973_b() instanceof IToolModelProvider, (Object)("Item is not a DE IToolModelProvider! Stack:" + stack));
        final IToolModelProvider provider = (IToolModelProvider)stack.func_77973_b();
        final String cacheKey = getKeyGenerator(stack.func_77973_b()).generateKey(stack) + "|2d";
        return ToolModelBakery.modelCache.computeIfAbsent(cacheKey, k -> {
            final List quads = ItemQuadBakery.bakeItem(new TextureAtlasSprite[] { (TextureAtlasSprite)provider.getModels(stack).getKey() });
            return new PerspectiveAwareBakedModel(quads, ToolModelBakery.props2D);
        });
    }
    
    public static IBakedModel get3DModel(final ItemStack stack) {
        Preconditions.checkArgument(stack.func_77973_b() instanceof IToolModelProvider, (Object)("Item is not a DE IToolModelProvider! Stack:" + stack));
        final IToolModelProvider provider = (IToolModelProvider)stack.func_77973_b();
        final String cacheKey = getKeyGenerator(stack.func_77973_b()).generateKey(stack) + "|3d";
        return ToolModelBakery.modelCache.computeIfAbsent(cacheKey, k -> {
            IBakedModel model;
            try {
                model = OBJLoader.INSTANCE.loadModel((ResourceLocation)provider.getModels(stack).getValue()).bake((IModelState)TRSRTransformation.identity(), DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter);
            }
            catch (final Exception e) {
                LogHelper.errorError("Exception thrown whilst baking 3d OBJ model!", e);
                model = get2DModel(stack);
            }
            return model;
        });
    }
    
    public static void initialize() {
        ResourceUtils.registerReloadListener(resourceManager -> ToolModelBakery.modelCache.clear());
    }
    
    static {
        ToolModelBakery.modelCache = new HashMap<String, IBakedModel>();
        ToolModelBakery.itemKeyGeneratorMap = new HashMap<Item, IItemStackKeyGenerator>();
        ToolModelBakery.props2D = new ModelProperties.PerspectiveProperties((IModelState)TransformUtils.DEFAULT_TOOL, ModelProperties.DEFAULT_ITEM);
    }
}
