// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.blockaccess;

import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;

public class BlockAccessMimic extends BlockAccessDelegate
{
    public IBlockState state;
    public BlockPos myPos;
    
    public BlockAccessMimic() {
    }
    
    public BlockAccessMimic(@Nullable final IBlockAccess base, final BlockPos myPos, final IBlockState state) {
        super(base);
        this.state = state;
        this.myPos = myPos;
    }
    
    @Nonnull
    @Override
    public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
        if (this.state != null && pos.equals((Object)this.myPos)) {
            return this.state;
        }
        return super.func_180495_p(pos);
    }
    
    @Override
    public boolean func_175623_d(@Nonnull final BlockPos pos) {
        if (this.state != null && pos.equals((Object)this.myPos)) {
            return this.state.func_177230_c() == Blocks.field_150350_a;
        }
        return super.func_175623_d(pos);
    }
}
