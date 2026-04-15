// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import net.minecraft.world.World;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class HackyBakedModel implements IBakedModel
{
    public static final List<BakedQuad> QUADS;
    public final ISimplifiedModel model;
    private final Pair<IBakedModel, Matrix4f> selfPair;
    private ItemCameraTransforms.TransformType currentPerspective;
    private ItemStack lastStack;
    private EntityLivingBase lastEntity;
    VertexFormat defaultVertexFormat;
    
    public HackyBakedModel(final ISimplifiedModel model) {
        this.defaultVertexFormat = DefaultVertexFormats.field_176599_b;
        this.model = model;
        this.selfPair = (Pair<IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)null);
    }
    
    public HackyBakedModel(@Nonnull final ISimplifiedModel renderer, @Nonnull final VertexFormat defVertexFormat) {
        this(renderer);
        this.defaultVertexFormat = defVertexFormat;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        this.model.handleBlockState(state, side, rand);
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_78381_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.model.getTexture());
        this.model.renderModel(0.0f);
        this.model.postRender();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179121_F();
        this.currentPerspective = null;
        this.lastStack = null;
        this.lastEntity = null;
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, this.defaultVertexFormat);
        return HackyBakedModel.QUADS;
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
        return Minecraft.func_71410_x().func_147117_R().func_174944_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideListHandler.INSTANCE_HACKY.setModelBaseWrapper(this);
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.model.getCameraTransforms();
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        this.currentPerspective = cameraTransformType;
        final Pair<? extends IBakedModel, Matrix4f> pair = this.model.handlePerspective(cameraTransformType, this.selfPair);
        if (this.model.useVanillaCameraTransform()) {
            final boolean isLeft = isLeftHand(cameraTransformType);
            ItemCameraTransforms.func_188034_a(this.func_177552_f().func_181688_b(cameraTransformType), isLeft);
        }
        return pair;
    }
    
    public static boolean isFirstPerson(final ItemCameraTransforms.TransformType type) {
        return type == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || type == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND;
    }
    
    public static boolean isThirdPerson(final ItemCameraTransforms.TransformType type) {
        return type == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND || type == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND;
    }
    
    public static boolean isEntityRender(final ItemCameraTransforms.TransformType type) {
        return isFirstPerson(type) || isThirdPerson(type);
    }
    
    public static boolean isLeftHand(final ItemCameraTransforms.TransformType type) {
        return type == ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND || type == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND;
    }
    
    public static boolean isRightHand(final ItemCameraTransforms.TransformType type) {
        return type == ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND || type == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND;
    }
    
    public static boolean isItemRender(final ItemCameraTransforms.TransformType type) {
        return type == null || type == ItemCameraTransforms.TransformType.GROUND || type == ItemCameraTransforms.TransformType.NONE;
    }
    
    static {
        QUADS = Collections.emptyList();
    }
    
    private static final class ItemOverrideListHandler extends ItemOverrideList
    {
        private static final ItemOverrideListHandler INSTANCE_HACKY;
        private HackyBakedModel modelBaseWrapper;
        
        private ItemOverrideListHandler() {
            super((List)ImmutableList.of());
        }
        
        private ItemOverrideListHandler setModelBaseWrapper(final HackyBakedModel model) {
            this.modelBaseWrapper = model;
            return this;
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            this.modelBaseWrapper.lastStack = stack;
            this.modelBaseWrapper.lastEntity = entity;
            this.modelBaseWrapper.model.handleItemState(stack, world, entity);
            return originalModel;
        }
        
        static {
            INSTANCE_HACKY = new ItemOverrideListHandler();
        }
    }
}
