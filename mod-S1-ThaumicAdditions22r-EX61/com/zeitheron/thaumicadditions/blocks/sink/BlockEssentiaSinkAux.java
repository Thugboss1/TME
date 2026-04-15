// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks.sink;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.api.INoItemBlock;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;
import net.minecraft.block.Block;

public class BlockEssentiaSinkAux extends Block implements INoBlockstate, INoItemBlock
{
    public BlockEssentiaSinkAux() {
        super(Material.field_151576_e);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() != BlocksTAR.ESSENTIA_SINK) {
            worldIn.func_175655_b(pos, false);
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return (state = worldIn.func_180495_p(pos.func_177977_b())).func_177230_c().func_180639_a(worldIn, pos.func_177977_b(), state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
}
