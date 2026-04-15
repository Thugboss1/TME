// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.zlib.blocks.FacingHorizontal;
import com.zuxelus.zlib.blocks.FacingBlock;
import com.zuxelus.zlib.tileentities.TileEntityFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.Item;

public class ItemPanelToolkit extends Item
{
    public ItemPanelToolkit() {
        this.func_77625_d(1);
        this.func_77656_e(0);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        tooltip.add(I18n.func_135052_a("item.panel_toolkit.info", new Object[0]));
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityFacing)) {
            return EnumActionResult.PASS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block instanceof FacingBlock) {
            final EnumFacing facing = ((FacingBlock)block).getFacing(world, pos);
            if (facing == side) {
                block.func_176226_b(world, pos, state, 0);
                world.func_175698_g(pos);
            }
            else {
                ((FacingBlock)block).setFacing(world, pos, side, player);
            }
            return EnumActionResult.SUCCESS;
        }
        if (block instanceof FacingHorizontal) {
            final EnumFacing facing = ((FacingHorizontal)block).getFacing(world, pos);
            if (facing == side) {
                block.func_176226_b(world, pos, state, 0);
                world.func_175698_g(pos);
            }
            else {
                ((FacingHorizontal)block).setFacing(world, pos, side, player);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
