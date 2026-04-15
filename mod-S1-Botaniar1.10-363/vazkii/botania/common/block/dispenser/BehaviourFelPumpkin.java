// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.dispenser;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviourFelPumpkin extends BehaviorDefaultDispenseItem
{
    private boolean field_179241_b;
    
    public BehaviourFelPumpkin() {
        this.field_179241_b = true;
    }
    
    @Nonnull
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final World world = source.func_82618_k();
        final EnumFacing facing = (EnumFacing)world.func_180495_p(source.func_180699_d()).func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final BlockPos blockpos = source.func_180699_d().func_177972_a(facing);
        final Block blockpumpkin = ModBlocks.felPumpkin;
        if (world.func_175623_d(blockpos) && world.func_180495_p(blockpos.func_177977_b()).func_177230_c() == Blocks.field_150411_aY && world.func_180495_p(blockpos.func_177979_c(2)).func_177230_c() == Blocks.field_150411_aY) {
            if (!world.field_72995_K) {
                world.func_180501_a(blockpos, blockpumpkin.func_176223_P(), 3);
            }
            stack.func_190918_g(1);
        }
        else {
            this.field_179241_b = false;
        }
        return stack;
    }
    
    protected void func_82485_a(final IBlockSource source) {
        if (this.field_179241_b) {
            source.func_82618_k().func_175718_b(1000, source.func_180699_d(), 0);
        }
        else {
            source.func_82618_k().func_175718_b(1001, source.func_180699_d(), 0);
        }
    }
}
