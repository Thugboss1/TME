// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraftforge.client.MinecraftForgeClient;
import java.util.function.Function;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.backend.model.PassthruModelBlock;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.util.BlockRenderLayer;
import java.util.EnumSet;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;

public abstract class XUBlockStatic extends XUBlock
{
    public final HashMap<IBlockState, EnumSet<BlockRenderLayer>> layerMap;
    public final HashMap<IBlockState, BoxModel> cachedModels;
    public final HashMap<IBlockState, BoxModel> cachedInvModels;
    
    public XUBlockStatic(final Material materialIn, final MapColor color) {
        super(materialIn, color);
        this.layerMap = new HashMap<IBlockState, EnumSet<BlockRenderLayer>>(1, 0.2f);
        this.cachedModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModel(state);
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
        this.cachedInvModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModelInv(state);
                    boxes.moveToCenterForInventoryRendering();
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
    }
    
    public XUBlockStatic(final Material materialIn) {
        super(materialIn);
        this.layerMap = new HashMap<IBlockState, EnumSet<BlockRenderLayer>>(1, 0.2f);
        this.cachedModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModel(state);
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
        this.cachedInvModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModelInv(state);
                    boxes.moveToCenterForInventoryRendering();
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
    }
    
    public XUBlockStatic() {
        this.layerMap = new HashMap<IBlockState, EnumSet<BlockRenderLayer>>(1, 0.2f);
        this.cachedModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModel(state);
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
        this.cachedInvModels = new HashMap<IBlockState, BoxModel>() {
            @Override
            public BoxModel get(final Object key) {
                BoxModel boxes = super.get(key);
                if (boxes == null || XUBlockStatic.recalc_models()) {
                    final IBlockState state = (IBlockState)((key != null) ? key : XUBlockStatic.this.func_176223_P());
                    boxes = XUBlockStatic.this.getModelInv(state);
                    boxes.moveToCenterForInventoryRendering();
                    super.put(state, boxes);
                }
                return boxes;
            }
        };
    }
    
    public static boolean recalc_models() {
        return ExtraUtils2.deobf_folder;
    }
    
    public static <K, V> HashMap<K, V> dummyCreateHash(final Object s) {
        return new HashMap<K, V>();
    }
    
    @Override
    public void registerTextures() {
        for (final IBlockState iBlockState : this.xuBlockState.func_177619_a()) {
            this.cachedModels.get(iBlockState).registerTextures();
        }
    }
    
    @Override
    public void clearCaches() {
        this.cachedModels.clear();
        this.cachedInvModels.clear();
        this.layerMap.clear();
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        return this.cachedModels.get((state == null) ? world.func_180495_p(pos) : state);
    }
    
    @Override
    public BoxModel getGenericWorldModel(final IBlockState state) {
        if (this.cachedModels == null) {
            return this.getModel(state);
        }
        return super.getGenericWorldModel(state);
    }
    
    @Nonnull
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        return this.cachedInvModels.get(this.xuBlockState.getStateFromItemStack(item));
    }
    
    public BoxModel getModelInv(final IBlockState state) {
        return this.getModel(state);
    }
    
    public abstract BoxModel getModel(final IBlockState p0);
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        EnumSet<BlockRenderLayer> set = this.layerMap.get(state);
        if (set == null) {
            set = EnumSet.noneOf(BlockRenderLayer.class);
            for (final Box box : this.cachedModels.get(state)) {
                set.add(box.layer);
            }
            this.layerMap.put(state, set);
        }
        return set.contains(layer);
    }
    
    @Override
    public AxisAlignedBB getCollisionBoundingBoxBase(final IBlockState state, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos) {
        return this.cachedModels.get(state).getAABB(true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public PassthruModelBlock createPassthruModel(final IBlockState state, final ModelResourceLocation location) {
        return new PassthruModelBlock(this, state, location) {
            HashMap<IBlockState, HashMap<EnumFacing, HashMap<BlockRenderLayer, List<BakedQuad>>>> cachedLists = new HashMap<IBlockState, HashMap<EnumFacing, HashMap<BlockRenderLayer, List<BakedQuad>>>>();
            
            @Nonnull
            @SideOnly(Side.CLIENT)
            @Override
            public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
                return this.cachedLists.computeIfAbsent(state, XUBlockStatic::dummyCreateHash).computeIfAbsent(side, XUBlockStatic::dummyCreateHash).computeIfAbsent(MinecraftForgeClient.getRenderLayer(), new Function<BlockRenderLayer, List<BakedQuad>>() {
                    @SideOnly(Side.CLIENT)
                    @Override
                    public List<BakedQuad> apply(final BlockRenderLayer layer) {
                        final MutableModel model = new MutableModel(Transforms.blockTransforms);
                        XUBlockStatic.this.cachedModels.get(state).loadIntoMutable(model, layer);
                        return model.func_188616_a(state, side, rand);
                    }
                });
            }
        };
    }
    
    @Override
    public boolean allowOverride() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public MutableModel recreateNewInstance(final MutableModel result) {
        return result;
    }
}
