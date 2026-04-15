// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraftforge.client.model.pipeline.LightUtil;
import org.apache.commons.lang3.tuple.ImmutablePair;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import java.util.Optional;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collection;
import java.util.Collections;
import com.google.common.collect.Lists;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import com.google.common.collect.UnmodifiableIterator;
import blusunrize.immersiveengineering.client.ClientUtils;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ModelLoader;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.IModelState;
import java.lang.reflect.Field;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Map;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import blusunrize.immersiveengineering.client.models.smart.ConnModelReal;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import com.google.common.cache.Cache;
import net.minecraftforge.client.model.obj.OBJModel;

public class IESmartObjModel extends OBJModel.OBJBakedModel
{
    public static Cache<ComparableItemStack, IBakedModel> cachedBakedItemModels;
    public static HashMap<ConnModelReal.ExtBlockstateAdapter, List<BakedQuad>> modelCache;
    IBakedModel baseModel;
    HashMap<ItemCameraTransforms.TransformType, Matrix4> transformationMap;
    ImmutableList<BakedQuad> bakedQuads;
    ItemStack tempStack;
    IBlockState tempState;
    public EntityLivingBase tempEntity;
    public static EntityLivingBase tempEntityStatic;
    VertexFormat format;
    Map<String, String> texReplace;
    public ItemCameraTransforms.TransformType lastCameraTransform;
    boolean isDynamic;
    ItemOverrideList overrideList;
    static Field f_textures;
    
