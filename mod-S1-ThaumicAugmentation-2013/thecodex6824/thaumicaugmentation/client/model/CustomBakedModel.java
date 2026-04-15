// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CustomBakedModel implements IBakedModel
{
    protected final List<BakedQuad> quads;
    protected ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transform;
    
    public CustomBakedModel(final List<BakedQuad> q, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
        this.quads = q;
        this.transform = transforms;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null) {
            return this.quads;
        }
        return Collections.emptyList();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.quads.isEmpty() ? null : this.quads.get(0).func_187508_a();
    }
    
    public boolean func_177555_b() {
        return !this.quads.isEmpty() && this.quads.get(0).shouldApplyDiffuseLighting();
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transform, cameraTransformType);
    }
}
