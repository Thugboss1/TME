// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import javax.annotation.Nullable;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import com.google.common.cache.LoadingCache;
import net.minecraft.util.math.BlockPos;

public class BlockAccessSingle extends BlockAccessEmpty
{
    public static final BlockPos CENTER;
    public static final LoadingCache<IBlockState, BlockAccessSingle> cache;
    IBlockState state;
    
    public BlockAccessSingle(final IBlockState state) {
        this.state = state;
    }
    
    @Nonnull
    @Override
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        if (pos.equals((Object)BlockAccessSingle.CENTER)) {
            return this.state;
        }
        return super.func_180495_p(pos);
    }
    
    static {
        CENTER = new BlockPos(0, 128, 0);
        cache = CacheBuilder.newBuilder().maximumSize(60L).build((CacheLoader)new CacheLoader<IBlockState, BlockAccessSingle>() {
            public BlockAccessSingle load(@Nullable final IBlockState key) throws Exception {
                return new BlockAccessSingle(key);
            }
        });
    }
}
