// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.block.state;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.function.Function;

public interface IBlockModelMapper
{
    default IBlockModelMapper toModel(final Function<IBlockState, String> mapper) {
        return new ToModel(mapper);
    }
    
    default IBlockModelMapper toVariant(final String model, final Function<IBlockState, String> mapper) {
        return new ToVariant(model, mapper);
    }
    
    String getModel(final IBlockState p0);
    
    @Nullable
    String getVariant(final IBlockState p0);
    
    public static class ToModel implements IBlockModelMapper
    {
        private final Function<IBlockState, String> mapper;
        
        ToModel(final Function<IBlockState, String> mapper) {
            this.mapper = mapper;
        }
        
        @Override
        public String getModel(final IBlockState state) {
            return this.mapper.apply(state);
        }
        
        @Nullable
        @Override
        public String getVariant(final IBlockState state) {
            return "normal";
        }
    }
    
    public static class ToVariant implements IBlockModelMapper
    {
        private final String model;
        private final Function<IBlockState, String> mapper;
        
        ToVariant(final String model, final Function<IBlockState, String> mapper) {
            this.model = model;
            this.mapper = mapper;
        }
        
        @Override
        public String getModel(final IBlockState state) {
            return this.model;
        }
        
        @Nullable
        @Override
        public String getVariant(final IBlockState state) {
            return this.mapper.apply(state);
        }
    }
}
