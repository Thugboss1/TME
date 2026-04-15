// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourCocoaBeans extends BehaviorDefaultDispenseItem
{
    IBehaviorDispenseItem vanillaBehaviour;
    
    public BehaviourCocoaBeans(final IBehaviorDispenseItem vanilla) {
        this.vanillaBehaviour = vanilla;
    }
    
    @Nonnull
    public ItemStack func_82487_b(final IBlockSource par1IBlockSource, final ItemStack par2ItemStack) {
        if (par2ItemStack.func_77952_i() == EnumDyeColor.BROWN.func_176767_b()) {
            final Block block = Blocks.field_150375_by;
            final EnumFacing facing = (EnumFacing)par1IBlockSource.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            final BlockPos pos = par1IBlockSource.func_180699_d().func_177972_a(facing);
            final World world = par1IBlockSource.func_82618_k();
            final BlockPos logPos = pos.func_177972_a(facing);
            final IBlockState logState = world.func_180495_p(logPos);
            if (logState.func_177230_c() == Blocks.field_150364_r && logState.func_177229_b((IProperty)BlockOldLog.field_176301_b) == BlockPlanks.EnumType.JUNGLE && world.func_175623_d(pos) && block.func_176196_c(world, pos)) {
                world.func_175656_a(pos, block.func_176223_P().func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)facing));
                par2ItemStack.func_190918_g(1);
                return par2ItemStack;
            }
        }
        return this.vanillaBehaviour.func_82482_a(par1IBlockSource, par2ItemStack);
    }
}
