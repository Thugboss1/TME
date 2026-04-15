// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import net.minecraftforge.common.model.IModelState;
import com.google.common.cache.LoadingCache;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class IEConnectionModel implements IBakedModel
{
    private final LoadingCache<IModelState, IEConnectionModel> cache;
    IBakedModel baseModel;
    IModelState modelState;
    
    public IEConnectionModel(final IBakedModel baseModel, final IModelState state) {
        this.cache = (LoadingCache<IModelState, IEConnectionModel>)CacheBuilder.newBuilder().maximumSize(20L).build((CacheLoader)new CacheLoader<IModelState, IEConnectionModel>() {
            public IEConnectionModel load(final IModelState state) {
                return new IEConnectionModel(IEConnectionModel.this.baseModel, state);
            }
        });
        this.baseModel = baseModel;
        this.modelState = state;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)this.baseModel.handlePerspective(cameraTransformType);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return this.baseModel.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.baseModel.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.baseModel.func_188617_f();
    }
}
