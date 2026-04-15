// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityThermalMonitor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityRemoteThermalMonitor;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class RemoteThermalMonitor extends FacingHorizontalEC
{
    public TileEntityFacing createTileEntity(final int meta) {
        return new TileEntityRemoteThermalMonitor();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = blockAccess.func_175625_s(pos);
        if (!(te instanceof TileEntityThermalMonitor)) {
            return 0;
        }
        return ((TileEntityThermalMonitor)te).getPowered() ? 15 : 0;
    }
    
    @Override
    protected int getBlockGuiId() {
        return 3;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_190946_v(final IBlockState state) {
        return true;
    }
}
