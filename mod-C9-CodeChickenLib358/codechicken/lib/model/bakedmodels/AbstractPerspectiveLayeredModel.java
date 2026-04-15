// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import java.util.Collection;
import java.util.LinkedList;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;

public abstract class AbstractPerspectiveLayeredModel extends AbstractBakedPropertiesModel
{
    protected BlockRenderLayer generalLayer;
    
    public AbstractPerspectiveLayeredModel(final ModelProperties properties) {
        this(properties, BlockRenderLayer.SOLID);
    }
    
    public AbstractPerspectiveLayeredModel(final ModelProperties properties, final BlockRenderLayer generalLayer) {
        super(properties);
        this.generalLayer = generalLayer;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        if (layer == null) {
            layer = this.generalLayer;
        }
        return this.getLayerQuads(state, side, layer, rand);
    }
    
    @Override
    protected List<BakedQuad> getAllQuads(final IBlockState state) {
        final List<BakedQuad> allQuads = new LinkedList<BakedQuad>();
        for (final BlockRenderLayer layer : BlockRenderLayer.values()) {
            allQuads.addAll(this.getLayerQuads(state, null, layer, 0L));
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                allQuads.addAll(this.getLayerQuads(state, face, layer, 0L));
            }
        }
        return allQuads;
    }
    
    public abstract List<BakedQuad> getLayerQuads(@Nullable final IBlockState p0, @Nullable final EnumFacing p1, final BlockRenderLayer p2, final long p3);
}
