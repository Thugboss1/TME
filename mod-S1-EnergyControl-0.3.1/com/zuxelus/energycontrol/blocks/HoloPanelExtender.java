// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraft.util.EnumBlockRenderType;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityHoloPanelExtender;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class HoloPanelExtender extends HoloPanel
{
    @Override
    protected TileEntityFacing createTileEntity(final int meta) {
        return new TileEntityHoloPanelExtender();
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityHoloPanelExtender)) {
            return true;
        }
        final TileEntityInfoPanel panel = ((TileEntityHoloPanelExtender)te).getCore();
        if (panel != null) {
            player.openGui((Object)EnergyControl.instance, 18, world, panel.func_174877_v().func_177958_n(), panel.func_174877_v().func_177956_o(), panel.func_174877_v().func_177952_p());
        }
        return true;
    }
    
    @Override
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
