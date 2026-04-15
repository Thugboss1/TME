// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import appeng.util.Platform;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public class ChunkOnly extends StandardWorld
{
    private final Chunk target;
    private final int cx;
    private final int cz;
    private int verticalBits;
    
    public ChunkOnly(final World w, final int cx, final int cz) {
        super(w);
        this.verticalBits = 0;
        this.target = w.func_72964_e(cx, cz);
        this.cx = cx;
        this.cz = cz;
    }
    
    @Override
    public int minX(final int in) {
        return Math.max(in, this.cx << 4);
    }
    
    @Override
    public int minZ(final int in) {
        return Math.max(in, this.cz << 4);
    }
    
    @Override
    public int maxX(final int in) {
        return Math.min(in, this.cx + 1 << 4);
    }
    
    @Override
    public int maxZ(final int in) {
        return Math.min(in, this.cz + 1 << 4);
    }
    
    @Override
    public Block getBlock(final int x, final int y, final int z) {
        if (this.range(x, y, z)) {
            return this.target.func_186032_a(x, y, z).func_177230_c();
        }
        return Platform.AIR_BLOCK;
    }
    
    @Override
    public void setBlock(final int x, final int y, final int z, final Block blk) {
        if (this.range(x, y, z)) {
            this.verticalBits |= 1 << (y >> 4);
            this.getWorld().func_175656_a(new BlockPos(x, y, z), blk.func_176223_P());
        }
    }
    
    @Override
    public void setBlock(final int x, final int y, final int z, final IBlockState state, final int flags) {
        if (this.range(x, y, z)) {
            this.verticalBits |= 1 << (y >> 4);
            this.getWorld().func_180501_a(new BlockPos(x, y, z), state, flags & 0xFFFFFFFD);
        }
    }
    
    @Override
    public void done() {
        if (this.verticalBits != 0) {
            Platform.sendChunk(this.target, this.verticalBits);
        }
    }
    
    @Override
    public boolean range(final int x, final int y, final int z) {
        return this.cx == x >> 4 && this.cz == z >> 4;
    }
}
