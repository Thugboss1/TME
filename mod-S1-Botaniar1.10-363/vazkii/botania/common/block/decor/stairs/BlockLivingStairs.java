// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.stairs;

import net.minecraft.block.state.IBlockState;

public class BlockLivingStairs extends BlockModStairs
{
    public BlockLivingStairs(final IBlockState state) {
        super(state, state.func_177230_c().func_149739_a().replaceAll("tile.", "") + state.func_177230_c().func_176201_c(state) + "Stairs");
    }
}
