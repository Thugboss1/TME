// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IFlowerGrowthHelper;
import java.util.Arrays;
import net.minecraft.block.Block;
import java.util.List;
import forestry.api.genetics.IFlowerGrowthRule;

public class GrowthRuleFertilize implements IFlowerGrowthRule
{
    private final List<Block> allowedItems;
    
    public GrowthRuleFertilize(final Block... allowedItems) {
        this.allowedItems = Arrays.asList(allowedItems);
    }
    
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos) {
        return this.growFlower(world, pos);
    }
    
    @Override
    public boolean growFlower(final IFlowerGrowthHelper helper, final String flowerType, final World world, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        return this.growFlower(world, pos);
    }
    
    private boolean growFlower(final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block ground = state.func_177230_c();
        for (final Block b : this.allowedItems) {
            if (b == ground) {
                int groundMeta = ground.func_176201_c(state);
                if (groundMeta > 6) {
                    return false;
                }
                if (groundMeta < 6) {
                    groundMeta += world.field_73012_v.nextInt(2) + 1;
                }
                else {
                    groundMeta = 7;
                }
                return world.func_180501_a(pos, ground.func_176203_a(groundMeta), 2);
            }
        }
        return false;
    }
}
