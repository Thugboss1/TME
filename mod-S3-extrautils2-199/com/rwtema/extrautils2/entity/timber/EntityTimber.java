// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity.timber;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;

public class EntityTimber
{
    HashMap<BlockPos, FallingBlock> treeTrunk;
    
    public EntityTimber() {
        this.treeTrunk = new HashMap<BlockPos, FallingBlock>();
    }
    
    public static class FallingBlock
    {
        @Nonnull
        final IBlockState state;
        @Nullable
        final NBTTagCompound tile_tag;
        @Nullable
        final NBTTagCompound desc_tag;
        @Nullable
        final AxisAlignedBB bounds;
        @Nullable
        List<ItemStack> drops;
        int fragility;
        
        public FallingBlock(@Nonnull final IBlockState state, final NBTTagCompound tile_tag, final NBTTagCompound desc_tag, final AxisAlignedBB bounds) {
            this.state = state;
            this.tile_tag = tile_tag;
            this.desc_tag = desc_tag;
            this.bounds = bounds;
        }
    }
}
