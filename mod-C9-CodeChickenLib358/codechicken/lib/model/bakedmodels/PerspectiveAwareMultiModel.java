// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Iterator;
import java.util.Collection;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class PerspectiveAwareMultiModel extends AbstractBakedPropertiesModel
{
    private final IBakedModel baseModel;
    private final List<IBakedModel> subModels;
    
    public PerspectiveAwareMultiModel(final IBakedModel baseModel, final List<IBakedModel> subModels, final ModelProperties.PerspectiveProperties properties) {
        super(properties);
        this.baseModel = baseModel;
        this.subModels = subModels;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        if (this.baseModel != null) {
            quads.addAll(this.baseModel.func_188616_a(state, side, rand));
        }
        for (final IBakedModel subModel : this.subModels) {
            quads.addAll(subModel.func_188616_a(state, side, rand));
        }
        return quads;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
