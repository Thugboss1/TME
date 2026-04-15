// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.model;

import javax.annotation.Nonnull;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;

public class BakedCompositeModel extends BakedWrapper
{
    protected final ImmutableMap<Optional<EnumFacing>, ImmutableList<BakedQuad>> parts;
    
    public BakedCompositeModel(final IBakedModel parent, final ImmutableMap<Optional<EnumFacing>, ImmutableList<BakedQuad>> parts) {
        super(parent);
        this.parts = parts;
    }
    
    @Nonnull
    @Override
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return (List)this.parts.get((Object)Optional.fromNullable((Object)side));
    }
    
    public static class Builder
    {
        ImmutableList.Builder<BakedQuad>[] builders;
        IBakedModel parent;
        
        public Builder() {
            this.builders = (ImmutableList.Builder<BakedQuad>[])new ImmutableList.Builder[7];
            for (int i = 0; i < 7; ++i) {
                this.builders[i] = (ImmutableList.Builder<BakedQuad>)ImmutableList.builder();
            }
        }
        
        public void add(final IBakedModel model, final IBlockState state, final long rand) {
            this.add(model, state, null, rand);
            for (final EnumFacing side : EnumFacing.values()) {
                this.add(model, state, side, rand);
            }
        }
        
        public void add(final IBakedModel model, final IBlockState state, final EnumFacing side, final long rand) {
            int index;
            if (side == null) {
                index = 6;
            }
            else {
                index = side.func_176745_a();
            }
            this.builders[index].addAll((Iterable)model.func_188616_a(state, side, rand));
        }
        
        public BakedCompositeModel build(final IBakedModel parent) {
            final ImmutableMap.Builder<Optional<EnumFacing>, ImmutableList<BakedQuad>> map = (ImmutableMap.Builder<Optional<EnumFacing>, ImmutableList<BakedQuad>>)ImmutableMap.builder();
            map.put((Object)Optional.absent(), (Object)this.builders[6].build());
            for (final EnumFacing side : EnumFacing.values()) {
                map.put((Object)Optional.of((Object)side), (Object)this.builders[side.func_176745_a()].build());
            }
            return new BakedCompositeModel(parent, (ImmutableMap<Optional<EnumFacing>, ImmutableList<BakedQuad>>)map.build());
        }
    }
}
