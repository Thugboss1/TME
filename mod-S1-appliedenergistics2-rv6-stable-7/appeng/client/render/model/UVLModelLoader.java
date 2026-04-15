// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraftforge.client.model.pipeline.VertexLighterFlat;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import appeng.client.render.VertexFormats;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraftforge.common.model.ITransformation;
import org.lwjgl.util.vector.Vector3f;
import org.apache.commons.lang3.tuple.ImmutablePair;
import javax.annotation.Nullable;
import com.google.gson.JsonParseException;
import net.minecraft.util.EnumFacing;
import com.google.gson.JsonObject;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import java.util.Collection;
import net.minecraft.client.resources.IResource;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import net.minecraft.util.JsonUtils;
import com.google.common.base.Charsets;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.ItemOverride;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPart;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import java.util.Map;
import java.lang.invoke.MethodHandles;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.io.Reader;
import java.io.InputStreamReader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraftforge.client.model.animation.ModelBlockAnimation;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import com.google.common.base.Throwables;
import net.minecraft.client.resources.IResourceManager;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import net.minecraftforge.client.model.IModel;
import java.lang.reflect.Constructor;
import com.google.gson.Gson;
import net.minecraftforge.client.model.ICustomModelLoader;

public enum UVLModelLoader implements ICustomModelLoader
{
    INSTANCE;
    
    private static final Gson gson;
    private static final Constructor<? extends IModel> vanillaModelWrapper;
    private static final Field faceBakery;
    private static final Object vanillaLoader;
    private static final MethodHandle loaderGetter;
    private IResourceManager resourceManager;
    
