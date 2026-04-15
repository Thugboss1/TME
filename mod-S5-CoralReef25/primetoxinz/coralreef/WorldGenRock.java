// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenRock extends WorldGenerator
{
    private final IBlockState state;
    
    public WorldGenRock(final IBlockState state) {
        super(false);
        this.state = state;
    }
    
    public boolean func_180709_b(final World worldIn, final Random rand, BlockPos position) {
        while (position.func_177956_o() > 3) {
            if (!worldIn.func_175623_d(position.func_177977_b())) {
                if (!worldIn.func_175623_d(position)) {
                    final Block block = worldIn.func_180495_p(position.func_177977_b()).func_177230_c();
                    if (block == CoralReef.REEF) {
                        final int b = rand.nextInt(2);
                        for (int n = 0; n < 3; ++n) {
                            final int i = b + rand.nextInt(2);
                            final int j = b + rand.nextInt(2);
                            final int k = b + rand.nextInt(2);
                            final double f = (i + j + k) / 3.0 + 0.5;
                            if (worldIn.func_180495_p(position.func_177981_b(j + 1)).func_185904_a() == Material.field_151586_h) {
                                for (final BlockPos bp : BlockPos.func_177980_a(position.func_177982_a(-i, -j, -k), position.func_177982_a(i, j, k))) {
                                    if (bp.func_177951_i((Vec3i)position) <= f * f) {
                                        worldIn.func_175656_a(bp, this.state);
                                    }
                                }
                                final int xzstep = rand.nextInt(2 + b * 2) - b - 1;
                                position = position.func_177982_a(xzstep, -rand.nextInt(2), xzstep);
                            }
                        }
                        return true;
                    }
                }
            }
            position = position.func_177977_b();
        }
        return false;
    }
}
