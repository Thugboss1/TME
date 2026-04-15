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

public class BlockCinderpearlCrop extends AbstractBlockMysticCrop
{
    public BlockCinderpearlCrop() {
        super("cinderpearl_crop");
    }
    
    @Override
    protected IBlockState getMatureBlockState() {
        return BlocksTC.cinderpearl.func_176223_P();
    }
    
    protected Item func_149866_i() {
        return ItemsTW.CINDERPEARL_SEED;
    }
    
    protected boolean func_185514_i(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150354_m || state.func_177230_c() == Blocks.field_150346_d || state.func_177230_c() == Blocks.field_150406_ce || state.func_177230_c() == Blocks.field_150405_ch;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Desert;
    }
    
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }
}
