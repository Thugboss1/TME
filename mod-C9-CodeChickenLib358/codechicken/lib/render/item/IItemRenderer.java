// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.item;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;

public interface IItemRenderer extends IBakedModel
{
    void renderItem(final ItemStack p0, final ItemCameraTransforms.TransformType p1);
    
    default Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        CCRenderItem.notifyTransform(cameraTransformType);
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, this.getTransforms(), cameraTransformType);
    }
    
    IModelState getTransforms();
    
    default List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return Collections.emptyList();
    }
    
    default boolean func_188618_c() {
        return true;
    }
    
    default TextureAtlasSprite func_177554_e() {
        return TextureUtils.getMissingSprite();
    }
    
    default ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