    public IESmartObjModel(final IBakedModel baseModel, final OBJModel model, final IModelState state, final VertexFormat format, final ImmutableMap<String, TextureAtlasSprite> textures, final HashMap<ItemCameraTransforms.TransformType, Matrix4> transformationMap, final boolean isDynamic) {
        model.getClass();
        super(model, model, state, format, (ImmutableMap)textures);
        this.transformationMap = new HashMap<ItemCameraTransforms.TransformType, Matrix4>();
        this.tempStack = ItemStack.field_190927_a;
        this.texReplace = null;
        this.lastCameraTransform = ItemCameraTransforms.TransformType.FIXED;
        this.overrideList = new ItemOverrideList((List)new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                IESmartObjModel.tempEntityStatic = entity;
                final ComparableItemStack comp = ApiUtils.createComparableItemStack(stack, false, true);
                if (comp == null) {
                    return originalModel;
                }
                IBakedModel model = (IBakedModel)IESmartObjModel.cachedBakedItemModels.getIfPresent((Object)comp);
                if (model == null) {
                    if (originalModel instanceof IESmartObjModel) {
                        final IESmartObjModel newModel = (IESmartObjModel)originalModel;
                        final ImmutableMap.Builder<String, TextureAtlasSprite> builder = (ImmutableMap.Builder<String, TextureAtlasSprite>)ImmutableMap.builder();
                        builder.put((Object)ModelLoader.White.LOCATION.toString(), (Object)ModelLoader.White.INSTANCE);
                        final TextureAtlasSprite missing = Minecraft.func_71410_x().func_147117_R().func_110572_b(new ResourceLocation("missingno").toString());
                        for (final String s : newModel.getModel().getMatLib().getMaterialNames()) {
                            TextureAtlasSprite sprite = null;
                            if (stack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                                final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)stack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
                                final ItemStack shader = wrapper.getShaderItem();
                                if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
                                    final ShaderCase sCase = ((IShaderItem)shader.func_77973_b()).getShaderCase(shader, stack, wrapper.getShaderType());
                                    if (sCase != null) {
                                        final ResourceLocation rl = sCase.getReplacementSprite(shader, stack, s, 0);
                                        sprite = ClientUtils.getSprite(rl);
                                    }
                                }
                            }
                            if (sprite == null && stack.func_77973_b() instanceof IOBJModelCallback) {
                                sprite = ((IOBJModelCallback)stack.func_77973_b()).getTextureReplacement(stack, s);
                            }
                            if (sprite == null) {
                                sprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(newModel.getModel().getMatLib().getMaterial(s).getTexture().getTextureLocation().toString());
                            }
                            if (sprite == null) {
                                sprite = missing;
                            }
                            builder.put((Object)s, (Object)sprite);
                        }
                        builder.put((Object)"missingno", (Object)missing);
                        final IESmartObjModel bakedModel = new IESmartObjModel(newModel.baseModel, newModel.getModel(), newModel.getState(), newModel.getFormat(), (ImmutableMap<String, TextureAtlasSprite>)builder.build(), IESmartObjModel.this.transformationMap, IESmartObjModel.this.isDynamic);
                        bakedModel.tempStack = stack;
                        bakedModel.tempEntity = entity;
                        model = (IBakedModel)bakedModel;
                    }
                    else {
                        model = originalModel;
                    }
                    comp.copy();
                    IESmartObjModel.cachedBakedItemModels.put((Object)comp, (Object)model);
                }
                if (model instanceof IESmartObjModel) {
                    ((IESmartObjModel)model).tempStack = stack;
                    ((IESmartObjModel)model).tempEntity = entity;
                }
                return model;
            }
        };
        this.baseModel = baseModel;
        this.transformationMap = transformationMap;
        this.format = format;
        this.isDynamic = isDynamic;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        this.lastCameraTransform = cameraTransformType;
        if (this.transformationMap == null || this.transformationMap.isEmpty()) {
            return (Pair<? extends IBakedModel, Matrix4f>)super.handlePerspective(cameraTransformType);
        }
        Matrix4 matrix = this.transformationMap.containsKey(cameraTransformType) ? this.transformationMap.get(cameraTransformType).copy() : new Matrix4();
        if (!this.tempStack.func_190926_b() && this.tempStack.func_77973_b() instanceof IOBJModelCallback) {
            matrix = ((IOBJModelCallback)this.tempStack.func_77973_b()).handlePerspective(this.tempStack, cameraTransformType, matrix, this.tempEntity);
        }
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)matrix.toMatrix4f());
    }
    
    VertexFormat getFormat() {
        return this.format;
    }
    
    public boolean func_188618_c() {
        return this.isDynamic;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState blockState, final EnumFacing side, final long rand) {
        if (side != null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        OBJModel.OBJState objState = null;
        Map<String, String> tex = null;
        if (blockState instanceof IExtendedBlockState) {
            final IExtendedBlockState ext = (IExtendedBlockState)blockState;
            if (ext.getUnlistedNames().contains(Properties.AnimationProperty)) {
                final IModelState modState = (IModelState)ext.getValue(Properties.AnimationProperty);
                if (modState instanceof OBJModel.OBJState) {
                    objState = (OBJModel.OBJState)modState;
                }
            }
            if (ext.getUnlistedNames().contains(IEProperties.OBJ_TEXTURE_REMAP)) {
                tex = (Map)ext.getValue((IUnlistedProperty)IEProperties.OBJ_TEXTURE_REMAP);
            }
        }
        return this.getQuads(blockState, side, rand, objState, tex, false);
    }
    
    public List<BakedQuad> getQuads(final IBlockState blockState, final EnumFacing side, final long rand, final OBJModel.OBJState objstate, final Map<String, String> tex, final boolean addAnimationAndTex) {
        this.texReplace = tex;
        this.tempState = blockState;
        if (blockState instanceof IExtendedBlockState) {
            final IExtendedBlockState exState = (IExtendedBlockState)blockState;
            if (objstate != null) {
                if (objstate.parent == null || objstate.parent == TRSRTransformation.identity()) {
                    objstate.parent = this.getState();
                }
                if (objstate.getVisibilityMap().containsKey("OBJModel.Group.All.Key") || objstate.getVisibilityMap().containsKey("OBJModel.Group.All.Except.Key")) {
                    this.updateStateVisibilityMap(objstate);
                }
            }
            ConnModelReal.ExtBlockstateAdapter adapter;
            if (addAnimationAndTex) {
                adapter = new ConnModelReal.ExtBlockstateAdapter(exState, MinecraftForgeClient.getRenderLayer(), ConnModelReal.ExtBlockstateAdapter.CONNS_OBJ_CALLBACK, new Object[] { objstate, tex });
            }
            else {
                adapter = new ConnModelReal.ExtBlockstateAdapter(exState, MinecraftForgeClient.getRenderLayer(), ConnModelReal.ExtBlockstateAdapter.CONNS_OBJ_CALLBACK);
            }
            List<BakedQuad> quads = IESmartObjModel.modelCache.get(adapter);
            if (quads == null) {
                IESmartObjModel model = null;
                if (objstate != null) {
                    model = new IESmartObjModel(this.baseModel, this.getModel(), (IModelState)objstate, this.getFormat(), this.getTextures(), this.transformationMap, this.isDynamic);
                }
                if (model == null) {
                    model = new IESmartObjModel(this.baseModel, this.getModel(), this.getState(), this.getFormat(), this.getTextures(), this.transformationMap, this.isDynamic);
                }
                model.tempState = blockState;
                model.texReplace = tex;
                quads = (List<BakedQuad>)model.buildQuads();
                IESmartObjModel.modelCache.put(adapter, quads);
            }
            return Collections.synchronizedList((List<BakedQuad>)Lists.newArrayList((Iterable)quads));
        }
        if (this.bakedQuads == null) {
            this.bakedQuads = this.buildQuads();
        }
        final List<BakedQuad> quadList = Lists.newArrayList((Iterable)this.bakedQuads);
        return Collections.synchronizedList(quadList);
    }
    
    private ImmutableList<BakedQuad> buildQuads() {
        List<BakedQuad> quads = Lists.newArrayList();
        ItemStack shader = ItemStack.field_190927_a;
        ShaderCase sCase = null;
        IOBJModelCallback callback = null;
        Object callbackObject = null;
        if (!this.tempStack.func_190926_b() && this.tempStack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)this.tempStack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
            if (wrapper != null) {
                shader = wrapper.getShaderItem();
                if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
                    sCase = ((IShaderItem)shader.func_77973_b()).getShaderCase(shader, this.tempStack, wrapper.getShaderType());
                }
            }
        }
        else if (this.tempState != null && this.tempState instanceof IExtendedBlockState && ((IExtendedBlockState)this.tempState).getUnlistedNames().contains(CapabilityShader.BLOCKSTATE_PROPERTY)) {
            final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)CapabilityShader.BLOCKSTATE_PROPERTY);
            if (wrapper != null) {
                shader = wrapper.getShaderItem();
                if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
                    sCase = ((IShaderItem)shader.func_77973_b()).getShaderCase(shader, null, wrapper.getShaderType());
                }
            }
        }
        if (!this.tempStack.func_190926_b() && this.tempStack.func_77973_b() instanceof IOBJModelCallback) {
            callback = (IOBJModelCallback)this.tempStack.func_77973_b();
            callbackObject = this.tempStack;
        }
        else if (this.tempState != null && this.tempState instanceof IExtendedBlockState && ((IExtendedBlockState)this.tempState).getUnlistedNames().contains(IOBJModelCallback.PROPERTY)) {
            callback = (IOBJModelCallback)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)IOBJModelCallback.PROPERTY);
            callbackObject = this.tempState;
        }
        for (final String groupName : this.getModel().getMatLib().getGroups().keySet()) {
            final List<Pair<BakedQuad, ShaderCase.ShaderLayer>> temp = this.addQuadsForGroup(callback, callbackObject, groupName, sCase, shader);
            quads.addAll(temp.stream().filter(Objects::nonNull).map((Function<? super Object, ?>)Pair::getKey).collect((Collector<? super Object, ?, Collection<? extends BakedQuad>>)Collectors.toList()));
        }
        if (callback != null) {
            quads = callback.modifyQuads(callbackObject, quads);
        }
        return (ImmutableList<BakedQuad>)ImmutableList.copyOf((Collection)quads);
    }
    
    public <T> List<Pair<BakedQuad, ShaderCase.ShaderLayer>> addQuadsForGroup(final IOBJModelCallback<T> callback, final T callbackObject, final String groupName, final ShaderCase sCase, final ItemStack shader) {
        int maxPasses = 1;
        if (sCase != null) {
            maxPasses = sCase.getLayers().length;
        }
        final OBJModel.Group g = this.getModel().getMatLib().getGroups().get(groupName);
        final List<OBJModel.Face> faces = new ArrayList<OBJModel.Face>();
        Optional<TRSRTransformation> transform = Optional.empty();
        if (this.getState() instanceof OBJModel.OBJState) {
            final OBJModel.OBJState state = (OBJModel.OBJState)this.getState();
            if (state.parent != null) {
                transform = state.parent.apply((Optional)Optional.empty());
            }
            if (callback != null) {
                transform = callback.applyTransformations(callbackObject, groupName, transform);
            }
            if (state.getGroupsWithVisibility(true).contains(groupName)) {
                faces.addAll(g.applyTransform((Optional)transform));
            }
        }
        else {
            transform = this.getState().apply((Optional)Optional.empty());
            if (callback != null) {
                transform = callback.applyTransformations(callbackObject, groupName, transform);
            }
            faces.addAll(g.applyTransform((Optional)transform));
        }
        final List<Pair<BakedQuad, ShaderCase.ShaderLayer>> quads = new ArrayList<Pair<BakedQuad, ShaderCase.ShaderLayer>>(faces.size());
        for (int pass = 0; pass < maxPasses; ++pass) {
            final ShaderCase.ShaderLayer shaderLayer = (sCase != null) ? sCase.getLayers()[pass] : null;
            if (callback == null || callback.shouldRenderGroup(callbackObject, groupName)) {
                if (sCase == null || sCase.renderModelPartForPass(shader, this.tempStack, groupName, pass)) {
                    int argb = -1;
                    if (sCase != null) {
                        argb = sCase.getARGBColourModifier(shader, this.tempStack, groupName, pass);
                    }
                    else if (callback != null) {
                        argb = callback.getRenderColour(callbackObject, groupName);
                    }
                    final boolean dynQuad = false;
                    final float[] colour = { (argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f, (argb >> 24 & 0xFF) / 255.0f };
                    for (int faceId = 0; faceId < faces.size(); ++faceId) {
                        final OBJModel.Face f = faces.get(faceId);
                        TextureAtlasSprite tempSprite = null;
                        if (this.getModel().getMatLib().getMaterial(f.getMaterialName()).isWhite() && !"null".equals(f.getMaterialName())) {
                            for (final OBJModel.Vertex v : f.getVertices()) {
                                if (!v.getMaterial().equals(this.getModel().getMatLib().getMaterial(v.getMaterial().getName()))) {
                                    v.setMaterial(this.getModel().getMatLib().getMaterial(v.getMaterial().getName()));
                                }
                            }
                            tempSprite = (TextureAtlasSprite)ModelLoader.White.INSTANCE;
                        }
                        else {
                            if (sCase != null) {
                                final ResourceLocation rl = sCase.getReplacementSprite(shader, this.tempStack, groupName, pass);
                                if (rl != null) {
                                    tempSprite = ClientUtils.getSprite(rl);
                                }
                            }
                            if (tempSprite == null && callback != null) {
                                tempSprite = callback.getTextureReplacement(callbackObject, f.getMaterialName());
                            }
                            if (tempSprite == null && this.tempState != null && this.texReplace != null) {
                                final String s = this.texReplace.get(groupName);
                                if (s != null) {
                                    tempSprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(s);
                                }
                            }
                            if (tempSprite == null && !"null".equals(f.getMaterialName())) {
                                tempSprite = Minecraft.func_71410_x().func_147117_R().func_110572_b(this.getModel().getMatLib().getMaterial(f.getMaterialName()).getTexture().getTextureLocation().toString());
                            }
                        }
                        if (tempSprite == null) {
                            tempSprite = Minecraft.func_71410_x().func_147117_R().func_174944_f();
                        }
                        if (tempSprite != null) {
                            final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(this.getFormat());
                            builder.setQuadOrientation(EnumFacing.func_176737_a(f.getNormal().x, f.getNormal().y, f.getNormal().z));
                            builder.setTexture(tempSprite);
                            builder.setQuadTint(pass);
                            final OBJModel.Normal faceNormal = f.getNormal();
                            final OBJModel.TextureCoordinate[] uvs = new OBJModel.TextureCoordinate[4];
                            boolean renderFace = true;
                            for (int i = 0; i < 4; ++i) {
                                final OBJModel.Vertex vertex = f.getVertices()[i];
                                uvs[i] = (vertex.hasTextureCoordinate() ? new OBJModel.TextureCoordinate(vertex.getTextureCoordinate().u, 1.0f - vertex.getTextureCoordinate().v, vertex.getTextureCoordinate().w) : OBJModel.TextureCoordinate.getDefaultUVs()[i]);
                                if (shaderLayer != null) {
                                    final double[] texBounds = shaderLayer.getTextureBounds();
                                    if (texBounds != null) {
                                        if (texBounds[0] > uvs[i].u || uvs[i].u > texBounds[2] || texBounds[1] > uvs[i].v || uvs[i].v > texBounds[3]) {
                                            renderFace = false;
                                            break;
                                        }
                                        final double dU = texBounds[2] - texBounds[0];
                                        final double dV = texBounds[3] - texBounds[1];
                                        uvs[i].u = (float)((uvs[i].u - texBounds[0]) / dU);
                                        uvs[i].v = (float)((uvs[i].v - texBounds[1]) / dV);
                                    }
                                    final double[] cutBounds = shaderLayer.getCutoutBounds();
                                    if (cutBounds != null) {
                                        final double dU2 = cutBounds[2] - cutBounds[0];
                                        final double dV2 = cutBounds[3] - cutBounds[1];
                                        uvs[i].u = (float)(cutBounds[0] + dU2 * uvs[i].u);
                                        uvs[i].v = (float)(cutBounds[1] + dV2 * uvs[i].v);
                                    }
                                }
                            }
                            if (renderFace) {
                                for (int i = 0; i < 4; ++i) {
                                    this.putVertexData((IVertexConsumer)builder, f.getVertices()[i], faceNormal, uvs[i], tempSprite, colour);
                                }
                                quads.add((Pair<BakedQuad, ShaderCase.ShaderLayer>)new ImmutablePair((Object)builder.build(), (Object)((shaderLayer != null && shaderLayer.isDynamicLayer()) ? shaderLayer : null)));
                            }
                        }
                    }
                }
            }
        }
        return quads;
    }
    
    protected final void putVertexData(final IVertexConsumer builder, final OBJModel.Vertex v, final OBJModel.Normal faceNormal, final OBJModel.TextureCoordinate texCoord, TextureAtlasSprite sprite, final float[] colour) {
        for (int e = 0; e < this.getFormat().func_177345_h(); ++e) {
            switch (this.getFormat().func_177348_c(e).func_177375_c()) {
                case POSITION: {
                    builder.put(e, new float[] { v.getPos().x, v.getPos().y, v.getPos().z, v.getPos().w });
                    break;
                }
                case COLOR: {
                    float d;
                    if (v.hasNormal()) {
                        d = LightUtil.diffuseLight(v.getNormal().x, v.getNormal().y, v.getNormal().z);
                    }
                    else {
                        d = LightUtil.diffuseLight(faceNormal.x, faceNormal.y, faceNormal.z);
                    }
                    if (v.getMaterial() != null) {
                        builder.put(e, new float[] { d * v.getMaterial().getColor().x * colour[0], d * v.getMaterial().getColor().y * colour[1], d * v.getMaterial().getColor().z * colour[2], v.getMaterial().getColor().w * colour[3] });
                        break;
                    }
                    builder.put(e, new float[] { d * colour[0], d * colour[1], d * colour[2], 1.0f * colour[3] });
                    break;
                }
                case UV: {
                    if (sprite == null) {
                        sprite = Minecraft.func_71410_x().func_147117_R().func_174944_f();
                    }
                    builder.put(e, new float[] { sprite.func_94214_a((double)(texCoord.u * 16.0f)), sprite.func_94207_b((double)(texCoord.v * 16.0f)), 0.0f, 1.0f });
                    break;
                }
                case NORMAL: {
                    if (!v.hasNormal()) {
                        builder.put(e, new float[] { faceNormal.x, faceNormal.y, faceNormal.z, 0.0f });
                        break;
                    }
                    builder.put(e, new float[] { v.getNormal().x, v.getNormal().y, v.getNormal().z, 0.0f });
                    break;
                }
                default: {
                    builder.put(e, new float[0]);
                    break;
                }
            }
        }
    }
    
    static int getExtendedStateHash(final IExtendedBlockState state) {
        return state.hashCode() * 31 + state.getUnlistedProperties().hashCode();
    }
    
    protected void updateStateVisibilityMap(final OBJModel.OBJState state) {
        if (state.getVisibilityMap().containsKey("OBJModel.Group.All.Key")) {
            final boolean operation = state.getVisibilityMap().get("OBJModel.Group.All.Key");
            state.getVisibilityMap().clear();
            for (final String s : this.getModel().getMatLib().getGroups().keySet()) {
                state.getVisibilityMap().put(s, OBJModel.OBJState.Operation.SET_TRUE.performOperation(operation));
            }
        }
        else if (state.getVisibilityMap().containsKey("OBJModel.Group.All.Except.Key")) {
            final List<String> exceptList = state.getGroupNamesFromMap().subList(1, state.getGroupNamesFromMap().size());
            state.getVisibilityMap().remove("OBJModel.Group.All.Except.Key");
            for (final String s : this.getModel().getMatLib().getGroups().keySet()) {
                if (!exceptList.contains(s)) {
                    state.getVisibilityMap().put(s, OBJModel.OBJState.Operation.SET_TRUE.performOperation((boolean)state.getVisibilityMap().get(s)));
                }
            }
        }
        else {
            for (final String s2 : state.getVisibilityMap().keySet()) {
                state.getVisibilityMap().put(s2, OBJModel.OBJState.Operation.SET_TRUE.performOperation((boolean)state.getVisibilityMap().get(s2)));
            }
        }
    }
    
    public static ImmutableMap<String, TextureAtlasSprite> getTexturesForOBJModel(final IBakedModel model) {
        try {
            if (IESmartObjModel.f_textures == null) {
                (IESmartObjModel.f_textures = OBJModel.OBJBakedModel.class.getDeclaredField("textures")).setAccessible(true);
            }
            return (ImmutableMap<String, TextureAtlasSprite>)IESmartObjModel.f_textures.get(model);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public ImmutableMap<String, TextureAtlasSprite> getTextures() {
        try {
            if (IESmartObjModel.f_textures == null) {
                (IESmartObjModel.f_textures = OBJModel.OBJBakedModel.class.getDeclaredField("textures")).setAccessible(true);
            }
            return (ImmutableMap<String, TextureAtlasSprite>)IESmartObjModel.f_textures.get(this);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    static {
        IESmartObjModel.cachedBakedItemModels = (Cache<ComparableItemStack, IBakedModel>)CacheBuilder.newBuilder().maximumSize(100L).expireAfterAccess(60L, TimeUnit.SECONDS).build();
        IESmartObjModel.modelCache = new HashMap<ConnModelReal.ExtBlockstateAdapter, List<BakedQuad>>();
    }
}
