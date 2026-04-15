// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.multilayer;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.util.BlockRenderLayer;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedMultiLayerModel implements IBakedModel
{
    private final Map<BlockRenderLayer, List<IBakedModel>> models;
    private final IBakedModel model;
    
    public BakedMultiLayerModel(final Map<BlockRenderLayer, List<IBakedModel>> models) {
        this.models = models;
        final BlockRenderLayer[] array;
        final BlockRenderLayer[] preferences = array = new BlockRenderLayer[] { BlockRenderLayer.SOLID, BlockRenderLayer.CUTOUT, BlockRenderLayer.CUTOUT_MIPPED, BlockRenderLayer.TRANSLUCENT };
        final int length = array.length;
        int i = 0;
        while (i < length) {
            final BlockRenderLayer layer = array[i];
            if (models.containsKey(layer)) {
                final List<IBakedModel> solidModels = models.get(layer);
                assert !solidModels.isEmpty();
                this.model = solidModels.get(0);
                return;
            }
            else {
                ++i;
            }
        }
        throw new IllegalArgumentException("Can't create multi layer model without any submodels");
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final BlockRenderLayer current = MinecraftForgeClient.getRenderLayer();
        if (current == null) {
            final ImmutableList.Builder<BakedQuad> ret = (ImmutableList.Builder<BakedQuad>)new ImmutableList.Builder();
            for (final List<IBakedModel> forLayer : this.models.values()) {
                for (final IBakedModel model : forLayer) {
                    ret.addAll((Iterable)model.func_188616_a(state, side, rand));
                }
            }
            return (List<BakedQuad>)ret.build();
        }
        if (this.models.containsKey(current)) {
            final ImmutableList.Builder<BakedQuad> ret = (ImmutableList.Builder<BakedQuad>)new ImmutableList.Builder();
            for (final IBakedModel model2 : this.models.get(current)) {
                ret.addAll((Iterable)model2.func_188616_a(state, side, rand));
            }
            return (List<BakedQuad>)ret.build();
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    public boolean func_177555_b() {
        return this.model.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.model.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.model.func_188618_c();
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.model.func_177554_e();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.model.func_188617_f();
    }
}
