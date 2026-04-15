// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import java.util.ArrayList;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.BlockRenderLayer;
import java.util.Set;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;

public class PassLimitedModel extends ProxyBuilderModel
{
    private static final List<BakedQuad> EMPTY;
    private Set<BlockRenderLayer> renderLayers;
    
    public PassLimitedModel(final IBakedModel parent, final BlockRenderLayer renderLayer) {
        super(parent);
        (this.renderLayers = new HashSet<BlockRenderLayer>()).add(renderLayer);
    }
    
    public PassLimitedModel(final IBakedModel parent, final Set<BlockRenderLayer> renderLayers) {
        super(parent);
        this.renderLayers = new HashSet<BlockRenderLayer>(renderLayers);
    }
    
    @Override
    protected IBakedModel buildModel(final IBlockState state, final IBakedModel parent) {
        return parent;
    }
    
    @Override
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        final BlockRenderLayer renderLayer = MinecraftForgeClient.getRenderLayer();
        if (this.renderLayers.contains(renderLayer)) {
            return super.func_188616_a(state, side, rand);
        }
        return PassLimitedModel.EMPTY;
    }
    
    static {
        EMPTY = new ArrayList<BakedQuad>(0);
    }
}
