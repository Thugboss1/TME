// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraft.util.math.Vec3i;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import com.google.common.base.Objects;
import net.minecraftforge.client.model.pipeline.QuadGatheringTransformer;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.AEBaseTileBlock;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import java.util.ArrayList;
import appeng.client.render.FacingToRotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.google.common.cache.LoadingCache;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class AutoRotatingModel implements IBakedModel
{
    private final IBakedModel parent;
    private final LoadingCache<AutoRotatingCacheKey, List<BakedQuad>> quadCache;
    
    public AutoRotatingModel(final IBakedModel parent) {
        this.parent = parent;
        this.quadCache = (LoadingCache<AutoRotatingCacheKey, List<BakedQuad>>)CacheBuilder.newBuilder().maximumSize(252L).build((CacheLoader)new CacheLoader<AutoRotatingCacheKey, List<BakedQuad>>() {
            public List<BakedQuad> load(final AutoRotatingCacheKey key) throws Exception {
                return AutoRotatingModel.this.getRotatedModel(key.getBlockState(), key.getSide(), key.getForward(), key.getUp());
            }
        });
    }
    
    private List<BakedQuad> getRotatedModel(final IBlockState state, final EnumFacing side, final EnumFacing forward, final EnumFacing up) {
        final FacingToRotation f2r = FacingToRotation.get(forward, up);
        final List<BakedQuad> original = this.parent.func_188616_a(state, f2r.resultingRotate(side), 0L);
        final List<BakedQuad> rotated = new ArrayList<BakedQuad>(original.size());
        for (final BakedQuad quad : original) {
            final VertexFormat format = quad.getFormat();
            final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
            final VertexRotator rot = new VertexRotator(f2r, quad.func_178210_d());
            rot.setParent((IVertexConsumer)builder);
            quad.pipe((IVertexConsumer)rot);
            if (quad.func_178210_d() != null) {
                builder.setQuadOrientation(f2r.rotate(quad.func_178210_d()));
            }
            else {
                builder.setQuadOrientation((EnumFacing)null);
            }
            final BakedQuad unpackedQuad = (BakedQuad)builder.build();
            final BakedQuad packedQuad = new BakedQuad(unpackedQuad.func_178209_a(), quad.func_178211_c(), unpackedQuad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
            rotated.add(packedQuad);
        }
        return rotated;
    }
    
    public boolean func_177555_b() {
        return this.parent.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.parent.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.parent.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.parent.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.parent.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.parent.func_188617_f();
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (!(state instanceof IExtendedBlockState)) {
            return this.parent.func_188616_a(state, side, rand);
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        final EnumFacing forward = (EnumFacing)extState.getValue((IUnlistedProperty)AEBaseTileBlock.FORWARD);
        final EnumFacing up = (EnumFacing)extState.getValue((IUnlistedProperty)AEBaseTileBlock.UP);
        if (forward == null || up == null) {
            return this.parent.func_188616_a(state, side, rand);
        }
        if (extState.getUnlistedProperties().size() != 2) {
            return this.getRotatedModel((IBlockState)extState, side, forward, up);
        }
        final AutoRotatingCacheKey key = new AutoRotatingCacheKey(extState.getClean(), forward, up, side);
        return (List)this.quadCache.getUnchecked((Object)key);
    }
    
    public static class VertexRotator extends QuadGatheringTransformer
    {
        private final FacingToRotation f2r;
        private final EnumFacing face;
        
        public VertexRotator(final FacingToRotation f2r, final EnumFacing face) {
            this.f2r = f2r;
            this.face = face;
        }
        
        public void setParent(final IVertexConsumer parent) {
            super.setParent(parent);
            if (Objects.equal((Object)this.getVertexFormat(), (Object)parent.getVertexFormat())) {
                return;
            }
            this.setVertexFormat(parent.getVertexFormat());
        }
        
        protected void processQuad() {
            final VertexFormat format = this.parent.getVertexFormat();
            final int count = format.func_177345_h();
            for (int v = 0; v < 4; ++v) {
                for (int e = 0; e < count; ++e) {
                    final VertexFormatElement element = format.func_177348_c(e);
                    if (element.func_177375_c() == VertexFormatElement.EnumUsage.POSITION) {
                        this.parent.put(e, this.transform(this.quadData[e][v]));
                    }
                    else if (element.func_177375_c() == VertexFormatElement.EnumUsage.NORMAL) {
                        this.parent.put(e, this.transformNormal(this.quadData[e][v]));
                    }
                    else {
                        this.parent.put(e, this.quadData[e][v]);
                    }
                }
            }
        }
        
        private float[] transform(final float[] fs) {
            switch (fs.length) {
                case 3: {
                    final Vector3f vector3f;
                    final Vector3f vec = vector3f = new Vector3f(fs[0], fs[1], fs[2]);
                    vector3f.x -= 0.5f;
                    final Vector3f vector3f2 = vec;
                    vector3f2.y -= 0.5f;
                    final Vector3f vector3f3 = vec;
                    vector3f3.z -= 0.5f;
                    this.f2r.getMat().transform(vec);
                    final Vector3f vector3f4 = vec;
                    vector3f4.x += 0.5f;
                    final Vector3f vector3f5 = vec;
                    vector3f5.y += 0.5f;
                    final Vector3f vector3f6 = vec;
                    vector3f6.z += 0.5f;
                    return new float[] { vec.x, vec.y, vec.z };
                }
                case 4: {
                    final Vector4f vector4f;
                    final Vector4f vecc = vector4f = new Vector4f(fs[0], fs[1], fs[2], fs[3]);
                    vector4f.x -= 0.5f;
                    final Vector4f vector4f2 = vecc;
                    vector4f2.y -= 0.5f;
                    final Vector4f vector4f3 = vecc;
                    vector4f3.z -= 0.5f;
                    this.f2r.getMat().transform((Tuple4f)vecc);
                    final Vector4f vector4f4 = vecc;
                    vector4f4.x += 0.5f;
                    final Vector4f vector4f5 = vecc;
                    vector4f5.y += 0.5f;
                    final Vector4f vector4f6 = vecc;
                    vector4f6.z += 0.5f;
                    return new float[] { vecc.x, vecc.y, vecc.z, vecc.w };
                }
                default: {
                    return fs;
                }
            }
        }
        
        private float[] transformNormal(final float[] fs) {
            if (this.face == null) {
                switch (fs.length) {
                    case 3: {
                        final Vector3f vec = new Vector3f(fs);
                        this.f2r.getMat().transform(vec);
                        return new float[] { vec.getX(), vec.getY(), vec.getZ() };
                    }
                    case 4: {
                        final Vector4f vec2 = new Vector4f(fs);
                        this.f2r.getMat().transform((Tuple4f)vec2);
                        return new float[] { vec2.getX(), vec2.getY(), vec2.getZ(), 0.0f };
                    }
                    default: {
                        return fs;
                    }
                }
            }
            else {
                switch (fs.length) {
                    case 3: {
                        final Vec3i vec3 = this.f2r.rotate(this.face).func_176730_m();
                        return new float[] { (float)vec3.func_177958_n(), (float)vec3.func_177956_o(), (float)vec3.func_177952_p() };
                    }
                    case 4: {
                        final Vector4f veccc = new Vector4f(fs[0], fs[1], fs[2], fs[3]);
                        final Vec3i vecc = this.f2r.rotate(this.face).func_176730_m();
                        return new float[] { (float)vecc.func_177958_n(), (float)vecc.func_177956_o(), (float)vecc.func_177952_p(), veccc.w };
                    }
                    default: {
                        return fs;
                    }
                }
            }
        }
        
        public void setQuadTint(final int tint) {
            this.parent.setQuadTint(tint);
        }
        
        public void setQuadOrientation(final EnumFacing orientation) {
            this.parent.setQuadOrientation(orientation);
        }
        
        public void setApplyDiffuseLighting(final boolean diffuse) {
            this.parent.setApplyDiffuseLighting(diffuse);
        }
        
        public void setTexture(final TextureAtlasSprite texture) {
            this.parent.setTexture(texture);
        }
    }
}
