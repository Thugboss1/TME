// 
// Decompiled by Procyon v0.6.0
// 

package appeng.spatial;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import appeng.api.movable.IMovableHandler;

public class DefaultSpatialHandler implements IMovableHandler
{
    @Override
    public boolean canHandle(final Class<? extends TileEntity> myClass, final TileEntity tile) {
        return true;
    }
    
    @Override
    public void moveTile(final TileEntity te, final World w, final BlockPos newPosition) {
        te.func_145834_a(w);
        te.func_174878_a(newPosition);
        final Chunk c = w.func_175726_f(newPosition);
        c.func_177426_a(newPosition, te);
        if (c.func_177410_o()) {
            final IBlockState state = w.func_180495_p(newPosition);
            w.func_175700_a(te);
            w.func_184138_a(newPosition, state, state, 1);
        }
    }
}
