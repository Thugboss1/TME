// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Set;
import java.lang.invoke.MethodHandle;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ItemLayerModel;
import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraftforge.client.model.ModelLoaderRegistry;

public class FoamFixDynamicItemModels
{
    public static void register() {
        final MethodHandle LOADERS = MethodHandleHelper.findFieldGetter(ModelLoaderRegistry.class, "loaders");
        try {
            final Set<ICustomModelLoader> loaders = LOADERS.invoke();
            loaders.remove(ItemLayerModel.Loader.INSTANCE);
            loaders.add((ICustomModelLoader)Loader.INSTANCE);
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return FoamyItemLayerModel.bakeStatic((ItemLayerModel)this, state, format, bakedTextureGetter);
    }
    
    public enum Loader implements ICustomModelLoader
    {
        INSTANCE;
        
        private static final IModel model;
        
        public void func_110549_a(final IResourceManager resourceManager) {
            ItemLayerModel.Loader.INSTANCE.func_110549_a(resourceManager);
        }
        
        public boolean accepts(final ResourceLocation modelLocation) {
            return ItemLayerModel.Loader.INSTANCE.accepts(modelLocation);
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) {
            return Loader.model;
        }
        
        static {
            model = (IModel)new FoamyItemLayerModel(ItemLayerModel.INSTANCE);
        }
    }
}
