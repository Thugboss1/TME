// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public abstract class ProxyBuilderModel implements IBakedModel
{
    private static final List<BakedQuad> EMPTY;
    private static final List<Object> EMPTY_KEY;
    private IBakedModel parent;
    private IBakedModel proxy;
    private IBlockState stateCache;
    private TextureAtlasSprite iconParticle;
    
    public ProxyBuilderModel(final TextureAtlasSprite iconParticle) {
        this.iconParticle = iconParticle;
    }
    
    public ProxyBuilderModel(final IBakedModel parent) {
        this.parent = parent;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (this.proxy == null || this.stateCache != state) {
            this.setProxy(state);
        }
        if (this.proxy == null) {
            return ProxyBuilderModel.EMPTY;
        }
        return this.proxy.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        final IBakedModel model = this.getActiveModel();
        return model == null || model.func_177555_b();
    }
    
    public boolean func_177556_c() {
        final IBakedModel model = this.getActiveModel();
        return model != null && model.func_177556_c();
    }
    
    public boolean func_188618_c() {
        final IBakedModel model = this.getActiveModel();
        return model != null && model.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        final IBakedModel model = this.getActiveModel();
        return (model != null) ? model.func_177554_e() : this.iconParticle;
    }
    
    public ItemCameraTransforms func_177552_f() {
        final IBakedModel model = this.getActiveModel();
        return (model != null) ? model.func_177552_f() : ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        final IBakedModel model = this.getActiveModel();
        return (model != null) ? model.func_188617_f() : ItemOverrideList.field_188022_a;
    }
    
    public List<Object> getKey(final IBlockState state) {
        return ProxyBuilderModel.EMPTY_KEY;
    }
    
    protected abstract IBakedModel buildModel(final IBlockState p0, final IBakedModel p1);
    
    public final IBakedModel buildModel(final IBlockState state) {
        return this.buildModel(state, this.parent);
    }
    
    private void setProxy(final IBlockState state) {
        this.stateCache = state;
        if (state == null) {
            this.proxy = this.parent;
        }
        else {
            this.proxy = this.buildModel(state, this.parent);
        }
    }
    
    private IBakedModel getActiveModel() {
        return (this.proxy != null) ? this.proxy : this.parent;
    }
    
    static {
        EMPTY = new ArrayList<BakedQuad>(0);
        EMPTY_KEY = new ArrayList<Object>();
    }
}
