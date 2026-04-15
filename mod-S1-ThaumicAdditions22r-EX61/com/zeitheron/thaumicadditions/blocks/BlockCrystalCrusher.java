// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import com.zeitheron.thaumicadditions.tiles.TileCrystalCrusher;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockCrystalCrusher extends BlockDeviceHC<TileCrystalCrusher>
{
    AxisAlignedBB aabb;
    
    public BlockCrystalCrusher() {
        super(Material.field_151573_f, (Class)TileCrystalCrusher.class, "crystal_crusher");
        this.aabb = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.5, 0.9375);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGui(playerIn, (TileSyncable)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSyncable.class));
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return this.aabb;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess p_193383_1_, final IBlockState p_193383_2_, final BlockPos p_193383_3_, final EnumFacing p_193383_4_) {
        return BlockFaceShape.UNDEFINED;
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
}
