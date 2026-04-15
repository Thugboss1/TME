// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IFlowerGrowthHelper;
import forestry.api.genetics.IFlowerGrowthRule;

public class GrowthRuleSnow implements IFlowerGrowthRule
{
    @Deprecated
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos) {
        return this.isValidSpot(world, pos) && helper.plantRandomFlower(flowerType, world, pos);
    }
    
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        return this.isValidSpot(world, pos) && helper.plantRandomFlower(flowerType, world, pos, potentialFlowers);
    }
    
    private boolean isValidSpot(final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos) || world.func_180495_p(pos).func_177230_c() != Blocks.field_150433_aE) {
            return false;
        }
        final Block ground = world.func_180495_p(new BlockPos(pos.func_177958_n(), pos.func_177956_o() - 1, pos.func_177952_p())).func_177230_c();
        return ground == Blocks.field_150346_d || ground == Blocks.field_150349_c;
    }
}
