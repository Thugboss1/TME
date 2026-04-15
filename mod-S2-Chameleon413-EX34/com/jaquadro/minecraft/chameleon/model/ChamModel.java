// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import net.minecraft.client.renderer.texture.TextureMap;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.BufferBuilder;
import com.jaquadro.minecraft.chameleon.render.ChamRenderManager;
import java.lang.reflect.Array;
import java.util.ArrayList;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;

public abstract class ChamModel extends BlockModel
{
    private static final List<BakedQuad> EMPTY;
    private IBlockState state;
    private List<BakedQuad>[] solidCache;
    private List<BakedQuad>[] cutoutCache;
    private List<BakedQuad>[] mippedCache;
    private List<BakedQuad>[] transCache;
    
    public ChamModel(final IBlockState state, final boolean mergeLayers, final Object... args) {
        this.state = state;
        if (state == null) {
            return;
        }
        if (!mergeLayers) {
            final Block block = state.func_177230_c();
            if (block.canRenderInLayer(state, BlockRenderLayer.SOLID)) {
                this.solidCache = (List[])Array.newInstance(ArrayList.class, 7);
            }
            if (block.canRenderInLayer(state, BlockRenderLayer.CUTOUT)) {
                this.cutoutCache = (List[])Array.newInstance(ArrayList.class, 7);
            }
            if (block.canRenderInLayer(state, BlockRenderLayer.CUTOUT_MIPPED)) {
                this.mippedCache = (List[])Array.newInstance(ArrayList.class, 7);
            }
            if (block.canRenderInLayer(state, BlockRenderLayer.TRANSLUCENT)) {
                this.transCache = (List[])Array.newInstance(ArrayList.class, 7);
            }
        }
        else {
            this.solidCache = (List[])Array.newInstance(ArrayList.class, 7);
        }
        for (int i = 0; i < 7; ++i) {
            if (this.solidCache != null) {
                this.solidCache[i] = ChamModel.EMPTY;
            }
            if (this.cutoutCache != null) {
                this.cutoutCache[i] = ChamModel.EMPTY;
            }
            if (this.mippedCache != null) {
                this.mippedCache[i] = ChamModel.EMPTY;
            }
            if (this.transCache != null) {
                this.transCache[i] = ChamModel.EMPTY;
            }
        }
        final ChamRender renderer = ChamRenderManager.instance.getRenderer(null);
        this.renderStart(renderer, state, args);
        if (!mergeLayers) {
            if (this.solidCache != null) {
                renderer.startBaking(this.getFormat());
                this.renderSolidLayer(renderer, state, args);
                renderer.stopBaking();
                this.updateCache(this.solidCache, renderer);
            }
            if (this.cutoutCache != null) {
                renderer.startBaking(this.getFormat());
                this.renderCutoutLayer(renderer, state, args);
                renderer.stopBaking();
                this.updateCache(this.cutoutCache, renderer);
            }
            if (this.mippedCache != null) {
                renderer.startBaking(this.getFormat());
                this.renderMippedLayer(renderer, state, args);
                renderer.stopBaking();
                this.updateCache(this.mippedCache, renderer);
            }
            if (this.transCache != null) {
                renderer.startBaking(this.getFormat());
                this.renderTransLayer(renderer, state, args);
                renderer.stopBaking();
                this.updateCache(this.transCache, renderer);
            }
        }
        else {
            renderer.startBaking(this.getFormat());
            this.renderSolidLayer(renderer, state, args);
            this.renderCutoutLayer(renderer, state, args);
            this.renderMippedLayer(renderer, state, args);
            this.renderTransLayer(renderer, state, args);
            renderer.stopBaking();
            this.updateCache(this.solidCache, renderer);
        }
        this.renderEnd(renderer, state, args);
        ChamRenderManager.instance.releaseRenderer(renderer);
    }
    
    public IBlockState getState() {
        return this.state;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing facing, final long rand) {
        final int index = (facing != null) ? facing.func_176745_a() : 6;
        final BlockRenderLayer renderLayer = MinecraftForgeClient.getRenderLayer();
        if (renderLayer == null) {
            return (this.solidCache != null) ? this.solidCache[index] : ChamModel.EMPTY;
        }
        switch (renderLayer) {
            case SOLID: {
                return (this.solidCache != null) ? this.solidCache[index] : ChamModel.EMPTY;
            }
            case CUTOUT: {
                return (this.cutoutCache != null) ? this.cutoutCache[index] : ChamModel.EMPTY;
            }
            case CUTOUT_MIPPED: {
                return (this.mippedCache != null) ? this.mippedCache[index] : ChamModel.EMPTY;
            }
            case TRANSLUCENT: {
                return (this.transCache != null) ? this.transCache[index] : ChamModel.EMPTY;
            }
            default: {
                return ChamModel.EMPTY;
            }
        }
    }
    
    protected void renderStart(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    protected void renderEnd(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    protected void renderSolidLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    protected void renderCutoutLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    protected void renderMippedLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    protected void renderTransLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
    }
    
    private void updateCache(final List<BakedQuad>[] cache, final ChamRender renderer) {
        cache[6] = renderer.takeBakedQuads(null);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            cache[facing.func_176745_a()] = renderer.takeBakedQuads(facing);
        }
    }
    
    static {
        EMPTY = new ArrayList<BakedQuad>(0);
    }
    
    public static class NullModel extends ChamModel
    {
        public NullModel() {
            super(null, true, new Object[0]);
        }
        
        public TextureAtlasSprite func_177554_e() {
            return Chameleon.instance.iconRegistry.getIcon(TextureMap.field_174945_f);
        }
    }
}
