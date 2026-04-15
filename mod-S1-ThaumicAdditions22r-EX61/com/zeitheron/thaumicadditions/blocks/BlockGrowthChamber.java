// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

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
import com.zeitheron.hammercore.internal.blocks.base.IBlockHorizontal;
import com.zeitheron.thaumicadditions.tiles.TileGrowthChamber;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockGrowthChamber extends BlockDeviceHC<TileGrowthChamber> implements IBlockHorizontal
{
    public BlockGrowthChamber() {
        super(Material.field_151573_f, (Class)TileGrowthChamber.class, "growth_chamber");
        this.func_149711_c(3.0f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGui(playerIn, (TileSyncable)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileGrowthChamber.class));
        return true;
    }
}
