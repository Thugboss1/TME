// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.plants;

import net.minecraft.block.Block;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import com.verdantartifice.thaumicwonders.common.items.ItemsTW;
import net.minecraft.item.Item;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.block.state.IBlockState;

public class BlockShimmerleafCrop extends AbstractBlockMysticCrop
{
    public BlockShimmerleafCrop() {
        super("shimmerleaf_crop");
    }
    
    @Override
    protected IBlockState getMatureBlockState() {
        return BlocksTC.shimmerleaf.func_176223_P();
    }
    
    protected Item func_149866_i() {
        return ItemsTW.SHIMMERLEAF_SEED;
    }
    
    protected boolean func_185514_i(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150349_c || state.func_177230_c() == Blocks.field_150346_d;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Plains;
    }
    
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }
}
