// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumBlockRenderType;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanelExtender;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import com.zuxelus.zlib.blocks.FacingBlockActive;

public class InfoPanelExtender extends FacingBlockActive
{
    @Override
    protected TileEntityFacing createTileEntity() {
        return new TileEntityInfoPanelExtender();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_149750_m(final IBlockState state) {
        return state.func_177229_b((IProperty)InfoPanelExtender.ACTIVE) ? 10 : 0;
    }
    
    @Override
    protected int getBlockGuiId() {
        return 4;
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
        if (!(te instanceof TileEntityInfoPanelExtender)) {
            return true;
        }
        final TileEntityInfoPanel panel = ((TileEntityInfoPanelExtender)te).getCore();
        if (EnergyControl.altPressed.get(player) && panel.getFacing() == facing && panel.runTouchAction(player.func_184586_b(hand), pos, hitX, hitY, hitZ)) {
            return true;
        }
        if (panel != null) {
            player.openGui((Object)EnergyControl.instance, 4, world, panel.func_174877_v().func_177958_n(), panel.func_174877_v().func_177956_o(), panel.func_174877_v().func_177952_p());
        }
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
