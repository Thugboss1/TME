// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import ic2.core.util.StackUtil;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.item.ItemStack;
import ic2.core.block.wiring.TileEntityElectricMFSU;
import ic2.core.block.BlockTileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.Item;

public class ItemAFSUUpgradeKit extends Item
{
    public ItemAFSUUpgradeKit() {
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (!(block instanceof BlockTileEntity)) {
            return EnumActionResult.PASS;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityElectricMFSU)) {
            return EnumActionResult.PASS;
        }
        final TileEntityElectricMFSU mfsu = (TileEntityElectricMFSU)te;
        final int eustored = mfsu.getStored();
        final int facing = mfsu.getFacing().func_176745_a();
        final byte mode = mfsu.redstoneMode;
        final ItemStack[] items = new ItemStack[mfsu.func_70302_i_()];
        for (int i = 0; i < items.length; ++i) {
            items[i] = mfsu.func_70301_a(i);
        }
        world.func_175713_t(pos);
        final IBlockState state = ModItems.blockAfsu.func_176203_a(facing);
        world.func_175656_a(pos, state);
        final TileEntityAFSU afsu = new TileEntityAFSU();
        afsu.addEnergy(eustored);
        afsu.setFacing(facing);
        afsu.setRedstoneMode(mode);
        for (int j = 0; j < items.length; ++j) {
            afsu.func_70299_a(j, items[j]);
        }
        world.func_175690_a(pos, (TileEntity)afsu);
        afsu.func_70296_d();
        StackUtil.consumeOrError(player, hand, 1);
        return EnumActionResult.SUCCESS;
    }
}
