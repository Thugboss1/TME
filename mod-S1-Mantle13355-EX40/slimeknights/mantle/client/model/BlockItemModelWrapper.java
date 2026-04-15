// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.model;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import slimeknights.mantle.client.ModelHelper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BlockItemModelWrapper implements IBakedModel
{
    private final IBakedModel parent;
    
    public BlockItemModelWrapper(final IBakedModel parent) {
        this.parent = parent;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        Matrix4f matrix = null;
        if (cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND) {
            matrix = ModelHelper.BLOCK_THIRD_PERSON_RIGHT.getMatrix();
        }
        else if (cameraTransformType == ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND) {
            matrix = ModelHelper.BLOCK_THIRD_PERSON_LEFT.getMatrix();
        }
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)matrix);
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.parent.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return false;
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
        return ItemOverrideList.field_188022_a;
    }
}
