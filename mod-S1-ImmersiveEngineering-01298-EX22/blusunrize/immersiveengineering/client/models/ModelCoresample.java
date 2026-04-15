// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.google.common.collect.Lists;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector2f;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collections;
import java.util.LinkedHashSet;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.HashMap;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.Set;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ModelCoresample implements IBakedModel
{
    Set<BakedQuad> bakedQuads;
    static List<BakedQuad> emptyQuads;
    ExcavatorHandler.MineralMix mineral;
    public static final HashMap<String, ModelCoresample> modelCache;
    ItemOverrideList overrideList;
    static HashMap<ItemCameraTransforms.TransformType, Matrix4> transformationMap;
    
    public ModelCoresample(final ExcavatorHandler.MineralMix mineral) {
        this.overrideList = new ItemOverrideList((List)new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                if (ItemNBTHelper.hasKey(stack, "mineral")) {
                    final String name = ItemNBTHelper.getString(stack, "mineral");
                    if (name != null && !name.isEmpty()) {
                        if (!ModelCoresample.modelCache.containsKey(name)) {
                            for (final ExcavatorHandler.MineralMix mix : ExcavatorHandler.mineralList.keySet()) {
                                if (name.equals(mix.name)) {
                                    ModelCoresample.modelCache.put(name, new ModelCoresample(mix));
                                }
                            }
                        }
                        final IBakedModel model = (IBakedModel)ModelCoresample.modelCache.get(name);
                        if (model != null) {
                            return model;
                        }
                    }
                }
                return originalModel;
            }
        };
        this.mineral = mineral;
    }
    
    public ModelCoresample() {
        this(null);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState blockState, @Nullable final EnumFacing side, final long rand) {
        if (this.bakedQuads == null) {
            try {
                this.bakedQuads = Collections.synchronizedSet(new LinkedHashSet<BakedQuad>());
                final float width = 0.25f;
                final float depth = 0.25f;
                final float wOff = (1.0f - width) / 2.0f;
                final float dOff = (1.0f - depth) / 2.0f;
                int pixelLength = 0;
                final HashMap<TextureAtlasSprite, Integer> textureOre = new HashMap<TextureAtlasSprite, Integer>();
                if (this.mineral != null && this.mineral.oreOutput != null) {
                    for (int i = 0; i < this.mineral.oreOutput.size(); ++i) {
                        if (!((ItemStack)this.mineral.oreOutput.get(i)).func_190926_b()) {
                            final int weight = Math.max(2, Math.round(16.0f * this.mineral.recalculatedChances[i]));
                            final Block b = Block.func_149634_a(((ItemStack)this.mineral.oreOutput.get(i)).func_77973_b());
                            final IBlockState state = (b != null && b != Blocks.field_150350_a) ? b.func_176203_a(((ItemStack)this.mineral.oreOutput.get(i)).func_77960_j()) : Blocks.field_150348_b.func_176223_P();
                            final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(state);
                            if (model != null && model.func_177554_e() != null) {
                                textureOre.put(model.func_177554_e(), weight);
                            }
                            pixelLength += weight;
                        }
                    }
                }
                else {
                    pixelLength = 16;
                }
                final TextureAtlasSprite textureStone = ClientUtils.getSprite(new ResourceLocation("blocks/stone"));
                final Vector2f[] stoneUVs = { new Vector2f(16.0f * wOff, 16.0f * dOff), new Vector2f(16.0f * wOff, 16.0f * (dOff + depth)), new Vector2f(16.0f * (wOff + width), 16.0f * (dOff + depth)), new Vector2f(16.0f * (wOff + width), 16.0f * dOff) };
                this.putVertexData(new Vector3f(0.0f, -1.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff + depth), new Vector3f(wOff, 0.0f, dOff + depth) }, stoneUVs, textureStone);
                this.putVertexData(new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff) }, stoneUVs, textureStone);
                if (textureOre.isEmpty()) {
                    final Vector2f[][] uvs = new Vector2f[4][];
                    for (int j = 0; j < 4; ++j) {
                        uvs[j] = new Vector2f[] { new Vector2f((float)(j * 4), 0.0f), new Vector2f((float)(j * 4), 16.0f), new Vector2f((float)((j + 1) * 4), 16.0f), new Vector2f((float)((j + 1) * 4), 0.0f) };
                    }
                    this.putVertexData(new Vector3f(0.0f, 0.0f, -1.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff), new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff), new Vector3f(wOff + width, 0.0f, dOff) }, uvs[0], textureStone);
                    this.putVertexData(new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f[] { new Vector3f(wOff + width, 0.0f, dOff + depth), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff, 0.0f, dOff + depth) }, uvs[2], textureStone);
                    this.putVertexData(new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, 0.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff + depth), new Vector3f(wOff, 1.0f, dOff), new Vector3f(wOff, 0.0f, dOff) }, uvs[3], textureStone);
                    this.putVertexData(new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff + width, 0.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff), new Vector3f(wOff + width, 1.0f, dOff + depth), new Vector3f(wOff + width, 0.0f, dOff + depth) }, uvs[1], textureStone);
                }
                else {
                    float h = 0.0f;
                    for (final TextureAtlasSprite sprite : textureOre.keySet()) {
                        final int weight2 = textureOre.get(sprite);
                        final int v = (weight2 > 8) ? (16 - weight2) : 8;
                        final Vector2f[][] uvs2 = new Vector2f[4][];
                        for (int k = 0; k < 4; ++k) {
                            uvs2[k] = new Vector2f[] { new Vector2f((float)(k * 4), (float)v), new Vector2f((float)(k * 4), (float)(v + weight2)), new Vector2f((float)((k + 1) * 4), (float)(v + weight2)), new Vector2f((float)((k + 1) * 4), (float)v) };
                        }
                        final float h2 = weight2 / (float)pixelLength;
                        this.putVertexData(new Vector3f(0.0f, 0.0f, -1.0f), new Vector3f[] { new Vector3f(wOff, h, dOff), new Vector3f(wOff, h + h2, dOff), new Vector3f(wOff + width, h + h2, dOff), new Vector3f(wOff + width, h, dOff) }, uvs2[0], sprite);
                        this.putVertexData(new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f[] { new Vector3f(wOff + width, h, dOff + depth), new Vector3f(wOff + width, h + h2, dOff + depth), new Vector3f(wOff, h + h2, dOff + depth), new Vector3f(wOff, h, dOff + depth) }, uvs2[2], sprite);
                        this.putVertexData(new Vector3f(-1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff, h, dOff + depth), new Vector3f(wOff, h + h2, dOff + depth), new Vector3f(wOff, h + h2, dOff), new Vector3f(wOff, h, dOff) }, uvs2[3], sprite);
                        this.putVertexData(new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f[] { new Vector3f(wOff + width, h, dOff), new Vector3f(wOff + width, h + h2, dOff), new Vector3f(wOff + width, h + h2, dOff + depth), new Vector3f(wOff + width, h, dOff + depth) }, uvs2[1], sprite);
                        h += h2;
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        if (this.bakedQuads != null && !this.bakedQuads.isEmpty()) {
            final List<BakedQuad> quadList = Collections.synchronizedList((List<BakedQuad>)Lists.newArrayList((Iterable)this.bakedQuads));
            return quadList;
        }
        return ModelCoresample.emptyQuads;
    }
    
    protected final void putVertexData(final Vector3f normal, final Vector3f[] vertices, final Vector2f[] uvs, final TextureAtlasSprite sprite) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(DefaultVertexFormats.field_176599_b);
        builder.setQuadOrientation(EnumFacing.func_176737_a(normal.x, normal.y, normal.z));
        builder.setTexture(sprite);
        final OBJModel.Normal objNormal = new OBJModel.Normal(normal.x, normal.y, normal.z);
        for (int i = 0; i < vertices.length; ++i) {
            final float d = LightUtil.diffuseLight(normal.x, normal.y, normal.z);
            ClientUtils.putVertexData(builder.getVertexFormat(), builder, vertices[i], objNormal, uvs[i].x, uvs[i].y, sprite, new float[] { d, d, d, 1.0f }, 1.0f);
        }
        this.bakedQuads.add((BakedQuad)builder.build());
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return null;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)TRSRTransformation.identity().getMatrix());
    }
    
    static {
        ModelCoresample.emptyQuads = Lists.newArrayList();
        modelCache = new HashMap<String, ModelCoresample>();
        (ModelCoresample.transformationMap = new HashMap<ItemCameraTransforms.TransformType, Matrix4>()).put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.28, 0.0).rotate(Math.toRadians(180.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(-90.0), 0.0, 1.0, 0.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().translate(0.0, 0.28, 0.0).rotate(Math.toRadians(180.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(-90.0), 0.0, 1.0, 0.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.0625, -0.125).scale(0.625, 0.625, 0.625).rotate(Math.toRadians(30.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(130.0), 0.0, 1.0, 0.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0, 0.0625, -0.125).scale(0.625, 0.625, 0.625).rotate(Math.toRadians(30.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(130.0), 0.0, 1.0, 0.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.GUI, new Matrix4().scale(1.25, 1.25, 1.25).rotate(Math.toRadians(180.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(20.0), 0.0, 1.0, 0.0).rotate(Math.toRadians(-30.0), 0.0, 0.0, 1.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.FIXED, new Matrix4().scale(1.5, 1.5, 1.5).rotate(Math.toRadians(180.0), 1.0, 0.0, 0.0));
        ModelCoresample.transformationMap.put(ItemCameraTransforms.TransformType.GROUND, new Matrix4().scale(1.5, 1.5, 1.5).rotate(Math.toRadians(180.0), 1.0, 0.0, 0.0));
    }
}
