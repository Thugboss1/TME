// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;

public class MeteoriteBlockPutter
{
    public boolean put(final IMeteoriteWorld w, final int i, final int j, final int k, final Block blk) {
        final Block original = w.getBlock(i, j, k);
        if (original == Blocks.field_150357_h || original == blk) {
            return false;
        }
        w.setBlock(i, j, k, blk);
        return true;
    }
    
    void put(final IMeteoriteWorld w, final int i, final int j, final int k, final IBlockState state, final int meta) {
        if (w.getBlock(i, j, k) == Blocks.field_150357_h) {
            return;
        }
        w.setBlock(i, j, k, state, 3);
    }
}
