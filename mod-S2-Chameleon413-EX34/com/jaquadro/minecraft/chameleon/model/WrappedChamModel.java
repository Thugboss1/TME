// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class WrappedChamModel extends ChamModel
{
    protected IBakedModel model;
    
    public WrappedChamModel(final IBakedModel model, final IBlockState state, final boolean mergeLayers, final Object... args) {
        super(state, mergeLayers, args);
        this.model = model;
    }
    
    @Override
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing facing, final long rand) {
        final List<BakedQuad> inner = super.func_188616_a(state, facing, rand);
        if (inner == null || inner.size() == 0) {
            return this.model.func_188616_a(state, facing, rand);
        }
        final List<BakedQuad> combined = new ArrayList<BakedQuad>();
        combined.addAll(this.model.func_188616_a(state, facing, rand));
        combined.addAll(inner);
        return combined;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.model.func_177554_e();
    }
    
    @Override
    public boolean func_177555_b() {
        return this.model.func_177555_b();
    }
    
    @Override
    public boolean func_177556_c() {
        return this.model.func_177556_c();
    }
    
    @Override
    public boolean func_188618_c() {
        return false;
    }
    
    @Override
    public ItemCameraTransforms func_177552_f() {
        return this.model.func_177552_f();
    }
}
