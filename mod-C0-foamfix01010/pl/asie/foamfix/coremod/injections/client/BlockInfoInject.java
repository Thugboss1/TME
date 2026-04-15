// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections.client;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;

public class BlockInfoInject implements IFoamFixPatchedBlockInfo
{
    private BlockPos blockPos;
    private IBlockAccess world;
    private IBlockState state;
    private final int[][][] s;
    private final int[][][] b;
    private final float[][][] ao;
    
    public BlockInfoInject() {
        this.s = new int[3][3][3];
        this.b = new int[3][3][3];
        this.ao = new float[3][3][3];
    }
    
    @Override
    public int[][][] getRawS() {
        return this.s;
    }
    
    @Override
    public int[][][] getRawB() {
        return this.b;
    }
    
    @Override
    public void updateAO() {
        for (int x = 0; x <= 2; ++x) {
            for (int y = 0; y <= 2; ++y) {
                for (int z = 0; z <= 2; ++z) {
                    final BlockPos pos = this.blockPos.func_177982_a(x - 1, y - 1, z - 1);
                    final IBlockState state = this.world.func_180495_p(pos);
                    this.ao[x][y][z] = state.func_185892_j();
                }
            }
        }
    }
}
