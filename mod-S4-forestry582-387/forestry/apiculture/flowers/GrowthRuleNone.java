// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IFlowerGrowthHelper;
import forestry.api.genetics.IFlowerGrowthRule;

public class GrowthRuleNone implements IFlowerGrowthRule
{
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        return true;
    }
}
