// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.util.BlockRenderLayer;
import com.google.common.collect.ImmutableMap;

public class PerspectiveAwareLayeredModel extends AbstractPerspectiveLayeredModel
{
    private final ImmutableMap<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap;
    private final ImmutableMap<BlockRenderLayer, List<BakedQuad>> layerGeneralQuads;
    
    public PerspectiveAwareLayeredModel(final Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap, final ModelProperties.PerspectiveProperties properties) {
        this(layerFaceQuadMap, (Map<BlockRenderLayer, List<BakedQuad>>)ImmutableMap.of(), properties, BlockRenderLayer.SOLID);
    }
    
    public PerspectiveAwareLayeredModel(final Map<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>> layerFaceQuadMap, final Map<BlockRenderLayer, List<BakedQuad>> layerGeneralQuads, final ModelProperties.PerspectiveProperties properties, final BlockRenderLayer generallayer) {
        super(properties, generallayer);
        this.layerFaceQuadMap = (ImmutableMap<BlockRenderLayer, Map<EnumFacing, List<BakedQuad>>>)ImmutableMap.copyOf((Map)layerFaceQuadMap);
        this.layerGeneralQuads = (ImmutableMap<BlockRenderLayer, List<BakedQuad>>)ImmutableMap.copyOf((Map)layerGeneralQuads);
    }
    
    @Override
    public List<BakedQuad> getLayerQuads(@Nullable final IBlockState state, @Nullable final EnumFacing side, final BlockRenderLayer layer, final long rand) {
        if (side == null) {
            if (this.layerGeneralQuads.containsKey((Object)layer)) {
                return (List)this.layerGeneralQuads.get((Object)layer);
            }
        }
        else if (this.layerFaceQuadMap.containsKey((Object)layer)) {
            final Map<EnumFacing, List<BakedQuad>> faceQuadMap = (Map<EnumFacing, List<BakedQuad>>)this.layerFaceQuadMap.get((Object)layer);
            if (faceQuadMap.containsKey(side)) {
                return faceQuadMap.get(side);
            }
        }
        return Collections.emptyList();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
