// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.util;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.entity.Entity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Bootstrap;

public class BehaviorDispenseIronShulkerBox extends Bootstrap.BehaviorDispenseOptional
{
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final Block block = Block.func_149634_a(stack.func_77973_b());
        final World world = source.func_82618_k();
        final EnumFacing enumfacing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos blockpos = source.func_180699_d().func_177972_a(enumfacing);
        this.field_190911_b = world.func_190527_a(block, blockpos, false, EnumFacing.DOWN, (Entity)null);
        if (this.field_190911_b) {
            final EnumFacing enumfacing2 = world.func_175623_d(blockpos.func_177977_b()) ? enumfacing : EnumFacing.UP;
            final IBlockState iblockstate = block.func_176223_P().func_177226_a((IProperty)BlockIronShulkerBox.VARIANT_PROP, (Comparable)IronShulkerBoxType.VALUES[stack.func_77960_j()]);
            world.func_175656_a(blockpos, iblockstate);
            final TileEntity tileentity = world.func_175625_s(blockpos);
            final ItemStack itemstack = stack.func_77979_a(1);
            ((TileEntityIronShulkerBox)tileentity).setFacing(enumfacing2);
            if (itemstack.func_77942_o()) {
                ((TileEntityIronShulkerBox)tileentity).loadFromNbt(itemstack.func_77978_p().func_74775_l("BlockEntityTag"));
            }
            if (itemstack.func_82837_s()) {
                ((TileEntityIronShulkerBox)tileentity).func_190575_a(itemstack.func_82833_r());
            }
            world.func_175666_e(blockpos, iblockstate.func_177230_c());
        }
        return stack;
    }
}
