// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.obj;

import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.tuple.Pair;
import mekanism.common.tile.TileEntityGlowPanel;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.common.property.IUnlistedProperty;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.common.property.IExtendedBlockState;
import mekanism.api.EnumColor;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Map;

public class GlowPanelModel extends OBJBakedModelBase
{
    public static Map<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private static Map<Integer, List<BakedQuad>> glowPanelCache;
    private static Map<Integer, GlowPanelModel> glowPanelItemCache;
    private IBlockState tempState;
    private ItemStack tempStack;
    private GlowPanelOverride override;
    
    public GlowPanelModel(final IBakedModel base, final OBJModel model, final IModelState state, final VertexFormat format, final ImmutableMap<String, TextureAtlasSprite> textures, final Map<ItemCameraTransforms.TransformType, Matrix4f> transform) {
        super(base, model, state, format, textures, transform);
        this.override = new GlowPanelOverride();
    }
    
    public static void forceRebake() {
        GlowPanelModel.glowPanelCache.clear();
        GlowPanelModel.glowPanelItemCache.clear();
    }
    
    private static TRSRTransformation get(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        return new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null);
    }
    
    public EnumColor getColor() {
        if (this.tempStack != null && !this.tempStack.func_190926_b()) {
            return EnumColor.DYES[this.tempStack.func_77952_i()];
        }
        if (this.tempState != null && ((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyColor.INSTANCE) != null) {
            return ((PropertyColor)((IExtendedBlockState)this.tempState).getValue((IUnlistedProperty)PropertyColor.INSTANCE)).color;
        }
        return EnumColor.WHITE;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.override;
    }
    
    @Nonnull
    @Override
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side != null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        if (state != null && this.tempState == null) {
            final int hash = TileEntityGlowPanel.hash((IExtendedBlockState)state);
            if (!GlowPanelModel.glowPanelCache.containsKey(hash)) {
                final GlowPanelModel model = new GlowPanelModel(this.baseModel, this.getModel(), this.getState(), this.vertexFormat, this.textureMap, this.transformationMap);
                model.tempState = state;
                GlowPanelModel.glowPanelCache.put(hash, model.func_188616_a(state, side, rand));
            }
            return GlowPanelModel.glowPanelCache.get(hash);
        }
        return super.func_188616_a(state, side, rand);
    }
    
    public float[] getOverrideColor(final OBJModel.Face f, final String groupName) {
        if (groupName.equals("light")) {
            final EnumColor c = this.getColor();
            return new float[] { c.getColor(0), c.getColor(1), c.getColor(2), 1.0f };
        }
        return null;
    }
    
    @Nonnull
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType transformType) {
        if (transformType == ItemCameraTransforms.TransformType.GUI) {
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            ForgeHooksClient.multiplyCurrentGlMatrix(GlowPanelModel.transforms.get(transformType).getMatrix());
            GlStateManager.func_179109_b(0.65f, 0.45f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(1.6f, 1.6f, 1.6f);
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)null);
        }
        if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || transformType == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        else if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND || transformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            ForgeHooksClient.multiplyCurrentGlMatrix(GlowPanelModel.transforms.get(transformType).getMatrix());
            GlStateManager.func_179109_b(0.0f, 0.3f, 0.2f);
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)null);
        }
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)GlowPanelModel.transforms.get(transformType).getMatrix());
    }
    
    static {
        GlowPanelModel.transforms = (Map<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder().put((Object)ItemCameraTransforms.TransformType.GUI, (Object)get(0.0f, 0.0f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 45.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 225.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.25f)).put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.NONE, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f)).build();
        GlowPanelModel.glowPanelCache = new HashMap<Integer, List<BakedQuad>>();
        GlowPanelModel.glowPanelItemCache = new HashMap<Integer, GlowPanelModel>();
    }
    
    private class GlowPanelOverride extends ItemOverrideList
    {
        public GlowPanelOverride() {
            super((List)new ArrayList());
        }
        
        @Nonnull
        public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            if (GlowPanelModel.glowPanelItemCache.containsKey(stack.func_77952_i())) {
                return GlowPanelModel.glowPanelItemCache.get(stack.func_77952_i());
            }
            final ImmutableMap.Builder<String, TextureAtlasSprite> builder = (ImmutableMap.Builder<String, TextureAtlasSprite>)ImmutableMap.builder();
            builder.put((Object)ModelLoader.White.LOCATION.toString(), (Object)ModelLoader.White.INSTANCE);
            final TextureAtlasSprite missing = Minecraft.func_71410_x().func_147117_R().func_110572_b(new ResourceLocation("missingno").toString());
            for (final String s : GlowPanelModel.this.getModel().getMatLib().getMaterialNames()) {
                builder.put((Object)s, (Object)Minecraft.func_71410_x().func_147117_R().func_110572_b(GlowPanelModel.this.getModel().getMatLib().getMaterial(s).getTexture().getTextureLocation().toString()));
            }
            builder.put((Object)"missingno", (Object)missing);
            final GlowPanelModel bakedModel = new GlowPanelModel(GlowPanelModel.this.baseModel, GlowPanelModel.this.getModel(), GlowPanelModel.this.getState(), GlowPanelModel.this.vertexFormat, (ImmutableMap<String, TextureAtlasSprite>)builder.build(), GlowPanelModel.this.transformationMap);
            bakedModel.tempStack = stack;
            GlowPanelModel.glowPanelItemCache.put(stack.func_77952_i(), bakedModel);
            return (IBakedModel)bakedModel;
        }
    }
}
