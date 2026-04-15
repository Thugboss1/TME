// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockStairs;

public class BlockStairsBase extends BlockStairs
{
    public BlockStairsBase(final IBlockState modelState) {
        super(modelState);
        this.field_149783_u = true;
        this.func_149647_a(modelState.func_177230_c().field_149772_a);
    }
}
