// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.common.model.IModelState;
import java.util.Optional;
import net.minecraftforge.client.model.SimpleModelState;
import java.util.Map;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import net.minecraftforge.client.MinecraftForgeClient;
import com.creativemd.creativecore.common.block.TileEntityState;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.Collection;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.BlockRenderLayer;
import com.creativemd.creativecore.client.rendering.RenderBox;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CreativeBakedModel implements IBakedModel
{
    public static Minecraft mc;
    public static ItemColors itemColores;
    public static TextureAtlasSprite woodenTexture;
    private static ItemStack lastItemStack;
    public static ItemOverrideList customOverride;
    private static ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> cameraTransforms;
    private static TRSRTransformation baseState;
    private static final TRSRTransformation flipX;
    
    public static void lateInit() {
        CreativeBakedModel.itemColores = CreativeBakedModel.mc.getItemColors();
    }
    
    public static void setLastItemStack(final ItemStack stack) {
        CreativeBakedModel.lastItemStack = stack;
    }
    
    public static TextureAtlasSprite getWoodenTexture() {
        if (CreativeBakedModel.woodenTexture == null) {
            CreativeBakedModel.woodenTexture = CreativeBakedModel.mc.func_147117_R().func_110572_b("minecraft:blocks/planks_oak");
        }
        return CreativeBakedModel.woodenTexture;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return getBlockQuads(state, side, rand, false);
    }
    
    public static List<BakedQuad> getBlockQuads(final List<? extends RenderBox> cubes, final List<BakedQuad> baked, final ICreativeRendered renderer, final EnumFacing side, final IBlockState state, final BlockRenderLayer layer, final Block renderBlock, final TileEntity te, final long rand, final ItemStack stack, final boolean threaded) {
        for (int i = 0; i < cubes.size(); ++i) {
            final RenderBox cube = (RenderBox)cubes.get(i);
            if (cube.renderSide(side)) {
                Block block = renderBlock;
                if (cube.block != null) {
                    block = cube.block;
                }
                IBlockState newState = cube.getBlockState(block);
                if (state != null && te != null) {
                    newState = newState.func_185899_b((IBlockAccess)te.func_145831_w(), te.func_174877_v());
                }
                try {
                    if (layer != null && renderBlock != null && !renderBlock.canRenderInLayer(state, layer)) {
                        continue;
                    }
                }
                catch (final Exception e) {
                    try {
                        if (block.func_180664_k() != layer) {
                            continue;
                        }
                    }
                    catch (final Exception e2) {
                        if (layer != BlockRenderLayer.SOLID) {
                            continue;
                        }
                    }
                }
                final IBakedModel blockModel = CreativeBakedModel.mc.func_175602_ab().func_184389_a(newState);
                int defaultColor = -1;
                if (te == null && stack != null) {
                    defaultColor = CreativeBakedModel.itemColores.func_186728_a(new ItemStack(newState.func_177230_c(), 1, newState.func_177230_c().func_176201_c(newState)), -1);
                }
                baked.addAll(cube.getBakedQuad((IBlockAccess)((te != null) ? te.func_145831_w() : null), (te != null) ? te.func_174877_v() : null, cube.getOffset(), newState, blockModel, side, layer, rand, true, defaultColor));
            }
        }
        if (baked.size() > 0 && renderer != null) {
            renderer.saveCachedModel(side, layer, baked, state, te, stack, threaded);
        }
        return baked;
    }
    
    public static List<BakedQuad> getBakedQuad(final IBlockAccess world, final RenderBox cube, @Nullable final BlockPos pos, final BlockPos offset, final IBlockState state, final IBakedModel blockModel, final BlockRenderLayer layer, final EnumFacing side, final long rand, final boolean overrideTint) {
        return cube.getBakedQuad(world, pos, offset, state, blockModel, side, layer, rand, overrideTint, -1);
    }
    
    public static List<BakedQuad> getBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final boolean threaded) {
        final ArrayList<BakedQuad> baked = new ArrayList<BakedQuad>();
        Block renderBlock = null;
        if (state == null && CreativeBakedModel.lastItemStack != null) {
            renderBlock = Block.func_149634_a(CreativeBakedModel.lastItemStack.func_77973_b());
        }
        else if (state != null) {
            renderBlock = state.func_177230_c();
        }
        final TileEntity te = (state instanceof TileEntityState) ? ((TileEntityState)state).te : null;
        final ItemStack stack = (state != null) ? null : CreativeBakedModel.lastItemStack;
        List<? extends RenderBox> cubes = null;
        ICreativeRendered renderer = null;
        if (renderBlock instanceof ICreativeRendered) {
            renderer = (ICreativeRendered)renderBlock;
        }
        else if (CreativeBakedModel.lastItemStack != null && CreativeBakedModel.lastItemStack.func_77973_b() instanceof ICreativeRendered) {
            renderer = (ICreativeRendered)CreativeBakedModel.lastItemStack.func_77973_b();
        }
        final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        if (side == null) {
            return baked;
        }
        if (renderer != null) {
            final List<BakedQuad> cached = renderer.getCachedModel(side, layer, state, te, stack, threaded);
            if (cached != null) {
                return cached;
            }
            cubes = renderer.getRenderingCubes(state, te, stack);
        }
        if (cubes != null) {
            return getBlockQuads(cubes, baked, renderer, side, state, layer, renderBlock, te, rand, stack, threaded);
        }
        return baked;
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
        return getWoodenTexture();
    }
    
    private static TRSRTransformation get(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        return TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null));
    }
    
    private static TRSRTransformation leftify(final TRSRTransformation transform) {
        return TRSRTransformation.blockCenterToCorner(CreativeBakedModel.flipX.compose(TRSRTransformation.blockCornerToCenter(transform)).compose(CreativeBakedModel.flipX));
    }
    
    public static final void loadTransformation() {
        final TRSRTransformation thirdperson = get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f);
        final ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation> builder = (ImmutableMap.Builder<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder();
        builder.put((Object)ItemCameraTransforms.TransformType.GUI, (Object)get(0.0f, 0.0f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f));
        builder.put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.25f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)thirdperson);
        builder.put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)leftify(thirdperson));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 45.0f, 0.0f, 0.4f));
        builder.put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 225.0f, 0.0f, 0.4f));
        final IModelState perState = (IModelState)new SimpleModelState(ImmutableMap.copyOf((Map)builder.build()));
        CreativeBakedModel.baseState = perState.apply((Optional)Optional.empty()).orElse(TRSRTransformation.identity());
        CreativeBakedModel.cameraTransforms = (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.copyOf((Map)builder.build());
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        if (CreativeBakedModel.cameraTransforms == null) {
            loadTransformation();
        }
        if (CreativeBakedModel.lastItemStack != null) {
            ICreativeRendered renderer = null;
            final Block block = Block.func_149634_a(CreativeBakedModel.lastItemStack.func_77973_b());
            if (block instanceof ICreativeRendered) {
                renderer = (ICreativeRendered)block;
            }
            else if (CreativeBakedModel.lastItemStack != null && CreativeBakedModel.lastItemStack.func_77973_b() instanceof ICreativeRendered) {
                renderer = (ICreativeRendered)CreativeBakedModel.lastItemStack.func_77973_b();
            }
            if (renderer != null) {
                renderer.applyCustomOpenGLHackery(CreativeBakedModel.lastItemStack, cameraTransformType);
            }
        }
        final TRSRTransformation tr = (TRSRTransformation)CreativeBakedModel.cameraTransforms.get((Object)cameraTransformType);
        Matrix4f mat = null;
        if (tr != null && !tr.equals((Object)TRSRTransformation.identity())) {
            mat = TRSRTransformation.blockCornerToCenter(tr).getMatrix();
        }
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)mat);
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return CreativeBakedModel.customOverride;
    }
    
    static {
        CreativeBakedModel.mc = Minecraft.func_71410_x();
        CreativeBakedModel.itemColores = null;
        CreativeBakedModel.lastItemStack = null;
        CreativeBakedModel.customOverride = new ItemOverrideList(new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                CreativeBakedModel.lastItemStack = stack;
                return super.handleItemState(originalModel, stack, world, entity);
            }
        };
        flipX = new TRSRTransformation((Vector3f)null, (Quat4f)null, new Vector3f(-1.0f, 1.0f, 1.0f), (Quat4f)null);
    }
}
