// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.models;

import java.util.Collection;
import forestry.core.models.TRSRBakedModel;
import javax.vecmath.Quat4f;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Vector3f;
import net.minecraftforge.client.model.BakedItemModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.utils.ModelUtil;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import forestry.core.models.BlankModel;

public class ModelCrateBaked extends BlankModel
{
    private static final float CONTENT_RENDER_OFFSET_X = 0.0625f;
    private static final float CONTENT_RENDER_OFFSET_Z = 0.0078125f;
    private static final float CONTENT_RENDER_BLOCK_Z_SCALE = 0.078125f;
    private ContentModel contentModel;
    
    ModelCrateBaked(final List<BakedQuad> quads) {
        this.contentModel = new ContentModel((List)quads);
    }
    
    ModelCrateBaked(final List<BakedQuad> quads, final ItemStack content) {
        this.contentModel = new RawContentModel((List)quads, content);
    }
    
    @Override
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side != null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        if (this.contentModel.hasBakedModel()) {
            this.contentModel = this.contentModel.bake();
        }
        return this.contentModel.getQuads();
    }
    
    private class ContentModel
    {
        final List<BakedQuad> quads;
        
        private ContentModel(final List<BakedQuad> quads) {
            this.quads = quads;
        }
        
        public List<BakedQuad> getQuads() {
            return this.quads;
        }
        
        public ContentModel bake() {
            return this;
        }
        
        public boolean hasBakedModel() {
            return false;
        }
    }
    
    private class RawContentModel extends ContentModel
    {
        private final ItemStack content;
        
        private RawContentModel(final List<BakedQuad> quads, final ItemStack content) {
            super((List)quads);
            this.content = content;
        }
        
        @Override
        public ContentModel bake() {
            final IBakedModel bakedModel = ModelUtil.getModel(this.content);
            if (bakedModel != null) {
                final IBakedModel guiModel = (IBakedModel)bakedModel.handlePerspective(ItemCameraTransforms.TransformType.GUI).getKey();
                if (bakedModel instanceof BakedItemModel) {
                    final TRSRTransformation frontTransform = new TRSRTransformation(new Vector3f(-0.0625f, 0.0f, 0.0078125f), (Quat4f)null, new Vector3f(0.5f, 0.5f, 1.0f), (Quat4f)null);
                    final TRSRBakedModel frontModel = new TRSRBakedModel(guiModel, frontTransform);
                    this.quads.addAll(frontModel.func_188616_a(null, null, 0L));
                    final TRSRTransformation backTransform = new TRSRTransformation(new Vector3f(-0.0625f, 0.0f, -0.0078125f), (Quat4f)null, new Vector3f(0.5f, 0.5f, 1.0f), TRSRTransformation.quatFromYXZ(3.1415927f, 0.0f, 0.0f));
                    final TRSRBakedModel backModel = new TRSRBakedModel(guiModel, backTransform);
                    this.quads.addAll(backModel.func_188616_a(null, null, 0L));
                }
                else {
                    final TRSRTransformation frontTransform = new TRSRTransformation(new Vector3f(-0.0625f, 0.0f, 0.0f), (Quat4f)null, new Vector3f(0.5f, 0.5f, 0.078125f), (Quat4f)null);
                    final TRSRBakedModel frontModel = new TRSRBakedModel(guiModel, frontTransform);
                    this.quads.addAll(frontModel.func_188616_a(null, null, 0L));
                }
            }
            return new ContentModel((List)this.quads);
        }
        
        @Override
        public boolean hasBakedModel() {
            return true;
        }
    }
}
