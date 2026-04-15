// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraft.block.state.IBlockState;
import com.google.common.cache.LoadingCache;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CachedBuilderModel implements IBakedModel
{
    LoadingCache<KeyedBlockState, IBakedModel> modelCache;
    private IBlockState baseState;
    private ProxyBuilderModel model;
    
    public CachedBuilderModel(final ProxyBuilderModel model) {
        this(model, null);
    }
    
    public CachedBuilderModel(final ProxyBuilderModel model, final IBlockState baseState) {
        this.model = model;
        this.baseState = baseState;
        this.modelCache = (LoadingCache<KeyedBlockState, IBakedModel>)CacheBuilder.newBuilder().build((CacheLoader)new CacheLoader<KeyedBlockState, IBakedModel>() {
            public IBakedModel load(final KeyedBlockState key) throws Exception {
                return model.buildModel(key.getState());
            }
        });
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.getModel(state).func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.getModel().func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.getModel().func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.getModel().func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.getModel().func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.getModel().func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.getModel().func_188617_f();
    }
    
    private IBakedModel getModel() {
        return this.getModel(this.baseState);
    }
    
    private IBakedModel getModel(final IBlockState state) {
        try {
            if (state == null) {
                return (IBakedModel)this.model;
            }
            return (IBakedModel)this.modelCache.get((Object)new KeyedBlockState(state, this.model.getKey(state)));
        }
        catch (final Exception e) {
            return (IBakedModel)this.model;
        }
    }
}
