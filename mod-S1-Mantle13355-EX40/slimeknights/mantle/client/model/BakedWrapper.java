// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.model;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.common.model.TRSRTransformation;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedWrapper implements IBakedModel
{
    protected final IBakedModel parent;
    
    public BakedWrapper(final IBakedModel parent) {
        this.parent = parent;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.parent.func_188616_a(state, side, rand);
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
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.parent.func_177554_e();
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return this.parent.func_177552_f();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.parent.func_188617_f();
    }
    
    public static class Perspective extends BakedWrapper implements IBakedModel
    {
        protected final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
        
        public Perspective(final IBakedModel parent, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
            super(parent);
            this.transforms = transforms;
        }
        
        public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, cameraTransformType);
        }
    }
}