    private static Object deserializer(Class clas) {
        try {
            clas = Class.forName(clas.getName() + "$Deserializer");
            final Constructor constr = clas.getDeclaredConstructor((Class[])new Class[0]);
            constr.setAccessible(true);
            return constr.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    private static <M extends IModel> M vanillaModelWrapper(final ModelLoader loader, final ResourceLocation location, final ModelBlock model, final boolean uvlock, final ModelBlockAnimation animation) {
        try {
            return (M)UVLModelLoader.vanillaModelWrapper.newInstance(loader, location, model, uvlock, animation);
        }
        catch (final Exception e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    private static void setFaceBakery(final ModelBakery modelBakery, final FaceBakery faceBakery) {
        try {
            UVLModelLoader.faceBakery.set(modelBakery, faceBakery);
        }
        catch (final Exception e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public ModelLoader getLoader() {
        try {
            return UVLModelLoader.loaderGetter.invoke(UVLModelLoader.vanillaLoader);
        }
        catch (final Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        this.resourceManager = resourceManager;
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        String modelPath = modelLocation.func_110623_a();
        if (modelLocation.func_110623_a().startsWith("models/")) {
            modelPath = modelPath.substring("models/".length());
        }
        try (final InputStreamReader io = new InputStreamReader(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(modelLocation.func_110624_b(), "models/" + modelPath + ".json")).func_110527_b())) {
            return ((UVLMarker)UVLModelLoader.gson.fromJson((Reader)io, (Class)UVLMarker.class)).ae2_uvl_marker;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        return (IModel)new UVLModelWrapper(modelLocation);
    }
    
    static {
        gson = new Gson();
        try {
            final Field modifiers = Field.class.getDeclaredField("modifiers");
            modifiers.setAccessible(true);
            modifiers.set(faceBakery = ReflectionHelper.findField((Class)ModelBakery.class, new String[] { "faceBakery", "field_177607_l" }), UVLModelLoader.faceBakery.getModifiers() & 0xFFFFFFEF);
            final Class clas = Class.forName(ModelLoader.class.getName() + "$VanillaModelWrapper");
            (vanillaModelWrapper = clas.getDeclaredConstructor(ModelLoader.class, ResourceLocation.class, ModelBlock.class, Boolean.TYPE, ModelBlockAnimation.class)).setAccessible(true);
            final Class<?> vanillaLoaderClass = Class.forName(ModelLoader.class.getName() + "$VanillaLoader");
            final Field instanceField = vanillaLoaderClass.getField("INSTANCE");
            vanillaLoader = instanceField.get(null);
            final Field loaderField = vanillaLoaderClass.getDeclaredField("loader");
            loaderField.setAccessible(true);
            loaderGetter = MethodHandles.lookup().unreflectGetter(loaderField);
        }
        catch (final Exception e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public class UVLModelWrapper implements IModel
    {
        final Gson UVLSERIALIZER;
        private Map<BlockPartFace, Pair<Float, Float>> uvlightmap;
        private final IModel parent;
        
        public UVLModelWrapper(final ResourceLocation modelLocation) {
            this.UVLSERIALIZER = new GsonBuilder().registerTypeAdapter((Type)ModelBlock.class, deserializer(ModelBlock.class)).registerTypeAdapter((Type)BlockPart.class, deserializer(BlockPart.class)).registerTypeAdapter((Type)BlockPartFace.class, (Object)new BlockPartFaceOverrideSerializer()).registerTypeAdapter((Type)BlockFaceUV.class, deserializer(BlockFaceUV.class)).registerTypeAdapter((Type)ItemTransformVec3f.class, deserializer(ItemTransformVec3f.class)).registerTypeAdapter((Type)ItemCameraTransforms.class, deserializer(ItemCameraTransforms.class)).registerTypeAdapter((Type)ItemOverride.class, deserializer(ItemOverride.class)).create();
            this.uvlightmap = new HashMap<BlockPartFace, Pair<Float, Float>>();
            String modelPath = modelLocation.func_110623_a();
            if (modelLocation.func_110623_a().startsWith("models/")) {
                modelPath = modelPath.substring("models/".length());
            }
            final ResourceLocation armatureLocation = new ResourceLocation(modelLocation.func_110624_b(), "armatures/" + modelPath + ".json");
            final ModelBlockAnimation animation = ModelBlockAnimation.loadVanillaAnimation(UVLModelLoader.this.resourceManager, armatureLocation);
            Reader reader = null;
            IResource iresource = null;
            ModelBlock lvt_5_1_ = null;
            try {
                final String s = modelLocation.func_110623_a();
                iresource = Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(modelLocation.func_110624_b(), "models/" + modelPath + ".json"));
                reader = new InputStreamReader(iresource.func_110527_b(), Charsets.UTF_8);
                lvt_5_1_ = (ModelBlock)JsonUtils.func_188173_a(this.UVLSERIALIZER, reader, (Class)ModelBlock.class, false);
                lvt_5_1_.field_178317_b = modelLocation.toString();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            finally {
                IOUtils.closeQuietly(reader);
                IOUtils.closeQuietly((Closeable)iresource);
            }
            final ModelBlock model = lvt_5_1_;
            this.parent = vanillaModelWrapper(UVLModelLoader.this.getLoader(), modelLocation, model, false, animation);
        }
        
        public Collection<ResourceLocation> getDependencies() {
            return this.parent.getDependencies();
        }
        
        public Collection<ResourceLocation> getTextures() {
            return this.parent.getTextures();
        }
        
        public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            setFaceBakery((ModelBakery)UVLModelLoader.this.getLoader(), new FaceBakeryOverride());
            final IBakedModel model = this.parent.bake(state, format, (Function)bakedTextureGetter);
            setFaceBakery((ModelBakery)UVLModelLoader.this.getLoader(), new FaceBakery());
            return model;
        }
        
        public IModelState getDefaultState() {
            return this.parent.getDefaultState();
        }
        
        public class BlockPartFaceOverrideSerializer implements JsonDeserializer<BlockPartFace>
        {
            public BlockPartFace deserialize(final JsonElement p_deserialize_1_, final Type p_deserialize_2_, final JsonDeserializationContext p_deserialize_3_) throws JsonParseException {
                final JsonObject jsonobject = p_deserialize_1_.getAsJsonObject();
                final EnumFacing enumfacing = this.parseCullFace(jsonobject);
                final int i = this.parseTintIndex(jsonobject);
                final String s = this.parseTexture(jsonobject);
                final BlockFaceUV blockfaceuv = (BlockFaceUV)p_deserialize_3_.deserialize((JsonElement)jsonobject, (Type)BlockFaceUV.class);
                final BlockPartFace blockFace = new BlockPartFace(enumfacing, i, s, blockfaceuv);
                UVLModelWrapper.this.uvlightmap.put(blockFace, this.parseUVL(jsonobject));
                return blockFace;
            }
            
            protected int parseTintIndex(final JsonObject object) {
                return JsonUtils.func_151208_a(object, "tintindex", -1);
            }
            
            private String parseTexture(final JsonObject object) {
                return JsonUtils.func_151200_h(object, "texture");
            }
            
            @Nullable
            private EnumFacing parseCullFace(final JsonObject object) {
                final String s = JsonUtils.func_151219_a(object, "cullface", "");
                return EnumFacing.func_176739_a(s);
            }
            
            protected Pair<Float, Float> parseUVL(JsonObject object) {
                if (!object.has("uvlightmap")) {
                    return null;
                }
                object = object.get("uvlightmap").getAsJsonObject();
                return (Pair<Float, Float>)new ImmutablePair((Object)JsonUtils.func_151221_a(object, "sky", 0.0f), (Object)JsonUtils.func_151221_a(object, "block", 0.0f));
            }
        }
        
        public class FaceBakeryOverride extends FaceBakery
        {
            public BakedQuad makeBakedQuad(final Vector3f posFrom, final Vector3f posTo, final BlockPartFace face, final TextureAtlasSprite sprite, final EnumFacing facing, final ITransformation modelRotationIn, final BlockPartRotation partRotation, final boolean uvLocked, final boolean shade) {
                final BakedQuad quad = super.makeBakedQuad(posFrom, posTo, face, sprite, facing, modelRotationIn, partRotation, uvLocked, shade);
                final Pair<Float, Float> brightness = (Pair<Float, Float>)UVLModelWrapper.this.uvlightmap.get(face);
                if (brightness != null) {
                    final VertexFormat newFormat = VertexFormats.getFormatWithLightMap(quad.getFormat());
                    final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(newFormat);
                    final VertexLighterFlat trans = new VertexLighterFlat(Minecraft.func_71410_x().func_184125_al()) {
                        protected void updateLightmap(final float[] normal, final float[] lightmap, final float x, final float y, final float z) {
                            lightmap[0] = (float)brightness.getRight();
                            lightmap[1] = (float)brightness.getLeft();
                        }
                        
                        public void setQuadTint(final int tint) {
                        }
                    };
                    trans.setParent((IVertexConsumer)builder);
                    quad.pipe((IVertexConsumer)trans);
                    builder.setQuadTint(quad.func_178211_c());
                    builder.setQuadOrientation(quad.func_178210_d());
                    builder.setTexture(quad.func_187508_a());
                    builder.setApplyDiffuseLighting(false);
                    return (BakedQuad)builder.build();
                }
                return quad;
            }
        }
    }
    
    class UVLMarker
    {
        boolean ae2_uvl_marker;
        
        UVLMarker() {
            this.ae2_uvl_marker = false;
        }
    }
}
