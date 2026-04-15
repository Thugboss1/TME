// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.BlockRenderLayer;
import com.google.common.collect.ImmutableMap;

public class PerspectiveAwareLayeredModelWrapper extends AbstractPerspectiveLayeredModel
{
    private final ImmutableMap<BlockRenderLayer, IBakedModel> layerModelMap;
    
    public PerspectiveAwareLayeredModelWrapper(final Map<BlockRenderLayer, IBakedModel> layerModelMap, final ModelProperties.PerspectiveProperties properties) {
        super(properties);
        this.layerModelMap = (ImmutableMap<BlockRenderLayer, IBakedModel>)ImmutableMap.copyOf((Map)layerModelMap);
    }
    
    @Override
    public List<BakedQuad> getLayerQuads(@Nullable final IBlockState state, @Nullable final EnumFacing side, final BlockRenderLayer layer, final long rand) {
        if (this.layerModelMap.containsKey((Object)layer)) {
            return ((IBakedModel)this.layerModelMap.get((Object)layer)).func_188616_a(state, side, rand);
        }
        return Collections.emptyList();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
