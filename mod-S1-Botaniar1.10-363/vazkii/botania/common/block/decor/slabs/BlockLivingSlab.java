// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs;

import net.minecraft.block.state.IBlockState;

public abstract class BlockLivingSlab extends BlockModSlab
{
    final IBlockState sourceState;
    
    public BlockLivingSlab(final boolean full, final IBlockState state) {
        super(full, state.func_185904_a(), state.func_177230_c().func_149739_a().replaceAll("tile.", "") + state.func_177230_c().func_176201_c(state) + "Slab" + (full ? "Full" : ""));
        this.func_149672_a(state.func_177230_c().func_185467_w());
        this.sourceState = state;
    }
}
