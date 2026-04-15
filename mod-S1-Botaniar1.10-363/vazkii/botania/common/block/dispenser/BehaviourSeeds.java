// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.block.Block;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourSeeds extends BehaviorDefaultDispenseItem
{
    Block block;
    
    public BehaviourSeeds(final Block block) {
        this.block = block;
    }
    
    @Nonnull
    public ItemStack func_82487_b(final IBlockSource par1IBlockSource, final ItemStack par2ItemStack) {
        final EnumFacing facing = (EnumFacing)par1IBlockSource.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos pos = par1IBlockSource.func_180699_d().func_177972_a(facing);
        final World world = par1IBlockSource.func_82618_k();
        if (world.func_175623_d(pos) && this.block.func_176196_c(world, pos)) {
            world.func_175656_a(pos, this.block.func_176223_P());
            par2ItemStack.func_190918_g(1);
            return par2ItemStack;
        }
        return super.func_82487_b(par1IBlockSource, par2ItemStack);
    }
}
