// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.obj;

import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.IModel;
import javax.annotation.Nonnull;
import com.google.common.collect.UnmodifiableIterator;
import java.util.function.Function;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import mekanism.common.Mekanism;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelBakeEvent;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.ICustomModelLoader;

public class MekanismOBJLoader implements ICustomModelLoader
{
    public static final MekanismOBJLoader INSTANCE;
    public static final ImmutableMap<String, String> flipData;
    public static final String[] OBJ_RENDERS;
    private final Map<ResourceLocation, MekanismOBJModel> modelCache;
    
    public MekanismOBJLoader() {
        this.modelCache = new HashMap<ResourceLocation, MekanismOBJModel>();
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) {
        GlowPanelModel.forceRebake();
        final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        for (final String s : MekanismOBJLoader.OBJ_RENDERS) {
            final ModelResourceLocation model = new ModelResourceLocation(new ResourceLocation("mekanism", s), "inventory");
            final IBakedModel bakedModel = (IBakedModel)modelRegistry.func_82594_a((Object)model);
            modelRegistry.func_82595_a((Object)model, (Object)this.createBakedObjItemModel(bakedModel, "mekanism:models/block/" + s + ".obj.mek", (IModelState)new OBJModel.OBJState((List)Lists.newArrayList((Object[])new String[] { "OBJModel.Group.All.Key" }), true), DefaultVertexFormats.field_176599_b));
        }
    }
    
    public OBJModel.OBJBakedModel createBakedObjItemModel(final IBakedModel existingModel, final String name, final IModelState state, final VertexFormat format) {
        try {
            final Function<ResourceLocation, TextureAtlasSprite> textureGetter = (Function<ResourceLocation, TextureAtlasSprite>)(location -> Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString()));
            final ResourceLocation modelLocation = new ResourceLocation(name);
            OBJModel objModel = (OBJModel)OBJLoader.INSTANCE.loadModel(modelLocation);
            objModel = (OBJModel)objModel.process((ImmutableMap)MekanismOBJLoader.flipData);
            final ImmutableMap.Builder<String, TextureAtlasSprite> builder = (ImmutableMap.Builder<String, TextureAtlasSprite>)ImmutableMap.builder();
            builder.put((Object)ModelLoader.White.LOCATION.toString(), (Object)ModelLoader.White.INSTANCE);
            final TextureAtlasSprite missing = textureGetter.apply(new ResourceLocation("missingno"));
            for (final String s : objModel.getMatLib().getMaterialNames()) {
                final ResourceLocation texture = objModel.getMatLib().getMaterial(s).getTexture().getTextureLocation();
                if (texture.func_110623_a().startsWith("#")) {
                    Mekanism.logger.error("OBJLoader: Unresolved texture '{}' for obj model '{}'", (Object)texture.func_110623_a(), (Object)modelLocation);
                    builder.put((Object)s, (Object)missing);
                }
                else {
                    builder.put((Object)s, (Object)textureGetter.apply(texture));
                }
            }
            builder.put((Object)"missingno", (Object)missing);
            return new GlowPanelModel(existingModel, objModel, state, format, (ImmutableMap<String, TextureAtlasSprite>)builder.build(), new HashMap<ItemCameraTransforms.TransformType, Matrix4f>());
        }
        catch (final Exception e) {
            Mekanism.logger.error("Failed to load OBJ", (Throwable)e);
            return null;
        }
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return modelLocation.func_110623_a().endsWith(".obj.mek");
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation loc) throws Exception {
        final ResourceLocation file = new ResourceLocation(loc.func_110624_b(), loc.func_110623_a());
        if (!this.modelCache.containsKey(file)) {
            final IModel model = OBJLoader.INSTANCE.loadModel(file);
            if (model instanceof OBJModel) {
                if (file.func_110623_a().contains("glow_panel")) {
                    final MekanismOBJModel mekModel = new MekanismOBJModel(MekanismOBJModel.OBJModelType.GLOW_PANEL, ((OBJModel)model).getMatLib(), file);
                    this.modelCache.put(file, mekModel);
                }
                else if (file.func_110623_a().contains("transmitter")) {
                    final MekanismOBJModel mekModel = new MekanismOBJModel(MekanismOBJModel.OBJModelType.TRANSMITTER, ((OBJModel)model).getMatLib(), file);
                    this.modelCache.put(file, mekModel);
                }
            }
        }
        final MekanismOBJModel mekModel2 = this.modelCache.get(file);
        if (mekModel2 == null) {
            return ModelLoaderRegistry.getMissingModel();
        }
        return (IModel)mekModel2;
    }
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        this.modelCache.clear();
    }
    
    static {
        INSTANCE = new MekanismOBJLoader();
        flipData = ImmutableMap.of((Object)"flip-v", (Object)String.valueOf(true));
        OBJ_RENDERS = new String[] { "glow_panel" };
    }
}
