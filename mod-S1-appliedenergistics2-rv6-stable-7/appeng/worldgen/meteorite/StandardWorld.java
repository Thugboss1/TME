// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;

public class StandardWorld implements IMeteoriteWorld
{
    private final World w;
    
    public StandardWorld(final World w) {
        this.w = w;
    }
    
    @Override
    public int minX(final int in) {
        return in;
    }
    
    @Override
    public int minZ(final int in) {
        return in;
    }
    
    @Override
    public int maxX(final int in) {
        return in;
    }
    
    @Override
    public int maxZ(final int in) {
        return in;
    }
    
    @Override
    public boolean isNether() {
        return !this.getWorld().field_73011_w.func_177495_o();
    }
    
    @Override
    public Block getBlock(final int x, final int y, final int z) {
        if (this.range(x, y, z)) {
            return this.getWorld().func_180495_p(new BlockPos(x, y, z)).func_177230_c();
        }
        return Platform.AIR_BLOCK;
    }
    
    @Override
    public boolean canBlockSeeTheSky(final int x, final int y, final int z) {
        return this.range(x, y, z) && this.getWorld().func_175710_j(new BlockPos(x, y, z));
    }
    
    @Override
    public TileEntity getTileEntity(final int x, final int y, final int z) {
        if (this.range(x, y, z)) {
            return this.getWorld().func_175625_s(new BlockPos(x, y, z));
        }
        return null;
    }
    
    @Override
    public World getWorld() {
        return this.w;
    }
    
    @Override
    public void setBlock(final int x, final int y, final int z, final Block blk) {
        if (this.range(x, y, z)) {
            this.getWorld().func_175656_a(new BlockPos(x, y, z), blk.func_176223_P());
        }
    }
    
    @Override
    public void done() {
    }
    
    public boolean range(final int x, final int y, final int z) {
        return true;
    }
    
    @Override
    public void setBlock(final int x, final int y, final int z, final IBlockState state, final int l) {
        if (this.range(x, y, z)) {
            this.w.func_180501_a(new BlockPos(x, y, z), state, l);
        }
    }
    
    @Override
    public IBlockState getBlockState(final int x, final int y, final int z) {
        if (this.range(x, y, z)) {
            return this.w.func_180495_p(new BlockPos(x, y, z));
        }
        return Blocks.field_150350_a.func_176223_P();
    }
}
