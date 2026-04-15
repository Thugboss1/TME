// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import javax.vecmath.Tuple3f;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.vecmath.Matrix3f;
import javax.vecmath.Matrix4f;
import net.minecraftforge.client.model.pipeline.VertexTransformer;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.EnumMap;
import java.util.Map;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.Maps;
import javax.vecmath.Quat4f;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Vector3f;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class TRSRBakedModel implements IBakedModel
{
    protected final ImmutableList<BakedQuad> general;
    protected final ImmutableMap<EnumFacing, ImmutableList<BakedQuad>> faces;
    protected final IBakedModel original;
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float scale) {
        this(original, x, y, z, 0.0f, 0.0f, 0.0f, scale, scale, scale);
    }
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float rotX, final float rotY, final float rotZ, final float scale) {
        this(original, x, y, z, rotX, rotY, rotZ, scale, scale, scale);
    }
    
    public TRSRBakedModel(final IBakedModel original, final float x, final float y, final float z, final float rotX, final float rotY, final float rotZ, final float scaleX, final float scaleY, final float scaleZ) {
        this(original, new TRSRTransformation(new Vector3f(x, y, z), (Quat4f)null, new Vector3f(scaleX, scaleY, scaleZ), TRSRTransformation.quatFromYXZ(rotY, rotX, rotZ)));
    }
    
    public TRSRBakedModel(final IBakedModel original, TRSRTransformation transform) {
        this.original = original;
        final ImmutableList.Builder<BakedQuad> builder = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
        transform = TRSRTransformation.blockCenterToCorner(transform);
        final EnumMap<EnumFacing, ImmutableList<BakedQuad>> faces = Maps.newEnumMap((Class)EnumFacing.class);
        for (final EnumFacing face : EnumFacing.values()) {
            if (!original.func_188618_c()) {
                for (final BakedQuad quad : original.func_188616_a((IBlockState)null, face, 0L)) {
                    final Transformer transformer = new Transformer(transform, quad.getFormat());
                    quad.pipe((IVertexConsumer)transformer);
                    builder.add((Object)transformer.build());
                }
            }
            faces.put(face, (ImmutableList<BakedQuad>)ImmutableList.of());
        }
        if (!original.func_188618_c()) {
            for (final BakedQuad quad2 : original.func_188616_a((IBlockState)null, (EnumFacing)null, 0L)) {
                final Transformer transformer2 = new Transformer(transform, quad2.getFormat());
                quad2.pipe((IVertexConsumer)transformer2);
                builder.add((Object)transformer2.build());
            }
        }
        this.general = (ImmutableList<BakedQuad>)builder.build();
        this.faces = (ImmutableMap<EnumFacing, ImmutableList<BakedQuad>>)Maps.immutableEnumMap((Map)faces);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side != null) {
            return (List)this.faces.get((Object)side);
        }
        return (List<BakedQuad>)this.general;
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
    
    public TextureAtlasSprite func_177554_e() {
        return this.original.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.original.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.original.func_188617_f();
    }
    
    public static class Transformer extends VertexTransformer
    {
        protected final Matrix4f transformation;
        protected final Matrix3f normalTransformation;
        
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
                final Vector4f vec = new Vector4f(data);
                vec.setW(1.0f);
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
