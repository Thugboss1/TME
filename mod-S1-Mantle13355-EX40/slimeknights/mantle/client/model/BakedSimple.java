// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.model;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedSimple implements IBakedModel
{
    private final List<BakedQuad> quads;
    private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private final TextureAtlasSprite particle;
    private final boolean ambientOcclusion;
    private final boolean isGui3d;
    private final ItemOverrideList overrides;
    
    public BakedSimple(final ImmutableList<BakedQuad> quads, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms, final IBakedModel base) {
        this((List<BakedQuad>)quads, transforms, base.func_177554_e(), base.func_177555_b(), base.func_177556_c(), base.func_188617_f());
    }
    
    public BakedSimple(final List<BakedQuad> quads, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms, final IBakedModel base) {
        this(quads, transforms, base.func_177554_e(), base.func_177555_b(), base.func_177556_c(), base.func_188617_f());
    }
    
    public BakedSimple(final List<BakedQuad> quads, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms, final TextureAtlasSprite particle, final boolean ambientOcclusion, final boolean isGui3d, final ItemOverrideList overrides) {
        this.quads = quads;
        this.particle = particle;
        this.transforms = transforms;
        this.ambientOcclusion = ambientOcclusion;
        this.isGui3d = isGui3d;
        this.overrides = overrides;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.quads;
    }
    
    public boolean func_177555_b() {
        return this.ambientOcclusion;
    }
    
    public boolean func_177556_c() {
        return this.isGui3d;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.particle;
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.overrides;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, cameraTransformType);
    }
    
    public static class Wrapper extends BakedSimple
    {
        private final IBakedModel parent;
        
        public Wrapper(final ImmutableList<BakedQuad> quads, final IBakedModel base) {
            super(quads, null, base);
            this.parent = base;
        }
        
        @Override
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)this.parent.handlePerspective(cameraTransformType);
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, pair.getRight());
        }
    }
}
