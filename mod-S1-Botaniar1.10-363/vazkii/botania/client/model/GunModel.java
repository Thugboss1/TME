// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.ArrayList;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.VertexTransformer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Preconditions;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.item.ItemManaGun;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import java.util.List;
import com.google.common.collect.ImmutableList;
import java.util.IdentityHashMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class GunModel implements IBakedModel
{
    private final IBakedModel originalModel;
    private final ItemOverrideList itemHandler;
    private final IdentityHashMap<IBakedModel, CompositeBakedModel> cache;
    
    public GunModel(final IBakedModel originalModel) {
        this.itemHandler = new ItemOverrideList((List)ImmutableList.of()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel model, final ItemStack stack, final World world, final EntityLivingBase entity) {
                final ItemStack lens = ItemManaGun.getLens(stack);
                if (!lens.func_190926_b()) {
                    final IBakedModel lensModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(lens);
                    return (IBakedModel)GunModel.this.getModel(lensModel);
                }
                return (IBakedModel)GunModel.this;
            }
        };
        this.cache = new IdentityHashMap<IBakedModel, CompositeBakedModel>();
        this.originalModel = (IBakedModel)Preconditions.checkNotNull((Object)originalModel);
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.itemHandler;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.originalModel.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.originalModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.originalModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.originalModel.func_188618_c();
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.originalModel.func_177554_e();
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return this.originalModel.func_177552_f();
    }
    
    private CompositeBakedModel getModel(final IBakedModel lens) {
        CompositeBakedModel model = this.cache.get(lens);
        if (model == null) {
            model = new CompositeBakedModel(lens, this.originalModel);
            this.cache.put(lens, model);
        }
        return model;
    }
    
    protected static BakedQuad transform(final BakedQuad quad, final TRSRTransformation transform) {
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(DefaultVertexFormats.field_176599_b);
        final IVertexConsumer consumer = (IVertexConsumer)new VertexTransformer(builder) {
            public void put(final int element, final float... data) {
                final VertexFormatElement formatElement = DefaultVertexFormats.field_176599_b.func_177348_c(element);
                switch (formatElement.func_177375_c()) {
                    case POSITION: {
                        final float[] newData = new float[4];
                        final Vector4f vec = new Vector4f(data);
                        transform.getMatrix().transform((Tuple4f)vec);
                        vec.get(newData);
                        this.parent.put(element, newData);
                        break;
                    }
                    default: {
                        this.parent.put(element, data);
                        break;
                    }
                }
            }
        };
        quad.pipe(consumer);
        return (BakedQuad)builder.build();
    }
    
    private static class CompositeBakedModel implements IBakedModel
    {
        private final IBakedModel gun;
        private final List<BakedQuad> genQuads;
        private final Map<EnumFacing, List<BakedQuad>> faceQuads;
        
        CompositeBakedModel(final IBakedModel lens, final IBakedModel gun) {
            this.faceQuads = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
            this.gun = gun;
            final ImmutableList.Builder<BakedQuad> genBuilder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            final TRSRTransformation transform = TRSRTransformation.blockCenterToCorner(new TRSRTransformation(new Vector3f(-0.4f, 0.25f, 0.0f), (Quat4f)null, new Vector3f(0.625f, 0.625f, 0.625f), TRSRTransformation.quatFromXYZ(0.0f, 1.5707964f, 0.0f)));
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                this.faceQuads.put(e, new ArrayList<BakedQuad>());
            }
            for (final BakedQuad quad : lens.func_188616_a((IBlockState)null, (EnumFacing)null, 0L)) {
                genBuilder.add((Object)GunModel.transform(quad, transform));
            }
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                this.faceQuads.get(e).addAll((Collection)lens.func_188616_a((IBlockState)null, e, 0L).stream().map(input -> GunModel.transform(input, transform)).collect(Collectors.toList()));
            }
            genBuilder.addAll((Iterable)gun.func_188616_a((IBlockState)null, (EnumFacing)null, 0L));
            for (final EnumFacing e : EnumFacing.field_82609_l) {
                this.faceQuads.get(e).addAll(gun.func_188616_a((IBlockState)null, e, 0L));
            }
            this.genQuads = (List<BakedQuad>)genBuilder.build();
        }
        
        @Nonnull
        public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing face, final long rand) {
            return (face == null) ? this.genQuads : this.faceQuads.get(face);
        }
        
        public boolean func_177555_b() {
            return this.gun.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return this.gun.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return this.gun.func_188618_c();
        }
        
        @Nonnull
        public TextureAtlasSprite func_177554_e() {
            return this.gun.func_177554_e();
        }
        
        @Nonnull
        public ItemCameraTransforms func_177552_f() {
            return this.gun.func_177552_f();
        }
        
        @Nonnull
        public ItemOverrideList func_188617_f() {
            return ItemOverrideList.field_188022_a;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(@Nonnull final ItemCameraTransforms.TransformType cameraTransformType) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)this.gun.handlePerspective(cameraTransformType);
            if (pair != null && pair.getRight() != null) {
                return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, pair.getRight());
            }
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)TRSRTransformation.identity().getMatrix());
        }
    }
}
