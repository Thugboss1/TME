// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.model;

import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.vecmath.Matrix3f;
import javax.vecmath.Matrix4f;
import net.minecraftforge.client.model.pipeline.VertexTransformer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class TRSRBakedModel implements IBakedModel
{
    protected final IBakedModel original;
    protected final TRSRTransformation transformation;
    private final TRSROverride override;
    private final int faceOffset;
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float scale) {
        this(original, x, y, z, 0.0f, 0.0f, 0.0f, scale, scale, scale);
    }
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float rotX, final float rotY, final float rotZ, final float scale) {
        this(original, x, y, z, rotX, rotY, rotZ, scale, scale, scale);
    }
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float rotX, final float rotY, final float rotZ, final float scaleX, final float scaleY, final float scaleZ) {
        this(original, new TRSRTransformation(new Vector3f(x, y, z), (Quat4f)null, new Vector3f(scaleX, scaleY, scaleZ), TRSRTransformation.quatFromXYZ(rotX, rotY, rotZ)));
    }
    
    public TRSRBakedModel(final IBakedModel original, final TRSRTransformation transform) {
        this.original = original;
        this.transformation = TRSRTransformation.blockCenterToCorner(transform);
        this.override = new TRSROverride(this);
        this.faceOffset = 0;
    }
    
    public TRSRBakedModel(final IBakedModel original, final EnumFacing facing) {
        this.original = original;
        this.override = new TRSROverride(this);
        this.faceOffset = 4 + EnumFacing.NORTH.func_176736_b() - facing.func_176736_b();
        final double r = 3.141592653589793 * (360 - facing.func_176734_d().func_176736_b() * 90) / 180.0;
        final TRSRTransformation t = new TRSRTransformation((Vector3f)null, (Quat4f)null, (Vector3f)null, TRSRTransformation.quatFromXYZ(0.0f, (float)r, 0.0f));
        this.transformation = TRSRTransformation.blockCenterToCorner(t);
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, EnumFacing side, final long rand) {
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        if (!this.original.func_188618_c()) {
            try {
                if (side != null && side.func_176736_b() > -1) {
                    side = EnumFacing.func_176731_b((side.func_176736_b() + this.faceOffset) % 4);
                }
                for (final BakedQuad quad : this.original.func_188616_a(state, side, rand)) {
                    final Transformer transformer = new Transformer(this.transformation, quad.getFormat());
                    quad.pipe((IVertexConsumer)transformer);
                    builder.add((Object)transformer.build());
                }
            }
            catch (final Exception ex) {}
        }
        return (List<BakedQuad>)builder.build();
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return this.original.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.original.func_188618_c();
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.original.func_177554_e();
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return this.original.func_177552_f();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.override;
    }
    
    private static class TRSROverride extends ItemOverrideList
    {
        private final TRSRBakedModel model;
        
        public TRSROverride(final TRSRBakedModel model) {
            super((List)ImmutableList.of());
            this.model = model;
        }
        
        @Nonnull
        public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nonnull final World world, @Nonnull final EntityLivingBase entity) {
            final IBakedModel baked = this.model.original.func_188617_f().handleItemState(originalModel, stack, world, entity);
            return (IBakedModel)new TRSRBakedModel(baked, this.model.transformation);
        }
    }
    
    private static class Transformer extends VertexTransformer
    {
        protected Matrix4f transformation;
        protected Matrix3f normalTransformation;
        
        public Transformer(final TRSRTransformation transformation, final VertexFormat format) {
            super((IVertexConsumer)new UnpackedBakedQuad.Builder(format));
            this.transformation = transformation.getMatrix();
            this.normalTransformation = new Matrix3f();
            this.transformation.getRotationScale(this.normalTransformation);
            this.normalTransformation.invert();
            this.normalTransformation.transpose();
        }
        
        public void put(final int element, float... data) {
            final VertexFormatElement.EnumUsage usage = this.parent.getVertexFormat().func_177348_c(element).func_177375_c();
            if (usage == VertexFormatElement.EnumUsage.POSITION && data.length >= 3) {
                final Vector4f vec = new Vector4f(data[0], data[1], data[2], 1.0f);
                this.transformation.transform((Tuple4f)vec);
                data = new float[4];
                vec.get(data);
            }
            else if (usage == VertexFormatElement.EnumUsage.NORMAL && data.length >= 3) {
                final Vector3f vec2 = new Vector3f(data);
                this.normalTransformation.transform((Tuple3f)vec2);
                vec2.normalize();
                data = new float[4];
                vec2.get(data);
            }
            super.put(element, data);
        }
        
        public UnpackedBakedQuad build() {
            return ((UnpackedBakedQuad.Builder)this.parent).build();
        }
    }
}
