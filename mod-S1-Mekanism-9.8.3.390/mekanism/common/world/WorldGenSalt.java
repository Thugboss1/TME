// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.world;

import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import mekanism.common.MekanismBlocks;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenSalt extends WorldGenerator
{
    private Block blockGen;
    private int numberOfBlocks;
    
    public WorldGenSalt(final int blockNum) {
        this.blockGen = MekanismBlocks.SaltBlock;
        this.numberOfBlocks = blockNum;
    }
    
    public boolean func_180709_b(@Nonnull final World world, @Nonnull final Random random, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_185904_a() != Material.field_151586_h) {
            return false;
        }
        final int toGenerate = random.nextInt(this.numberOfBlocks - 2) + 2;
        final byte yOffset = 1;
        for (int xPos = pos.func_177958_n() - toGenerate; xPos <= pos.func_177958_n() + toGenerate; ++xPos) {
            for (int zPos = pos.func_177952_p() - toGenerate; zPos <= pos.func_177952_p() + toGenerate; ++zPos) {
                final int xOffset = xPos - pos.func_177958_n();
                final int zOffset = zPos - pos.func_177952_p();
                if (xOffset * xOffset + zOffset * zOffset <= toGenerate * toGenerate) {
                    for (int yPos = pos.func_177956_o() - yOffset; yPos <= pos.func_177956_o() + yOffset; ++yPos) {
                        final BlockPos newPos = new BlockPos(xPos, yPos, zPos);
                        final Block block = world.func_180495_p(newPos).func_177230_c();
                        if (block == Blocks.field_150346_d || block == Blocks.field_150435_aG || block == MekanismBlocks.SaltBlock) {
                            world.func_180501_a(newPos, this.blockGen.func_176223_P(), 2);
                        }
                    }
                }
            }
        }
        return true;
    }
}
