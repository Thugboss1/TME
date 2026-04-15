// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.zlib.blocks.FacingBlockActive;

public class InfoPanel extends FacingBlockActive
{
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_149750_m(final IBlockState state) {
        return state.func_177229_b((IProperty)InfoPanel.ACTIVE) ? 10 : 0;
    }
    
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityInfoPanel();
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = world.func_175625_s(pos);
        return !(te instanceof TileEntityInfoPanel) || (!world.field_72995_K && EnergyControl.altPressed.get(player) && ((TileEntityInfoPanel)te).getFacing() == facing && ((TileEntityInfoPanel)te).runTouchAction(player.func_184586_b(hand), pos, hitX, hitY, hitZ)) || super.func_180639_a(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return super.func_180642_a(world, pos, facing, hitZ, hitZ, hitZ, meta, placer).func_177226_a((IProperty)InfoPanel.ACTIVE, (Comparable)world.func_175640_z(pos));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityInfoPanel)) {
            return;
        }
        ((TileEntityInfoPanel)te).updateBlockState(state);
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        world.func_180501_a(pos, state.func_177231_a((IProperty)InfoPanel.ACTIVE), 2);
        final TileEntity be = world.func_175625_s(pos);
        if (be instanceof TileEntityInfoPanel) {
            ((TileEntityInfoPanel)be).updateExtenders(true);
        }
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        return te instanceof TileEntityFacing && side == ((TileEntityFacing)te).getFacing();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Override
    protected int getBlockGuiId() {
        return 4;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_190946_v(final IBlockState state) {
        return true;
    }
}
