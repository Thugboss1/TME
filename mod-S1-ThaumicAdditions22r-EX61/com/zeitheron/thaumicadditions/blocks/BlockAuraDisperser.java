// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.block.state.BlockFaceShape;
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
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.base.IBlockOrientable;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockAuraDisperser extends BlockDeviceHC<TileAuraDisperser> implements IBlockOrientable
{
    public BlockAuraDisperser() {
        super(Material.field_151573_f, (Class)TileAuraDisperser.class, "aura_disperser");
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGui(playerIn, (TileSyncable)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSyncable.class));
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess p_193383_1_, final IBlockState p_193383_2_, final BlockPos p_193383_3_, final EnumFacing p_193383_4_) {
        return BlockFaceShape.UNDEFINED;
    }
}
