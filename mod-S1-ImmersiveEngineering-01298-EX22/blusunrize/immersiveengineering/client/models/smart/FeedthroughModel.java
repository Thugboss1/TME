// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.smart;

import net.minecraft.client.renderer.vertex.VertexFormat;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.color.BlockColors;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import java.util.ArrayList;
import java.util.Set;
import blusunrize.immersiveengineering.common.util.Utils;
import com.google.common.collect.ImmutableSet;
import java.util.Objects;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_Connector;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraftforge.client.model.ModelLoader;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.concurrent.ExecutionException;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.MinecraftForgeClient;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFeedthrough;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IExtendedBlockState;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.api.energy.wires.WireApi;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class FeedthroughModel implements IBakedModel
{
    public static final Cache<FeedthroughCacheKey, SpecificFeedthroughModel> CACHE;
    private ItemCameraTransforms transform;
    private static final FeedthroughItemOverride INSTANCE;
    
    public FeedthroughModel() {
        this.transform = new ItemCameraTransforms(new ItemTransformVec3f(new Vector3f(75.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f)), new ItemTransformVec3f(new Vector3f(75.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f)), new ItemTransformVec3f(new Vector3f(0.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f)), new ItemTransformVec3f(new Vector3f(0.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f)), new ItemTransformVec3f(new Vector3f(), new Vector3f(), new Vector3f()), new ItemTransformVec3f(new Vector3f(30.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.6f, 0.6f, 0.6f)), new ItemTransformVec3f(new Vector3f(), new Vector3f(0.0f, 0.3f, 0.0f), new Vector3f(0.25f, 0.25f, 0.25f)), new ItemTransformVec3f(new Vector3f(0.0f, 180.0f, 45.0f), new Vector3f(0.0f, 0.0f, -0.1875f), new Vector3f(0.5f, 0.5f, 0.5f)));
        final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter = (Function<ResourceLocation, TextureAtlasSprite>)(rl -> Minecraft.func_71410_x().func_147117_R().func_110572_b(rl.toString()));
        for (final WireApi.FeedthroughModelInfo f : WireApi.INFOS.values()) {
            f.onResourceReload(bakedTextureGetter, DefaultVertexFormats.field_176599_b);
        }
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        IBlockState baseState = Blocks.field_150348_b.func_176223_P();
        WireType wire = WireType.COPPER;
        EnumFacing facing = EnumFacing.NORTH;
        int offset = 1;
        BlockPos p = null;
        World w = null;
        if (state instanceof IExtendedBlockState) {
            final TileEntity te = (TileEntity)((IExtendedBlockState)state).getValue((IUnlistedProperty)IEProperties.TILEENTITY_PASSTHROUGH);
            if (te instanceof TileEntityFeedthrough) {
                baseState = ((TileEntityFeedthrough)te).stateForMiddle;
                wire = ((TileEntityFeedthrough)te).reference;
                facing = ((TileEntityFeedthrough)te).getFacing();
                offset = ((TileEntityFeedthrough)te).offset;
                p = te.func_174877_v();
                w = te.func_145831_w();
            }
        }
        final BlockPos pFinal = p;
        final World wFinal = w;
        final FeedthroughCacheKey key = new FeedthroughCacheKey(wire, baseState, offset, facing, MinecraftForgeClient.getRenderLayer());
        try {
            return ((SpecificFeedthroughModel)FeedthroughModel.CACHE.get((Object)key, () -> new SpecificFeedthroughModel(key, wFinal, pFinal))).func_188616_a(state, side, rand);
        }
        catch (final ExecutionException e) {
            e.printStackTrace();
            return (List<BakedQuad>)ImmutableList.of();
        }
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
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return (TextureAtlasSprite)ModelLoader.White.INSTANCE;
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return this.transform;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return FeedthroughModel.INSTANCE;
    }
    
    static {
        CACHE = CacheBuilder.newBuilder().expireAfterAccess(2L, TimeUnit.MINUTES).maximumSize(100L).build();
        INSTANCE = new FeedthroughItemOverride();
    }
    
    private static class FeedthroughItemOverride extends ItemOverrideList
    {
        private static Cache<ItemStack, FeedthroughModel> ITEM_MODEL_CACHE;
        
        public FeedthroughItemOverride() {
            super((List)ImmutableList.of());
        }
        
        @Nonnull
        public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            final Item connItem = Item.func_150898_a((Block)IEContent.blockConnectors);
            if (stack != null && stack.func_77973_b() == connItem && stack.func_77960_j() == BlockTypes_Connector.FEEDTHROUGH.ordinal()) {
                try {
                    return (IBakedModel)FeedthroughItemOverride.ITEM_MODEL_CACHE.get((Object)stack, () -> new SpecificFeedthroughModel(stack));
                }
                catch (final ExecutionException e) {
                    e.printStackTrace();
                }
            }
            return originalModel;
        }
        
        static {
            FeedthroughItemOverride.ITEM_MODEL_CACHE = (Cache<ItemStack, FeedthroughModel>)CacheBuilder.newBuilder().maximumSize(100L).expireAfterAccess(60L, TimeUnit.SECONDS).build();
        }
    }
    
    private static class FeedthroughCacheKey
    {
        final WireType type;
        final IBlockState baseState;
        final int offset;
        final EnumFacing facing;
        final BlockRenderLayer layer;
        
        public FeedthroughCacheKey(final WireType type, final IBlockState baseState, final int offset, final EnumFacing facing, final BlockRenderLayer layer) {
            this.type = type;
            this.baseState = baseState;
            this.offset = offset;
            this.facing = facing;
            this.layer = layer;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final FeedthroughCacheKey that = (FeedthroughCacheKey)o;
            return this.offset == that.offset && Objects.equals(this.type, that.type) && Utils.areStatesEqual(this.baseState, that.baseState, (Set<Object>)ImmutableSet.of(), false) && this.facing == that.facing && Objects.equals(this.layer, that.layer);
        }
        
        @Override
        public int hashCode() {
            final int ret = Utils.hashBlockstate(this.baseState, (Set<Object>)ImmutableSet.of(), false);
            return 31 * ret + Objects.hash(this.type, this.offset, this.facing, this.layer);
        }
    }
    
    private static class SpecificFeedthroughModel extends FeedthroughModel
    {
        private static final float[] WHITE;
        private static final Vector3f[] vertices;
        List<List<BakedQuad>> quads;
        
        public SpecificFeedthroughModel(final ItemStack stack) {
            this.quads = new ArrayList<List<BakedQuad>>(6);
            final WireType w = WireType.getValue(ItemNBTHelper.getString(stack, "wire"));
            final IBlockState state = Utils.stateFromNBT(ItemNBTHelper.getTagCompound(stack, "middle"));
            this.init(new FeedthroughCacheKey(w, state, Integer.MAX_VALUE, EnumFacing.NORTH, null), null, null);
        }
        
        public SpecificFeedthroughModel(final FeedthroughCacheKey key, final World w, final BlockPos p) {
            this.quads = new ArrayList<List<BakedQuad>>(6);
            this.init(key, w, p);
        }
        
        private void init(final FeedthroughCacheKey k, @Nullable final World world, @Nullable final BlockPos pos) {
            final IBakedModel model = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(k.baseState);
            Function<Integer, Integer> colorMultiplier = null;
            if (world != null && pos != null) {
                final BlockColors colors = Minecraft.func_71410_x().func_184125_al();
                colorMultiplier = (Function<Integer, Integer>)(i -> colors.func_186724_a(k.baseState, (IBlockAccess)world, pos, (int)i));
            }
            else {
                final ItemColors colors2 = Minecraft.func_71410_x().getItemColors();
                final ItemStack stack = new ItemStack(k.baseState.func_177230_c(), 1, k.baseState.func_177230_c().func_176201_c(k.baseState));
                final BlockColors colors;
                colorMultiplier = (Function<Integer, Integer>)(i -> colors.func_186728_a(stack, (int)i));
            }
            for (int j = 0; j < 7; ++j) {
                final EnumFacing side = (j < 6) ? EnumFacing.field_82609_l[j] : null;
                EnumFacing facing = k.facing;
                switch (k.offset) {
                    case 0: {
                        if (k.layer == null || k.baseState.func_177230_c().canRenderInLayer(k.baseState, k.layer)) {
                            final Function<BakedQuad, BakedQuad> tintTransformer = ApiUtils.transformQuad(new Matrix4(), DefaultVertexFormats.field_176599_b, colorMultiplier);
                            this.quads.add((List<BakedQuad>)model.func_188616_a(k.baseState, side, 0L).stream().map(tintTransformer).collect(Collectors.toCollection(ArrayList::new)));
                            break;
                        }
                        break;
                    }
                    case 1: {
                        facing = facing.func_176734_d();
                    }
                    case -1: {
                        if (k.layer == BlockRenderLayer.SOLID) {
                            this.quads.add(this.getConnQuads(facing, side, k.type, new Matrix4()));
                            break;
                        }
                        break;
                    }
                    case Integer.MAX_VALUE: {
                        Matrix4 mat = new Matrix4();
                        mat.translate(0.0, 0.0, 1.0);
                        final List<BakedQuad> all = new ArrayList<BakedQuad>(this.getConnQuads(facing, side, k.type, mat));
                        mat = new Matrix4();
                        mat.translate(0.0, 0.0, -1.0);
                        all.addAll(this.getConnQuads(facing.func_176734_d(), side, k.type, mat));
                        final Function<BakedQuad, BakedQuad> tintTransformer2 = ApiUtils.transformQuad(new Matrix4(), DefaultVertexFormats.field_176599_b, colorMultiplier);
                        all.addAll((Collection<? extends BakedQuad>)model.func_188616_a(k.baseState, side, 0L).stream().map(tintTransformer2).collect(Collectors.toCollection(ArrayList::new)));
                        this.quads.add(all);
                        break;
                    }
                }
                if (this.quads.size() <= j) {
                    this.quads.add((List<BakedQuad>)ImmutableList.of());
                }
            }
        }
        
        private List<BakedQuad> getConnQuads(final EnumFacing facing, final EnumFacing side, final WireType type, final Matrix4 mat) {
            final WireApi.FeedthroughModelInfo info = WireApi.INFOS.get(type);
            mat.translate(0.5, 0.5, 0.5);
            if (facing.func_176740_k() == EnumFacing.Axis.Y) {
                if (facing == EnumFacing.UP) {
                    mat.rotate(3.141592653589793, 1.0, 0.0, 0.0);
                }
            }
            else {
                final EnumFacing rotateAround = facing.func_176732_a(EnumFacing.Axis.Y);
                mat.rotate(1.5707963267948966, rotateAround.func_82601_c(), rotateAround.func_96559_d(), rotateAround.func_82599_e());
            }
            mat.translate(-0.5, -0.5, -0.5);
            final List<BakedQuad> conn = new ArrayList<BakedQuad>(info.model.func_188616_a((IBlockState)null, side, 0L));
            if (side == facing) {
                conn.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, SpecificFeedthroughModel.vertices, EnumFacing.UP, info.tex, info.uvs, SpecificFeedthroughModel.WHITE, false));
            }
            final Function<BakedQuad, BakedQuad> transf = ApiUtils.transformQuad(mat, null, null);
            if (transf != null) {
                return conn.stream().map((Function<? super Object, ?>)transf).collect((Collector<? super Object, ?, List<BakedQuad>>)Collectors.toList());
            }
            return conn;
        }
        
        @Nonnull
        @Override
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return this.quads.get((side == null) ? 6 : side.func_176745_a());
        }
        
        static {
            WHITE = new float[] { 1.0f, 1.0f, 1.0f, 1.0f };
            vertices = new Vector3f[] { new Vector3f(0.75f, 0.001f, 0.75f), new Vector3f(0.75f, 0.001f, 0.25f), new Vector3f(0.25f, 0.001f, 0.25f), new Vector3f(0.25f, 0.001f, 0.75f) };
        }
    }
}
